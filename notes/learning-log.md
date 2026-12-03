# Learning Log

One paragraph per milestone: what broke and how it was fixed. Interview material.

## Milestone 0 — Project scaffold

Scaffolded the full Gradle project by hand (no Android Studio wizard): version
catalog, KSP + Room, ViewBinding, two activities, and the complete MVVM + Room
data layer. The trickiest decisions were storing money as `Long` cents and
keeping USD/KHR totals separate instead of summing them into one meaningless
number. The project folder was accidentally wiped mid-session; all files were
restored and recommitted, and the color palette was updated to a dark fintech
theme (navy/emerald/royal blue) at the same time. Still to verify: first Gradle
sync in Android Studio and a run on a physical device.
