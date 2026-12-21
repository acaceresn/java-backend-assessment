# java-backend-assessment

This project implements `getAuthorHistory(String author)`. It queries the HackerRank mock API and returns the author's bio when available, followed by article titles across all result pages. If an article has no title, it uses `story_title` when available.

## Build and run

Tested with Amazon Corretto 24.0.2 in IntelliJ IDEA.

1. Open the repository in IntelliJ IDEA and load `pom.xml` as a Maven project.
2. Run `mvn clean compile` from the repository root.
3. Run `Main.java` in IntelliJ IDEA. The program prints the history for the sample author.
4. To try another author, change the username in `Main.java` and run it again.

An internet connection is required to call the HackerRank mock API.