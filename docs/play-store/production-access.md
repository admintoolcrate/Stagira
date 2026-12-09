# Applying for production access

Draft answers for Play Console → Dashboard → **Apply for production access**, to paste on
10 December 2026 once the closed test's 14 days with 12 or more testers are over. Google asks
about the closed test, the app and its readiness. Answers in [square brackets] are yours to fill in
or correct: only you know who tested and what they said. Keep every answer true; Google reads
them against the test's own numbers, and vague or copied answers are the usual reason for a refusal.

Before you start, check in Closed testing that 12 or more testers are still opted in, and that
the last 14 days were unbroken.

---

## Part 1: About your closed test

**How easy was it to recruit testers for your app?**
[Choose one: Very easy · Easy · Neither · Difficult · Very difficult]

**Describe the engagement you received from testers during your closed test.**

> [Number] testers opted in through an email list: [friends, family, colleagues; say who]. Most
> installed it in the first days and kept it on their phones for the whole test. They set up
> their own goals (things like a daily run, reading, no smoking), marked days kept, tried
> the home-screen widget and reminders, and some used Drive backup and the app lock. Several
> opened it every day, which is how the app is meant to be used: one tap a day to record a day kept.

**Summarise the feedback you received from testers, and how you collected it.**

> Feedback came [by message and in person / through Settings → Help & feedback, which opens an
> email / in a shared chat]. [What they said, e.g.: they liked how quiet and private it is, with
> no account; they found the colour choices too many; they wanted the widget to blend with their
> wallpaper; dark mode felt harsh; they wanted the app to feel more like a book of its own.]
> [Any bugs reported and fixed.]

## Part 2: About your app

**Who is the intended audience of your app?**

> Adults who want to build a habit or break one and would like to keep count privately: a daily
> run, reading, writing, no alcohol or no smoking. It is for people who don't want an
> account, ads, streak pressure or their data on someone else's server.

**Describe how your app provides value to users.**

> Stagira is a habit ledger: you name a goal and mark each day you keep it, and the app counts
> the days, shows the year at a glance and offers a gentle weekly review. If a day slips, you try
> again without losing what came before. Everything stays on the phone; there are no ads, no
> account and no analytics, and every feature is free. An optional backup goes to the person's own
> Google Drive. A widget, reminders, an app lock and short passages from Aristotle's Ethics
> complete it.

**How many installs do you expect your app to have in your first year?**
[Choose from the list; a modest honest figure, e.g. 0–10K.]

## Part 3: Your app's production readiness

**What changes did you make to your app based on what you learned during your closed test?**

> Over the test we released versions 3.19 and 3.20. [Tie each to what testers said.] The many
> colour palettes became one look: black on white by day, white on black at night, with a single
> wine and gold accent, and a simple Light / Dark choice. The widget got a transparency slider
> so it sits on any wallpaper. Dark mode became softer. The goal list now opens under a cover
> band, like a bound book, which can be switched off. Earlier, a startup crash on some phones was
> fixed and the app now shows an error page instead of closing if anything goes wrong at launch.

**How did you decide that your app is ready for production?**

> Testers used it daily for two weeks without crashes or lost data [check Play Console →
> Android vitals shows no crashes]. Everything they raised has been fixed or answered. The app
> targets Android 16, has its data safety, health and content declarations in place, a privacy
> policy, with how to delete your data, at stagira.toolcrate.cc/privacy, and backup and restore have been
> checked from a fresh install. Its features are complete, all free, and there is nothing
> unfinished behind them.

---

After sending: Google's review can take up to about a week. When it's approved, Production →
Create release → choose the latest bundle from the library → roll out, then add a "Get it on
Google Play" button to the website.
