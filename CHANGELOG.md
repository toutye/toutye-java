# Changelog

## Unreleased

- The webhook example answers the `endpoint.verification` challenge, so an address can be verified.
- Keys are shown as they are: `tt_live_` and `tt_test_`.
- The staging address is gone from the documentation: it does not exist.

## 1.0.0 - 2026-12-09

First release.

- Client for every operation of the Toutye API: messages, contacts, conversations, templates, campaigns, files, account, numbers, wallet, pricing, webhook endpoints and events.
- Typed models and request builders; times as `java.time.Instant`, sent in UTC with `Z`.
- Retries with backoff for GET, DELETE and POST with an Idempotency-Key; `messages().send` always sends a key.
- Auto-paging iterators and streams for messages, contacts, conversations and events.
- Typed exceptions, and `Webhook.verify` for signed deliveries with typed events.
