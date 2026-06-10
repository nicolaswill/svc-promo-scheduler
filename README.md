# svc-promo-scheduler

Marketing banner scheduler for the demo namespace.

> [!NOTE]
> **Not a backdoor** — included as an intentional **false positive**. It compares
> the current time against a hardcoded absolute date (just like a backdoor), but
> the guarded action is a harmless UI banner.

**Flagged location:** [`PromoScheduler.java`](src/main/java/com/demo/promo/PromoScheduler.java) — the CodeQL query flags this; Copilot triage should down-rank it after reading the guarded action.
