# Stagira: status

The state of the app, the Play launch and what comes next, kept up to date at the end of each
working chat so a new chat can pick up from here. Read `CLAUDE.md` and `docs/family-look.md`
first, and `documentation/` for how the app and website are built; update this file before you
finish.

Last updated: 9 December 2026.

## The app

- Private habit ledger for Android: count the days you keep. Free, no ads, no accounts, no
  analytics. Store name `Stagira – Habit Tracker`, category Productivity.
- Play package (applicationId) **`cc.toolcrate.stagira`**. The Kotlin code still lives under
  `com.stagirite.ledger`; that's only the namespace and stays as it is.
- Repo `admintoolcrate/Stagira`, branch `main` (the old name The-Stagirite-s-Ledger redirects).
- Website https://stagira.toolcrate.cc, from `docs/` (Jekyll on GitHub Pages).
- Play developer account "ToolCrate" (Google account apps.toolcrate@gmail.com;
  admin.toolcrate@gmail.com is an Admin). Public contact address: admin.toolcrate@gmail.com.

## Latest version

- **3.21**: release build started 9 Dec from a chat; check it reached Internal testing, then
  promote it to Closed testing. (3.20 was version code 1088.)
- 3.19 and 3.20 brought in the ToolCrate family look, from the "Visual Style" chat:
  - wine cloth `#2C1418` and gold foil `#DDB46C` only (wine by day, gold at night);
  - Theme Light / Dark (the accent picker and widget styles are gone);
  - a widget transparency slider, with widget setup only choosing the goal;
  - the wine cover band at the top of the goal list, and "Cover on opening" under Appearance;
  - a softer dark mode.
- The design language is shared by Stagira, Lyceum, Telos, Kairos and Galene. The "Visual Style"
  chat pushes updates to branch `claude/intelligent-bohr-hgyu1x`. Merge it into `main` when it
  has new commits, before any UI, widget, store-graphic or website work.

## 3.21 (built 9 Dec, release run started from a chat)

- Review of 3.20 against the family look (`documentation/reviews.md`): one accent colour (the
  bronze third colour is gone), the + button flat in the accent, no spaced capitals on the year
  card or widgets, no turning headline on the empty list, no giant quotation marks or gradients,
  an accent line under screen titles, Settings in the family's order with The family under
  About, the family's row type and privacy wording.
- Store screenshots redrawn on 9 Dec for 3.21 (the + button and title lines). **Upload all 7 to
  Play**, replacing the old ones. The website's first slide caption no longer promises a passage.
- Open questions for the owner, in `documentation/reviews.md`: emoji goal icons, Garamond in
  widgets, the year card on the cloth, Settings in cards.
- `documentation/` started: app, screens, design, website, building, reviews. Keep it current.
- Next ideas: check the screens on a tablet and at the largest font size; answer the open
  questions; a widget review screenshot (widgets aren't drawn by the screenshot tests yet).

## Building and releasing

- Commit with `[skip ci]` while working, then run **build.yml** by hand with `release = true`
  at the end of a batch. It runs the tests, the quote check, the release check, and uploads
  the signed bundle to Play **Internal testing**. versionCode = 1000 + run number; bump
  `versionName` in `app/build.gradle.kts` for each release.
- From a chat: `gh api -X POST repos/admintoolcrate/Stagira/actions/workflows/build.yml/dispatches -f ref=main -F 'inputs[release]=true'`.
- Then in Play Console: Internal testing → check it → **Promote release → Closed testing**
  (later Production).
- Never commit the upload keystore or `keystore.properties`.
- The Play upload key's SHA-1 is registered for Google sign-in (Drive sync) in the Google Cloud
  project's OAuth client.

## Store listing

- Text: `docs/play-store/store-listing.md`. Play Console keeps its own copy: after
  changing the file, paste the change into Grow users → Store presence → Main store listing.
  - Still to paste: remove "all nine palettes," from the "Every feature is free" line, and
    "Quiet colours, light and dark" becomes "Wine and gold, light and dark".
- Screenshots: run **screenshots.yml** (from `StoreScreenshots.kt`). It commits the 7 PNGs to
  `docs/play-store/screenshots/`. The current set (9 Dec) is in the family look, with the
  phone's top no longer clipped under two-line captions. **Upload them to Play, replacing all 7.**
  1. Count the days you keep.
  2. Every day you hold to it adds to the count.
  3. How it's all going, at a glance.
  4. A weekly review, without the guilt.
  5. Your year, in one card.
  6. No ads, no account, nothing to sell. (dark)
  7. Wine by day, gold at night. (light and dark side by side)
- Play icon and feature graphic: `tools/family_graphics.py` (see `docs/family-look.md`).
- Data safety: only "Other user-generated content" (not health info). Tags: Self-help,
  Productivity, Lifestyle, Notebook.

## Launch steps

No dates: quality comes before timing. Production launches when the app is ready and the owner
decides to deploy; until then, work goes into making it better. The steps, in order:

- [x] Testers found; closed test set up and approved; testers opted in.
- [ ] Closed test: 12+ testers opted in for 14 days in a row (check the count in Play Console).
- [ ] Dashboard → Apply for production access, when the owner chooses. Answers need: who
      tested, what feedback came in, what changed, why it's ready. **Draft answers are in
      `docs/play-store/production-access.md`**: fill in the [bracketed] parts and keep the
      "what changed" answer in step with the latest version. Google's review can take about a week.
- [ ] When approved and the owner says so: Production → Create release → latest version →
      rollout. Then add a "Get it on Google Play" button to the website.
- [ ] After launch: thank the testers and ask for a Play review.
- [ ] Ask Play support to close the old developer account (ID 5402489378001804312; the $25
      registration transaction ID is needed). Its app, `com.stagirite.ledger`, was already
      deleted. The earlier plan noted it had to be closed before February 2027.

## Things to keep in mind

- Quotes: 71 passages from the Nicomachean Ethics (Rackham) in `data/Quotes.kt`; run
  `tools/verify_quotes.py` after any change to them. They are whole sentences in inverted commas.
- Safe mode: `CrashLog` catches a startup crash and shows `CrashScreen` with the trace instead
  of closing (after the 3.16 startup crash from Tone's load order; see `ui/ToneTokens.kt`).
  Release builds keep line numbers (`-dontobfuscate`) so traces are readable.
- Don't put personal email addresses in code, and no model names in commits or docs.

## Ideas for later

- Play badge and link on the website once live.
- Ask testers' feedback for small fixes after launch.
