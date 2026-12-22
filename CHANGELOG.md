# Changelog

## 1.1.0 - 2026-12-22

- New: `campaigns().cancel` stops a scheduled, running or paused campaign.
- New: `campaigns().list` and `templates().list` are paged (`limit`, `before`, `beforeId`, `hasMore`); `listAutoPaging` for templates, campaigns, numbers and webhook endpoints.
- New: `ContactListParams.erased(true)` lists the people whose data was erased; `Contact.getErasedAt()` says when.
- New: `consent` on a message (`MarketingConsent`), and a null value in `ContactUpdateParams.fields` removes a field.
- New events: `ContactErasedEvent` and `ContactBlockLiftedEvent`. Every event carries `isLivemode()`.
- New fields: `hasMore()` on a conversation, `getMode()` on a webhook endpoint, `getStopReason()` on a campaign, `getUsername()` on a contact, `getNewPeoplePerDay()`, `getNewPeopleLeft()` and `isLimitKnown()` on a number, `getNumberId()` and `getClientRef()` on message events, and `Deleted.getEventsNotSent()` for a webhook endpoint.
- `files().upload` guesses the content type from the file name when you give none.
- Fixed: `messages().sendBatch` with your own key sent the messages again when called twice: the library gave each message a new random key. The call's key now covers every message without a key of its own.
- Fixed: a key in `RequestOptions` replaces a different one in the message; the API used the message's.
- Fixed: an idempotency key on a call other than a send no longer makes it retried. The API reads no key there, so a retry could act twice.
- The README says how to build the library from its source: it is not on Maven Central yet.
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
