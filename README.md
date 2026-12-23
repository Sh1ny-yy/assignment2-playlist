1) This project is a simple music application.
   It has three main classes: artist, song and playlist.
   The program allows users to add, remove, move and play songs, it also counts plays, likes and finds the most played song.
   ![Class diagram](doc/classes.png)
2) Compile:

bash
javac -d out src/*.java

Run Main:

bash
java -cp out Main

Run tests:

bash
java -cp out LabTests

![Main output 1](doc/screenshots/main1.png)

![Main output 2](doc/screenshots/main2.png)

![Tests](doc/screenshots/test.png)

3) The getArtist() method returns the original Artist object because Artist is immutable. Its fields cannot be changed after creation.

The getSongs() method returns a copy of the array to protect the original array from outside changes.

Playlist and Song have an aggregation relationship because songs can exist without a playlist and can be shared between different playlists.

I had a bug in the mostPlayed() method. I compared each song with the previous song instead of the most played one. Because of this, the method sometimes returned the wrong song. I fixed it by comparing each song with the current best song.
