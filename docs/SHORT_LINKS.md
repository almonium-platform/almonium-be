# Short links

Almonium owns the `go.almonium.com` domain in Short.io. It is the stable,
readable public-link layer for selected assets and public destinations. Nothing
in the code builds these links or calls the Short.io API; aliases and their
targets are managed in the Short.io dashboard.

## Current usage

There are no links. The last twenty (chat artwork, old book covers and two
group pictures) were deleted on 27 December 2026, after a month in which none
of them had a human visit. The domain and its DNS record are kept for later
use.

The guidance below stands for the next link that genuinely wants to be public,
readable, and redirectable.

## Good uses

Use `go.almonium.com` when the destination is public, stable, and benefits from
a readable or shareable URL:

- public brand assets such as `/logo`, `/favicon`, `/og-image`, and app badges;
- stable public marketing or product destinations such as `/ios`, `/android`,
  `/extension`, `/pricing`, or `/docs`;
- campaign, QR-code, and partner links where Short.io click analytics and
  replaceable redirect targets are useful;
- stable public content aliases that redirect to an Almonium frontend route,
  such as `/book/{slug}` when the public URL contract is intentionally owned by
  Short.io.

Prefer a frontend route or a backend redirect for links that need application
authorization, dynamic ownership checks, or application analytics tied to a
logged-in user. Short.io should not become the source of truth for those
permissions.

## Do not use it for

- private files, user-specific files, or temporary downloads;
- upload URLs, signed URLs, session tokens, password-reset links, or invitation
  secrets;
- every user's avatar or every generated file as a separate Short.io link;
- links whose access must be revoked immediately by Almonium;
- API endpoints or internal service-to-service traffic.

For those cases, keep the object private and authorize access through the
backend or a short-lived signed URL. User avatars are pictures the clients
ship, not stored files.

## Naming and operations

- Use lowercase, short, semantic aliases; treat them as permanent public API.
- Prefer one stable alias per public concept rather than aliases containing
  Firebase object IDs or download tokens.
- Keep redirect targets limited to public assets or public application routes.
- Record every production alias in this document when it becomes part of
  application behavior.
- Update the Short.io redirect first when replacing an asset, then verify the
  redirect in staging/production. Avoid changing the alias merely because the
  underlying Firebase object changed.
- If a target was accidentally private or a download token was exposed, revoke
  the Firebase download token and replace the Short.io target; changing the
  alias alone does not invalidate an already shared target URL.

Short.io is therefore a presentation and redirect layer, not a storage,
authorization, or secret-management layer.
