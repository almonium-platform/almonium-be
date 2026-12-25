# Almonium Backend Agent Guide

This repository is a Java/Kotlin Spring Boot modular monolith for the Almonium
language-learning product. Read `docs/PROJECT_AUDIT.md` for a system map and
known risks, `docs/AUTH_ARCHITECTURE_AUDIT.md` before authentication work, and
`docs/DESIGN_PATTERNS.md` for the project's pattern catalogue. Read
`docs/COPYRIGHT_AND_CATALOGUE.md` before changing the book catalogue, the
copyright rules, or which books a reader's country may open. Read
`docs/ACCESS_MATRIX.md` before changing what signed-out, Free, or Premium users
may do, and update it with any gate or plan limit. Read `docs/LEXICON.md`
before changing the `learning/lexicon` package. The dictionary's entries are
not made here: the shapes, the prompts and the writers are the studio's
(`../almonium-studio`, `lexicon/` and its `docs/LEXICON.md`).

Read `docs/CARDGAME.md` before changing the card game. It documents the
client wire contract and the rules implemented by the engine.

## Answer first, then build

When the owner's message asks a question, answer it before doing anything
else. The answers come first in the reply, in plain words, one for each
question asked, and only then does the work start. A message that both asks
and tells ("why three? put it in one place") gets its answers first and the
change second. Do not answer by pointing at a change you are about to make,
and do not leave a question for the summary at the end of the work. (The
owner, 5 December 2026: five questions went unanswered while an
implementation ran.)

## Product stage: pre-launch

Almonium has no live users. The owner drops and reseeds state whenever it is
convenient - the database, the Stream application, Firebase, all of it - so
nothing stored is worth preserving for its own sake.

- Do not write code, migrations, or endpoints whose only purpose is to carry
  existing rows across a change: backfills, dual-write phases, compatibility
  branches for an old record shape. Change the shape and start clean.
- Prefer the destructive migration when it is the simpler one. Say plainly in
  the handoff that it drops data, and let the owner reseed.
- This concerns stored state, not deploys. The two application slots still run
  side by side for the length of a rollout, so a schema the running container
  cannot read is still a broken deploy.
- Revisit this section the moment the product has real users.

## Repository ecosystem and operations

This checkout is one part of a coordinated product workspace. Neighboring
repositories are available at:

- `../almonium-fe`: the Angular client. Treat API DTO, route, error-contract,
  cookie/CSRF/CORS, Firebase-authentication, and user-flow changes as
  cross-client work: inspect and update the frontend when the requested change
  affects it, and verify the flow end to end.
- `../almonium-lexicon`: the dictionary service (Java 25, Spring Boot, its own
  PostgreSQL database). It holds entries, pronunciation clips and the index of
  spellings, takes what the writers publish, and answers this backend's
  questions. Read its `AGENTS.md` before changing it and commit there
  separately.
- `../almonium-studio`: the studio (Python, Django; `studio.almonium.com`), where
  content is made: it produces the books and their levels, and writes and
  publishes the dictionary's entries (`lexicon/` there; this repository's
  `scripts/lexicon_research` until 4 December 2026).
  Until 4 December 2026 it was "the book processor" (`almonium-book-processor`,
  `books.almonium.com`, settings `ALMONIUM_BOOKS_*`, headers
  `X-Almonium-Books-*`); every one of those names was changed that day. Read
  its `AGENTS.md` before changing it and commit there separately.
- `../almonium-infra`: the source of truth for deployed topology, Ansible,
  Compose templates, Traefik, PostgreSQL/PgBouncer, RabbitMQ, encrypted runtime
  configuration, and deployment playbooks. Read its `AGENTS.md` before making
  changes there and commit coordinated changes separately in each repository.
  The Grafana alert rules and dashboards live there too (`grafana/`); its
  `AGENTS.md`, "Grafana alerts and dashboards", says how to change them.
- `../almonium-mobile`: the Expo SDK 54 React Native client for iOS and
  Android. It consumes this API with Firebase ID-token bearer authentication,
  while the Angular browser client uses the Secure, HttpOnly session-cookie
  flow. Treat API DTO, error-contract, authorization, and user-flow changes as
  cross-client work, and preserve the distinct browser-cookie and native-bearer
  security boundaries.

Read `docs/LOCAL_DEVELOPMENT.md` before changing environment configuration,
database/broker connectivity, or local startup behavior. Read
`docs/CI_CD_OVERVIEW.md` before changing Docker, GitHub Actions, deployment, or
runtime infrastructure behavior. The workflow/Ansible files remain the
executable source of truth when documentation differs.

- Routine local development uses the `local` Spring profile with PostgreSQL
  and RabbitMQ from `docker-compose.local.yaml`. Local startup runs Liquibase
  only against the disposable local database. Staging migrations run through
  the reviewed deployment artifact; do not point a local process at staging or
  production without an explicit incident or debugging decision.
- For local reads of deployed content, use public read endpoints or a service
  identity whose permissions enforce read-only access. Keep deployed database
  logins and publisher keys out of the local Spring application, tests and
  migration tools. A signed internal endpoint can change state even when its
  name sounds like a lookup. An explicitly authorized database investigation
  uses a separate read-only login or a disposable restored copy.
- Test migrations locally on disposable data before pushing. Commit each
  migration with its application change and let the deployment pipeline apply
  that revision in staging and production. Never run a laptop checkout's
  Liquibase against a deployed database after pushing. Staging no longer runs
  a migration before production does: since 25 December 2026 production's new
  slot starts, and migrates, while staging is still being deployed. The local
  run on disposable data is the only rehearsal.
- CI builds a Java 25 `linux/arm64` image tagged by Git SHA, then invokes the
  infra repository's Ansible deployment. Pushes to `develop` deploy staging,
  and production follows with the same digest unless the repository variable
  `PROD_FOLLOWS_STAGING` holds it back. Production's new slot is started
  beside staging's deploy and takes traffic once staging is up
  (`docs/CI_CD_OVERVIEW.md`, "Production beside staging"); `prod-pipeline.yaml` is the manual
  path for rollbacks and held releases. `main` is moved by the pipeline to
  the commit production runs; never merge into it. Do not treat
  SSH access as permission to bypass this path or perform an ad-hoc production
  deployment.
- Report a release when it is live, not when its workflow run ends:
  `scripts/wait-for-release` (the commit `HEAD` is at, or name one) returns
  the moment production serves an image that holds the commit, read from the
  API's `X-Almonium-Revision` header, and says when staging does on the way.
  `--staging` returns at staging, `--settled` waits for the whole run. It
  exits 1 when the release failed. The run goes on after production is live
  (the previous slot is removed, `main` is moved, the vulnerability report is
  written); none of that changes what is served.
- Deployment uses two application slots on one Oracle Cloud ARM host. Keep
  Liquibase changes backward-compatible across old and new application
  versions; use additive/expand-contract migrations rather than assuming an
  immediate, single-container schema cutover.
- Never copy decrypted Ansible vault material, production credentials, or
  GitHub Actions secrets into this repository, logs, commits, or tickets.

## Working agreement

- Preserve pre-existing worktree changes. Never stage or rewrite changes that
  belong to the user unless the task explicitly includes them.
- After completing a requested implementation and relevant verification, stage
  only the files changed for that task and create focused logical commits.
  Stage every file deliberately, including new files, with explicit paths; do
  not use `git add .`. Review `git diff --cached` before each commit.
- Leave changes uncommitted only when the user explicitly asks for that, or
  when the work is blocked or awaiting a material user decision. Do not amend
  an existing commit unless explicitly asked; report every new commit hash in
  the handoff.
- Push when done. After a verified commit, push it to `develop` without asking
  first: the owner wants finished work deployed, and a commit left local slows
  everyone down. A push also carries any other unpushed commits on `develop`;
  that is expected. If the remote moved, rebase onto it and push. Stop to ask
  only when you know the push would ship something broken or half-done. Never
  force-push a shared branch, and never merge into a `main` the pipeline owns.
- Keep refactors separate from behavior changes and security fixes. Add or
  adjust tests for every behavior change.
- Prefer small, domain-named components and composition. Do not introduce a
  design pattern solely to make the code look patterned.
- Keep controllers thin, transactions in application services, persistence in
  repositories, external API details behind adapters, and mapping in mappers.
- Treat authorization as an invariant: loading an entity by ID is not enough;
  verify that the authenticated user owns or may access it.
- Update Liquibase rather than editing an already-applied database change set.
- The dictionary is not in this repository's database. It is the
  `../almonium-lexicon` service's (same stack, its own database, one instance
  for production, staging and the laptop), and this backend asks it through `Dictionary`
  (`learning/lexicon/door`). A new question is a new method there and in the
  service's `ask/Dictionary.java`, with `dictionary-contract.txt` updated in
  both repositories (`DictionaryContractTest`); release the service first, and
  only add to what it answers. No query and no change set here names the
  `lexicon` schema (`NoDictionaryTablesTest`). Read `docs/LEXICON.md`, "One
  dictionary for both environments", before changing either side.
- Treat changes to `.env` variables as cross-repository changes: propagate the
  corresponding configuration updates to the `almonium-infra` repository and
  keep the application and infrastructure definitions in sync.
- For a configuration-key change, reconcile the application binding and
  validation, `.env.template`, the deployed Compose/Ansible variable mapping,
  the applicable vault schema and encrypted values, and any frontend contract
  that consumes the setting. Keep secret values in the appropriate infra vault;
  do not add them to backend templates.
- Keep Java and Kotlin on the same JVM target. Kotlin currently lives under
  `src/main/java`; preserve that layout until it is migrated deliberately.
- Keep Spring profile and Liquibase context names aligned: `local`, `staging`,
  `prod`, and `test`. Both are selected from `SPRING_PROFILE`; do not duplicate
  that mapping across profile files.
- Do not add runtime aliases or fallback behavior to accommodate stale personal
  IDE or shell configuration unless the user explicitly requests compatibility.
  State the required local configuration change instead.
- Update the relevant document when an architectural convention or known
  baseline changes.
- What a dictionary entry can hold is the studio's
  `lexicon/entry.schema.v4.json`; its `docs/LEXICON_TOUR.md` is the UI contract
  of what real entries can show across the web and mobile clients. A change
  there is made in the studio (its `AGENTS.md` has the steps), and reaches this
  backend only through what the dictionary service answers.
- The owner checks every change immediately in the local app, so a backend
  change is not done until the local backend runs it. After committing a
  change to `src/main`, rebuild and restart the local container, then confirm
  the changed endpoint answers with the new behaviour:

  ```bash
  ./mvnw -Dmaven.test.skip=true package
  docker compose -f docker-compose.local.yaml up -d --build almonium-be
  ```

  The local backend asks the live dictionary with a key that cannot publish;
  this machine keeps no copy. A change in `../almonium-lexicon` is tried on a
  scratch service started for it (`docs/LOCAL_DEVELOPMENT.md`, "The
  dictionary") and released before the backend that needs it.

  Changes that do not reach the running application (scripts, docs, tests)
  need no restart; say so in the handoff.

## Verification

The repository was reviewed on 2026-09-06 with this build baseline:

- The Maven wrapper is the canonical Maven entry point on every platform.
- Java and Kotlin compile for JVM 25.
- Test compilation passes. Integration tests use Testcontainers and therefore
  require access to a working Docker daemon.
- Spotless checks formatting during the build; run `spotless:apply` explicitly
  when formatting changes are intended.

For a focused production compile, use:

```bash
./mvnw clean compile -DskipTests
```

Run the narrowest relevant test set during refactors. The canonical check is:

```bash
./mvnw verify
```

Before reporting completion, include the exact checks run and any failures that
are demonstrably pre-existing.
