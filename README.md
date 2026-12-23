Assignment 2: Playlist

1. What the program does

![Class diagram](docs/classes.png)

This program is a simple core of a music app built with three classes: Artist, Song, and Playlist. An Artist stores immutable details about a musician (name, genre, and debut year). A Song belongs to one artist and tracks its duration, plays, and likes. A Playlist keeps songs in a fixed array, lets you add, remove, reorder, and play them, and allows the same song object to be shared across multiple playlists. All classes validate input so invalid data never crashes the program.

2. How to compile and run

Compile:
javac -d out src/*.java

Run Main:
java -cp out Main

Run tests:
java -cp out LabTests

Main output:
![Main output](docs/screenshots/MainOutput.png)

Tests output:
![Tests output](docs/screenshots/LabTestsOutput.png)

3. Questions

Why may getArtist() return the object itself, while getSongs() must return a new array?
Artist cannot change after creation (all fields are final and there are no setters), so returning it is safe. Playlist uses an array that can change. If getSongs() returned the real array, someone could change its items and break the playlist. Returning a copy keeps the playlist safe.

Why is the link between Playlist and Song an aggregation?
A song can live without a playlist. The same song can be in two playlists at once, and if we delete a playlist, the song still exists.

One bug I met and how I fixed it:
In Artist.java, I wrote debutYear >= 1990 instead of 1900, and year <= debutYear in isActiveIn(). Also, I had a typo getaaaArtist() in Song.java and called getDurationSeconds() instead of getSeconds() in LabTests.java. I fixed these lines, and all tests passed.

4. AI use

I used Gemini to double-check my code against the assignment specification, help write the test cases in LabTests.