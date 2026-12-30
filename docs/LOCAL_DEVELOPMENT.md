# Development environment

## Actual topology

Routine backend development runs source code on the developer machine with the
`local` Spring profile. PostgreSQL and RabbitMQ run in Docker Compose and keep
their state in named local volumes. Liquibase is enabled and applies changes
only to the local PostgreSQL database.

The neighboring `almonium-infra` repository is the source of truth for
deployed staging and production topology and credentials:

- `ansible/vars/apps/almonium/vars.yaml` defines the production and staging
  database names/users and RabbitMQ users/vhosts;
- encrypted `vault.*.yaml` files hold passwords and provider secrets;
- `services/postgres/docker-compose.yaml` exposes PgBouncer only on server
  loopback port `6432`;
- the RabbitMQ role exposes AMQP only on server loopback port `5672`;
- application deployment is performed by
  `ansible/playbook-deploy-almonium-be.yaml`.

Production and staging are isolated by database credentials and RabbitMQ
vhosts, but they share one server. Each has a database of its own. The
dictionary is neither's: it is the `almonium-lexicon` service, one instance
with its own database, which both backends ask (`LEXICON_URL`;
`docs/LEXICON.md`, "One dictionary for both environments"), and a local backend
asks the same one. Their
migrations are applied by the reviewed deployment artifact. Connecting a local process to either deployed
database should be an explicit incident/debugging decision, not the normal
development workflow.

## First-time setup

Requirements:

- JDK 25;
- Docker with Docker Compose for PostgreSQL, RabbitMQ, and Testcontainers;
- development credentials for the external providers initialized at startup.

The Docker CLI must be connected to a running daemon before any Compose or
Testcontainers command will work. Starting a package-managed Docker service is
not enough if your shell is pointed at a different Docker context or socket.
Check `docker info` first; if it fails, fix the Docker daemon/context before
starting local services.

Copy the tracked template and fill its placeholders:

```bash
cp .env.template .env
```

`.env` and other `.env*` working files are ignored. Never commit their secrets.
The base Spring configuration imports `.env`; the template selects the `local`
profile and keeps application email delivery in dry-run mode.

If `.env` predates the local database workflow, change `SPRING_PROFILE` to
`local`. The local profile pins its database and broker connection to the
matching Compose services, so stale staging connection values in an older
`.env` cannot redirect local Liquibase.

## Start local infrastructure

Start PostgreSQL and RabbitMQ together with:

```bash
docker compose -f docker-compose.local.yaml up -d --wait postgres rabbitmq
```

If this fails with a socket error such as
`Cannot connect to the Docker daemon at unix:///home/ok/.docker/desktop/docker.sock`,
the CLI is pointing at Docker Desktop while the daemon is not running. Start
the matching Docker runtime for your current context, or switch the CLI back to
a working context, then rerun the Compose command.

| Service | Local endpoint | Local identity |
| --- | --- | --- |
| PostgreSQL | `127.0.0.1:5432` | database `almonium_local`, user `almonium` |
| RabbitMQ | `127.0.0.1:5672` | user `almonium`, vhost `/almonium_local` |

The credentials are intentionally local-only and match `.env.template`.
PostgreSQL data and RabbitMQ state survive container recreation in named
volumes.

## Profiles and Liquibase contexts

`application.yaml` uses `SPRING_PROFILE` for both the active Spring profile and
the Liquibase context. This is an intentional naming convention:

| Spring profile | Liquibase context | Database |
| --- | --- | --- |
| `local` | `local` | Docker `almonium_local` |
| `staging` | `staging` | Schema `public` of the deployed `almonium_staging` |
| `prod` | `prod` | Schema `public` of the deployed `almonium` |
| `test` | `test` | Testcontainers PostgreSQL |

Local IDE run configurations must therefore set `SPRING_PROFILE=local` (or
otherwise activate the `local` profile while keeping `SPRING_PROFILE`
consistent). There is no `dev` alias.

Contexts filter environment-specific data changesets; they do not define the
database connection. Connection settings remain profile-specific. Changesets
without a context run in every environment. When adding an environment, use
the same name for its Spring profile and Liquibase context rather than adding a
second mapping in an environment-specific configuration file.

## Start and verify the backend

Start the application after both containers report healthy:

```bash
./mvnw spring-boot:run
```

With the template defaults, the API is available at
`http://localhost:8080/v1`. Liquibase applies pending changes to
`almonium_local` during startup.

Maven needs a full JDK 25 (`javac` and `lib/ct.sym`), not a runtime: a machine
whose `java` is the `openjdk-25-jre-headless` package fails test compilation
with "release version 25 not supported". Point `JAVA_HOME` at a JDK, for example
`~/.jdks/corretto-25.0.4.1`, or install `openjdk-25-jdk-headless`.

To run the backend as a container beside the two services instead, build the
jar and start the `almonium-be` service; it reaches PostgreSQL, RabbitMQ
and the studio's API on this machine by the names
Compose gives it, and listens on `LOCAL_PORT` with the debugger on
`DEBUG_PORT`:

```bash
./mvnw -Dmaven.test.skip=true package
docker compose -f docker-compose.local.yaml up -d --build almonium-be
```

The dictionary is the deployed one and is not started here ("The dictionary"
below).

The host does not use this file: Ansible renders its own Compose from the
infra repository and names the containers after the environment and slot.

Stop the local services without deleting their data:

```bash
docker compose -f docker-compose.local.yaml down
```

To rebuild both disposable services from empty local volumes:

```bash
docker compose -f docker-compose.local.yaml down --volumes
docker compose -f docker-compose.local.yaml up -d --wait postgres rabbitmq
```

The `--volumes` command permanently deletes only the local Compose database
and broker state.

## Migration policy

- Develop and test new changesets with the `local` profile and local
  PostgreSQL.
- Once a schema patch is committed, treat its file, ID, author, and contents as
  immutable. Corrections go into a new patch. Context-only seed configuration
  can be extended deliberately when a new environment reuses the same data.
- Pushes to `develop` deploy the `staging` profile; that deployment applies
  reviewed migrations to staging's database.
- The dictionary's tables are not here. They are the `almonium-lexicon`
  repository's, with a changelog of their own that only adds; no change set
  in this repository names the `lexicon` schema.
- Production applies the same committed migration chain through the manual
  `main` deployment.
- Do not run uncommitted migrations against staging or production. A local
  process connecting to either deployed database must explicitly disable
  Liquibase.

The full verification suite uses isolated Testcontainers PostgreSQL rather
than either deployed database:

```bash
./mvnw verify
```

Docker must be available to the Maven process. The application-context test
also expects RabbitMQ on `localhost:5672`, so keep the local Compose broker
running during `verify`.

Spotless, SpotBugs/FindSecBugs, and ArchUnit are part of `verify`. Apply
intentional formatting with `./mvnw spotless:apply`.

To build the same application image shape used by deployment:

```bash
./mvnw package
docker build -t almonium-be:local .
```

## Environment-variable catalogue

`.env.template` is the canonical developer template.

| Group | Variables | Purpose |
| --- | --- | --- |
| Application | `SPRING_PROFILE`, `LOCAL_PORT`, `CONTEXT_PATH`, `DEBUG_PORT` | Spring profile, HTTP context, and local/debug ports. |
| PostgreSQL | `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_SCHEMA`, `DB_USERNAME`, `DB_PASSWORD` | JDBC connection and Liquibase/Hibernate schema. |
| RabbitMQ | `RABBITMQ_HOST`, `RABBITMQ_PORT`, `RABBITMQ_HOST_PORT`, `RABBITMQ_USER`, `RABBITMQ_PASS`, `RABBITMQ_VHOST` | Broker connection; `RABBITMQ_HOST_PORT` is used only by local Compose. |
| Google/Firebase | `GOOGLE_SERVICE_ACCOUNT_KEY_BASE64` | Firebase Auth and Google Translation/Text-to-Speech; the key's `project_id` selects the Google project for all three. |
| Stream | `STREAM_KEY`, `STREAM_SECRET` | Stream Chat server integration. |
| Paddle Billing | `PADDLE_ENVIRONMENT`, `PADDLE_CLIENT_TOKEN`, `PADDLE_API_KEY`, `PADDLE_WEBHOOK_SECRET`, `PADDLE_PRICE_PREMIUM_MONTHLY`, `PADDLE_PRICE_PREMIUM_ANNUAL`, `PADDLE_PRICE_FOUNDER_MONTHLY`, `PADDLE_PRICE_FOUNDER_ANNUAL`, `PADDLE_PRICE_EDITION` | Paddle API, Paddle.js, webhook verification, and environment-specific catalog price IDs. |
| Email/dictionaries | `ZEPTO_API_KEY`, `RAPID_API_KEY`, `WORDNIK_KEY` | Email delivery and dictionary providers. |
| Live inference | Existing Studio URL and publisher secret | Daily Read, Almo, the fluency trainer and word comparisons use Studio’s live queue. Start the local Studio stack and its plan worker (`./plan-service start` in the Studio checkout). Configure providers and limits in Studio. |
| OpenAI billing | `OPENAI_ADMIN_KEY` | The ops spend page reads the organisation bill. |
| Library | `LIBRARY_READER_SECRET`, `ALMONIUM_STUDIO_URL`, `ALMONIUM_STUDIO_PUBLISHER_SECRET` | Read the production library and keep private imports on the local Studio. See “The library”. |
| Dictionary | `LEXICON_URL`, `LEXICON_SECRET`, `LEXICON_PUBLIC_URL` | The dictionary service's API base, what signs the questions to it (the publisher secret when unset), and the base as a browser reaches it when that differs; see "The dictionary". |

Discover translates passages via Cloud Translation v3 in the service account’s own
project (`almonium-dev` or `almonium`). Both have `translate.googleapis.com` enabled.
The project role `discoverTranslation` grants the Firebase service account only
`cloudtranslate.generalModels.predict` for this feature. We use the global Translation
LLM and fall back to Google NMT if Google rejects the language pair. Public cache
lookups never call Google. The OpenAI spend report excludes these character-based calls.

Google/Firebase clients are initialized eagerly, so
`GOOGLE_SERVICE_ACCOUNT_KEY_BASE64` must contain a valid Base64-encoded service
account JSON even when the current change does not exercise those integrations.
Other provider values are validated as nonblank during startup.

The infra deployment template may still contain environment variables retained
from removed custom-auth or AI integrations. They are not part of the backend
developer template unless current application configuration consumes them.

## Environment ownership

- Change backend configuration keys and validation in this repository.
- Change database tenants, RabbitMQ vhosts, server topology, deployed
  environment values, or encrypted secrets in `../almonium-infra`.
- Keep `.env.template` aligned with variables consumed by
  `src/main/resources/application*.yaml`.
- Validate an infrastructure change using the instructions in the infra
  repository's `AGENTS.md`; do not copy decrypted vault contents into this
  repository.

## Common failures

- PostgreSQL or RabbitMQ connection refused: run the combined Compose startup
  command and inspect `docker compose -f docker-compose.local.yaml ps`.
- Authentication failure: confirm the containers were created from the current
  Compose file; the local profile and Compose use the same local-only
  credentials.
- Google credential decoding/parsing failure: Base64-encode the complete
  service-account JSON as one line.
- Testcontainers cannot find Docker: verify `docker info` succeeds for the same
  user running Maven.
- `docker compose` cannot connect to the daemon: verify the active Docker
  context and socket match the runtime you started; starting `snap docker`
  alone does not help if the CLI still targets Docker Desktop.
- Port already allocated: stop the process using local port `5432` or `5672`
  before starting the Compose services.
- PostgreSQL reports that `varchar` cannot be cast to `cefr_level`: after
  Liquibase creates the enum, add the cast once in the selected schema:

  ```sql
  CREATE CAST (varchar AS public.cefr_level) WITH INOUT AS IMPLICIT;
  ```

## The library

Set `LIBRARY_READER_SECRET` in the ignored `.env` to the dedicated
`library_reader_secret` from the Almonium production vault. The application
uses this only to sign reads of `/v1/internal/books/catalog/reader`. Keep
`ALMONIUM_STUDIO_URL` and `ALMONIUM_STUDIO_PUBLISHER_SECRET` pointed at the
local Studio for private uploads. No production database login or Studio
publisher key belongs here.

The first local library request checks production and fills a PostgreSQL
cache. The reader requests compressed responses for the shelf and guides
and decodes them as they arrive. Later shelf checks run at most once every
30 seconds. An unchanged revision returns 204. A changed one replaces the
metadata and country blocks together. A failed check returns 503 and the
next request retries.
Search fetches matching works, their series and sources on demand.
The browser gets credential-free artwork from the production API and
the backend reads published text from Studio's public endpoints. The
laptop can read books without a running local Studio. Library edits belong
in production.

The one-time `20261228-local-library` migration resets the previous local
shelf, catalogue, cached text, artwork and references to their old IDs.
This clears book progress, certificates, favourites, requests, purchases,
orders, translation jobs, demand, rights reports and author releases. It
leaves accounts, cards and private imports in place. Later shelf refreshes
preserve references by production UUID. Tests still use isolated fixtures.

## The dictionary

There is one dictionary, `https://lexicon.almonium.com/v1`, and the local
backend asks it as staging and production do. `.env` needs:

```bash
LEXICON_URL=https://lexicon.almonium.com/v1
LEXICON_SECRET=<lexicon.asker_secret of the shared Almonium vault>
```

That secret reads, and requests an entry that is missing; it cannot publish,
change or delete one. A missing word looked up locally is therefore a real
request: the Oracle host writes it from the plan and it is live for everyone
within seconds. Without a network the local Discover and word games answer 502.

A second dictionary runs on this machine only while the `almonium-lexicon`
service itself, or the program that writes entries, is being changed:

```bash
(cd ../almonium-lexicon && ./mvnw -Dmaven.test.skip=true package)
docker compose -f docker-compose.local.yaml --profile lexicon up -d --build almonium-lexicon
```

It listens on port 9996, starts empty and keeps its database in memory. Put
the few entries a test needs into it from `../almonium-studio`:

```bash
.venv/bin/python lexicon/publish_entries.py --backend http://localhost:9996/v1 --langs fr --words maison,aller
```

To try writing an entry on request, `lexicon/answer_wanted.py --backend
http://localhost:9996/v1` with `LEXICON_OUT` set to an empty folder keeps what
it writes out of the data repository, and so out of the live dictionary. Point
the backend at the scratch service with the three commented lines in
`.env.template`, and put the live values back afterwards. Stop it, which
deletes everything in it, with:

```bash
docker compose -f docker-compose.local.yaml --profile lexicon rm -sfv almonium-lexicon lexicon-postgres
```
