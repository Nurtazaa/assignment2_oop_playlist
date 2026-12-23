# Assignment 2 — Playlist (Java OOP)

This project implements the core data model of a music application in Java 17+ using encapsulation, private fields, defensive copying, and plain arrays without ArrayList or exceptions. Artist is modeled as an immutable entity with validation and fallback defaults, while Song tracks play counts, likes, formatting, and its associated artist. Playlist manages ordered song collections with duplicate prevention, gap-free removal, reordering, and defensive array copies. Both Main and LabTests demonstrate normal, boundary, invalid, and shared-reference scenarios.

![Class Diagram](docs/classes.png)

## Compile and Run

Run from the project root (assignment2-playlist/):

javac -d out src/*.java
java -cp out Main
java -cp out LabTests

- Main output screenshot: docs/screenshots/Main_results.png
- LabTests output screenshot: docs/screenshots/LabTests_results.png

## Design Notes

- Why getArtist() can return the object itself while getSongs() must return a new array: Artist is immutable (all fields are final and there are no setters), so callers cannot mutate its internal state. By contrast, Playlist's internal Song[] buffer is mutable state; returning a fresh copy prevents external code from overwriting or nulling slots behind the playlist's back.
- Why the link between Playlist and Song is aggregation: A Song can exist independently of any single Playlist and can be referenced by multiple playlists at the same time (for example, Softcore shared across Morning and Shared). Removing a song from a playlist or discarding a playlist does not destroy the Song object itself.
- Bug encountered and fix: While implementing remove(int index), shifting elements left without properly decrementing count and clearing the final slot (songs[count] = null) risked leaving a stale reference at the end of the array. Fixing the shift loop bounds and nullifying the freed last slot kept the array consistent.

## AI Use

- Tool: Gemini.
- Purpose and parts of code: Used to draft initial class skeletons, expand LabTests to 12 checks (normal, boundary, invalid, and defensive copy), and verify README structure against the assignment rubric; compilation, execution, screenshots, and final repository setup were done locally.
- IDE AI completion: Turned off before defense.
