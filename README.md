# Guided enrolment for the wristband tent

![arm64](https://img.shields.io/badge/ABI-arm64--v8a-lightgrey) ![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![MIT](https://img.shields.io/badge/license-MIT-green)

## What's new

**0.1.0** — first cut

- SDK-driven oval capture with coaching
- Your own review panel
- Quality and duplicate checks
- Retake before saving

**Unreleased** — planned

- Capture two angles per person
- Show the quality report on the review panel
- Re-enrol flow for people who keep failing
- Large-text mode for assisted enrolment

## About

A guided capture screen that coaches the guest into a good enrolment photo before saving them. Links a wristband to the face of the person it was issued to, so lost or swapped bands are caught.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## Getting started

1. `app/libs/` needs the FaceOnLive aar (plus the capture module for the guided screen); it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
2. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
3. Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
4. Deploy to a phone, not an emulator.
5. Tap *Start enrolment*, follow the oval, then fill in the name and the wristband no. on the review panel.

## Links

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow.
