# Stagira: status

The state of the app, the Play launch and what comes next, kept up to date at the end of each
working chat so a new chat can pick up from here. Read `CLAUDE.md` and `docs/family-look.md`
first; update this file before you finish.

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

- **3.20, version code 1088** (build run 88): on Internal testing. Promote it to Closed testing
  if not done yet.
- 3.19 and 3.20 brought in the ToolCrate family look, from the "Visual Style" chat:
  - wine cloth `#2C1418` and gold foil `#DDB46C` only (wine by day, gold at night);
  - Theme Light / Dark (the accent picker and widget styles are gone);
  - a widget transparency slider, with widget setup only choosing the goal;
  - the wine cover band at the top of the goal list, and "Cover on opening" under Appearance;
  - a softer dark mode.
- The design language is shared by Stagira, Lyceum, Telos, Kairos and Galene. The "Visual Style"
  chat pushes updates to branch `claude/intelligent-bohr-hgyu1x`. Merge it into `main` when it
  has new commits, before any UI, widget, store-graphic or website work.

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

## Launch timeline

The Todoist plan, from 19 November. If Google is slower, everything moves back by the same
number of days.

- [x] Testers found; closed test set up and approved; testers opted in.
- [ ] **9 Dec:** the 14 days with 12+ testers end. Check the count hasn't dropped below 12.
- [ ] **10 Dec:** Dashboard → Apply for production access. Answers need: who tested, what
      feedback came in, what changed (the family-look redesign, the cover, fixes), why it's
      ready. Google's review can take up to about a week. **Draft answers are in
      `docs/play-store/production-access.md`**: fill in the [bracketed] parts (tester count,
      how they were found, what they said, expected installs) and paste them in.
- [ ] **~17 Dec:** when approved, Production → Create release → latest version → rollout.
      Then add a "Get it on Google Play" button to the website.
- [ ] **18 Dec:** thank the testers and ask for a Play review.
- [ ] **By mid-January 2027:** ask Play support to close the old developer account (ID
      5402489378001804312; the $25 registration transaction ID is needed). Its app,
      `com.stagirite.ledger`, was already deleted. It must be closed before February 2027.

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
