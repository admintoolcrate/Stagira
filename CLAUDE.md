# Stagira: working conventions

Stagira is a private habit ledger for Android: count the days you keep. Free, no ads, no accounts,
no analytics. The app is `com.stagirite.ledger`; the website (stagira.toolcrate.cc) is `docs/`.

## Status
- `status.md` holds where the app and the Play launch stand and what comes next. Read it at the start of a chat and update it before you finish.

## Documentation
- `documentation/` describes the app and the website part by part (start at
  `documentation/README.md`). Keep it current: a change to a screen, setting, stored field,
  widget or website page updates the matching page in the same commit, and every design review
  adds an entry to `documentation/reviews.md`.

## Design language (ToolCrate family)
- One design language covers this app **and its website**: `docs/family-look.md`, the same file in
  Stagira, Lyceum, Telos, Kairos and Galene. Read it before any UI, widget, store graphic or website
  change, and change it in all five repos together.
- In short: black on white, or white on true black; Stagira's own colours are its cover's, wine cloth
  `#2C1418` and gold foil `#DDB46C`, and nothing else. By day the accent is the cloth with foil on it, at night
  the foil with cloth on it; text stays ink. Accent lines under titles, above section names and
  beside passages. EB Garamond for display moments, Inter for the rest. No spaced capitals,
  gradients, glows, red or exclamation marks.
- Settings and widgets are the same in every app: Theme `Light · Dark` (follows the phone until
  chosen), a widget transparency slider (0–100 %), no accent picker or motion switch, the shared
  section order (Appearance, the app's own, Reminders, Privacy, Your data, About).
- Website: `docs/assets/site.css`, `site.js` and `_layouts/default.html` are identical in all five;
  the app's colours come only from `cloth` and `foil` in `docs/_config.yml`.

## Build and test
- Before every commit: `./gradlew assembleDebug testDebugUnitTest` must pass.
- After visual changes, draw and look at the screens:
  `./gradlew testDebugUnitTest -Pscreenshots=true` (review screens in `app/build/review-screenshots/`,
  store screenshots via `StoreScreenshots`).
- Quotations: `tools/verify_quotes.py` checks every passage in `data/Quotes.kt` word for word against
  Rackham's text; run it after touching them. Quotes are whole sentences in inverted commas.
- Never put model names or identifiers in commits, code or docs.

## Website (stagira.toolcrate.cc)
- `docs/` is Jekyll on GitHub Pages: `index.html`, `support.html`, `404.html`, privacy and
  delete-your-data pages, all in `_layouts/default.html`; names, links, colours and the family list
  live in `docs/_config.yml`.
- Keep it true to the app: when something a person would notice changes, update the home page,
  README, store listing and privacy policy in the same change. When you redraw the store
  screenshots, check each slide's alt text and caption still fit.
