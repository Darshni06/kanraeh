# Kanraeh: Offline Migraine & Hormone Companion

An offline, one-tap migraine and hormone companion for women with PCOS that turns logs into plain-language stories.

**Landing page:** https://kanraeh-landing.vercel.app · **Case study:** https://darshni-portfolio.pages.dev/projects/kanraeh · Android V1, sideloaded APK

## The problem
Women with PCOS and migraines are asked to track attacks, cycle, mood, food, water, sleep and medicines. But the moments that matter most are when they are in pain and light-sensitive, and can't read or type. Skippable notifications get ignored, and cheerful messages feel fake. Without logged patterns, neither she nor her doctor can see what links hormones, habits and attacks.

## What it does
- **One-tap logging** with four tabs: Today, My body, Patterns, Me
- **Attack mode:** a full-screen view with seven labelled pain faces, a tappable head outline, undo and auto-close
- **A small avatar companion** that walks in with one question and big answer buttons, instead of a skippable notification. It is gated by quiet hours, a daily cap and a back-off after three ignored prompts, and it stays still during an attack.
- **Story Cards** that turn your own counts into timelines, with an expandable evidence panel
- **Fully offline:** everything stays on the phone, encrypted

## Key decisions
- **Principle-led design.** Fogg's behaviour model shaped one-tap logging and prompts timed to when she is able to answer. The Persuasive Systems Design categories shaped dialogue, credibility and restraint.
- **Offline by design:** Room with SQLCipher, a Keystore-backed key, blocked screenshots, no account and no cloud.
- **Prototyped in Figma and HTML, then built in Compose.** The app blocks screenshots by design, so visuals come from the prototype and phone photos.
- **Sideloaded APK,** so the overlay and notification permissions work without store review.

## Tech
Kotlin, Jetpack Compose, Room + SQLCipher, WorkManager

## Run locally
1. Install Android Studio and clone the repo: `git clone https://github.com/Darshni06/kanraeh`
2. Open the project, let Gradle sync, and run it on an Android device (it was compiled for API 34).
3. Grant overlay and usage-access permissions for the avatar companion.

## Status and limitations
- A running V1 tested on **one Vivo phone**. Background timing is fragile on Vivo, and without the overlay permission the avatar doesn't appear.
- **No user evaluation, clinician input or ethics review.** No effect on logging, mood or migraine has been measured.
- It logs low mood but has **no crisis pathway yet**, and the safety wording isn't clinician-reviewed.
- The knowledge file is a placeholder, so Story Cards show your own counts but not real science explanations.
- The app lock is off by default, and the doctor PDF is unencrypted once saved.
- **Next:** a 7-week n-of-1 feasibility pilot, a fixed-time prompt mode for comparison, a crisis pathway and a clinician-reviewed knowledge file.
