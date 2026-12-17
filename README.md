# Hello Instinct

A minimal single-screen Android app (Kotlin) used to prove that a debug APK can be
built entirely in the cloud with GitHub Actions, without a local computer.

The workflow in `.github/workflows/android.yml` runs on every push and uploads the
debug APK as a build artifact named `app-debug`.
Edited from a phone browser.
