# Building, testing and releasing

## On your machine or in a chat

- `./gradlew assembleDebug testDebugUnitTest`: builds the debug app and runs the unit tests. It
  must pass before every commit.
- `./gradlew testDebugUnitTest -Pscreenshots=true`: also draws the screens with Robolectric.
  Review screens land in `app/build/review-screenshots/`; look at them after any visual change.
  The classes are in `app/src/test/java/com/stagirite/ledger/screenshots/`:
  `ReviewScreenshots` (screens for review), `SettingsScreenshot` (the whole Settings page, very
  tall, `r5-settings.png`), `StoreScreenshots` (the seven Play
  screenshots, into `app/build/store-screenshots/`),
  `ToneScreenshots`, `StartupCheck` (opens the real app with settings from earlier versions, so a
  startup crash like 3.16's is caught) and `Samples` (the made-up goals they use).
- `python3 tools/verify_quotes.py`: checks every passage in `data/Quotes.kt` word for word
  against Rackham's text from Perseus, and that each is a whole sentence by the family rules
  (the same check as Lyceum's). Run it after touching a quotation.
- `python3 tools/family_graphics.py …`: draws the Play icon and feature graphic (see
  `docs/family-look.md`).

Unit tests cover the model (`data/`: goals, runs, milestones, stats, progress, weekly and year
reviews, schedules, urges, notes, quotations), reports, the sibling-app links, PIN back-off and
the sync envelope.

## In GitHub Actions

- **build.yml** runs on every push except website-only ones under `docs/` (and commits marked
  `[skip ci]`): the quotation check, the unit tests and a debug build; builds are published as
  beta releases on GitHub.
  Run it by hand with **release** ticked (or push a tag like `v3.21`) to build the optimised
  release and upload the signed bundle to Play's Internal testing. `versionCode` is 1000 + the
  run number; bump `versionName` in `app/build.gradle.kts` for each release.
- **screenshots.yml** draws the store screenshots and commits them to
  `docs/play-store/screenshots/`.

From a chat:

```bash
gh api -X POST repos/admintoolcrate/Stagira/actions/workflows/build.yml/dispatches -f ref=main -F 'inputs[release]=true'
```

## To Google Play

Internal testing → check the build → Promote release → Closed testing (later Production). The
whole checklist, from the developer account to production, is `docs/play-store/RELEASE.md`;
where the launch stands is in `status.md`. Never commit the upload keystore or
`keystore.properties`.

## When downloads fail in a cloud session

Maven Central sometimes answers 429 (too many requests) to a fresh container. A Gradle init
script outside the repo (`~/.gradle/init.d/mirror.gradle`) can point Maven Central at Google's
mirror, `https://maven-central.storage-download.googleapis.com/maven2/`. Robolectric downloads its
Android jar by itself: put it in `~/.m2/repository/org/robolectric/android-all-instrumented/…`
from the same mirror and it is used from there.
