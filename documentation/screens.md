# Screens

Every screen in the app, what is on it and where its code lives (paths under
`app/src/main/java/com/stagirite/ledger/ui/` unless given). `LedgerApp.kt` holds the navigation
between them, the dialogs shared by several screens (try again, PIN, passphrase) and the glue to
the store, sync and private titles.

## Opening

- **The cover** (`Cover.kt`, `CoverGate`): started from the launcher with "Cover on opening" on,
  Stagira's cover fills the screen for 1.4 s: the cloth, the tally mark in gold, the name, a
  short rule and "ToolCrate". A tap lifts it. Never for a widget, shortcut, notification or
  rotation.
- **Lock** (`LockScreen.kt`): with the app lock on, the ledger waits behind the phone's
  fingerprint, face or screen lock.
- **Guide** (`GuideScreen.kt`): on first launch, a short optional introduction ending in a page
  to set up a first goal; also from Settings → About → Show the guide.
- **Safe mode** (`CrashScreen.kt`): if the app crashed while opening, the next launch shows the
  error with Try again, Copy and Send instead of crashing again.

## Goals (home)

`GoalListScreen` in `GoalScreens.kt`. The first tab of two (`HomeNav` in `OverviewScreen.kt`).

- The cover band (`CoverBand`, 64 dp) at the top: the mark and the name, with Sort and Settings
  on the right. Long-press the name to open private titles.
- Today's date, then one row per goal: icon, title (a private goal's cover name), the count in
  Garamond, a progress line toward the next milestone or the target.
- Tap a row for its page; long-press for Log a slip or Archive, each with Undo.
- The floating + button: tap for a new goal; hold for Quick log (any goal's slip or urge
  resisted, a new goal, the weekly review). Also from the launcher icon's long-press shortcuts.
- Archived goals sit below, folded.
- **New goal and edit** (also in `GoalScreens.kt`): Vice or Virtue first, then the name and start;
  why, target, weekdays and a private title under "More options". Suggestions fill in icon and type.

## A goal's page

`GoalDetailScreen` in `GoalScreens.kt`.

- The count large (`LedgerType.hero`), "since" with its date (tap to move the start), the next
  milestone, and the goal's reason beside an accent line.
- For a Vice: Resisted an urge (one tap, with Undo). For both: Log a slip (Today, Yesterday or
  another day), then Try again with a passage.
- Tabs: **Calendar** (month view, and a year of twelve small months; tap a day to log or remove
  a slip or add a note), **Insights** (the progress card, `ProgressCard.kt`; figures; the runs
  chart, `RunsChart.kt`), **History** (every run, slips with their notes).
- Milestones passed and to come; a reminder for this goal (`GoalReminder.kt`).
- The menu: Edit, Archive, Delete (with Undo).

## Overview

`OverviewDashboard` in `OverviewScreen.kt`, the second tab.

- Summary (days kept, share of days, kept this month), this week, the year card's entry
  (`YearReviewScreen.kt`), milestones coming up, and one calendar for all goals.
- Once a month after the first week, a suggestion to set up sync or a backup if neither is on.
- **Weekly review** (`WeeklyReviewScreen.kt`): the last seven days against the seven before,
  then a line per goal. From Overview, Quick log or the weekly notification.
- **Your year** (`YearReviewScreen.kt`): days kept with nothing slipped, longest run,
  milestones, urges resisted and a line per goal, on Stagira's cloth; any earlier year; share as
  an image, with names left off if you like (private goals are never named).

## Settings

`SettingsScreen.kt`. The sections follow the family's order (`docs/family-look.md`, "Settings"):

| Section | Cards and rows |
|---|---|
| Appearance | One row, "Theme, cover and widgets", opening the Appearance page |
| Your ledger | Personalise: Passages from Aristotle, Milestone celebrations, Vibration |
| Reminders | Daily and weekly: the daily reminder and its time, the weekly review notification; a pointer to per-goal reminders |
| Privacy | Lock and privacy: App lock, Lock after, Hide in recent apps, Hide widgets while locked, and what leaves the phone. Private titles: set, change or remove the PIN |
| Your data | Sync: connect Google Drive, passphrase, Sync now, Disconnect. Backup and export: automatic backup file, Export, Import (merges) |
| About | Stagira: the name, goals, guide, privacy policy, website, sources and licences, version. Help & feedback: bug report, feature request (and beta updates on GitHub copies). Free, with no ads: the support link. The family: Lyceum, Telos, Kairos and Galene, each with its mark and one line, opening its website |

Rows: title in `titleMedium`, one line of detail in `bodyMedium` muted, the switch or action on
the right (`SwitchRow`, `SettingRow`). Section names use `SectionHeading` (`Components.kt`): a
short accent rule above the name in `titleSmall`.

### Appearance

`AppearanceScreen.kt`: a live preview of the goal list and a goal's page, Theme (`Light · Dark`;
follows the phone until chosen), Cover on opening, and Widget transparency (0–100 % in steps of
10, with a preview over a plain stand-in wallpaper; placed widgets redraw when you let go).

## Outside the main screens

- **Goal widget setup** (`widget/WidgetSetup.kt`): choose the goal a Goal widget shows; asks for
  the lock first when it is on.
- **Record an urge** (`intake/RecordUrgeActivity.kt`): Kairos's request; pick the goal, confirm.
- **Pick a goal** (`intake/GoalLinks.kt`): Lyceum's request; pick one of your goals.
- **Feedback** (`FeedbackDialog.kt`): the bug report or feature request form, showing exactly what
  will be sent.
