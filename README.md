# IT214_WORDLE

A desktop word-guessing game built with Java Swing. Find the hidden five-letter
word in six guesses. Green tiles are correct letters in the correct position,
yellow tiles are in the word in a different position, and gray tiles are not
in the word.

## Run

With a JDK installed, compile and launch from this folder:

```text
mkdir bin
javac -cp "lib\sqlite-jdbc-3.54.1.0.jar" -d bin src\*.java src\panels\*.java
java -cp "bin;lib\sqlite-jdbc-3.54.1.0.jar" src.Game
```

The database code is in `src/DatabaseManager.java`, `src/User.java`, and
`src/UserDAO.java`. Create a `DatabaseManager` to create `wordle.db` (in the
current working directory) and initialize the `users` table, then pass it to
`UserDAO` to access user records. Database methods propagate `SQLException` so
the application can report database failures.

`UserDAO.createUser` hashes passwords with SHA-256 before storing them and
rejects empty or duplicate usernames. `UserDAO.validateLogin` compares an
already-encoded hash with the stored hash; the authentication layer hashes the
submitted password before calling it. Do not store or compare plaintext passwords.

Use the keyboard or the on-screen keys to enter a guess. Press Enter to submit,
Backspace or DEL to remove a letter, and **New game** to start over. Guesses
must be in [src/words.txt](src/words.txt), which provides both possible answers
and valid guesses. Add five-letter words to that file, separated by spaces or
newlines. Blank lines and lines beginning with `#` are ignored. Entries are
case-insensitive; duplicates are ignored.

Run the game from the project root so it can find `src/words.txt`. If the file
is missing or contains an invalid entry, the game displays an error on startup.