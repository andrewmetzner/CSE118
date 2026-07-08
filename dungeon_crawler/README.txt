Andrew Metzner #01117427
CSE 118 AM - Spring 2025

Tower of Syntax, a Java Dungeon Crawler

* This Dungeon Crawler is written in the Java programming language...
  with the purpose of teaching the Java programming language!

=======================================

Current version ready for execution:
package v2

Project structure:

Main.java 
	- this is the main method, where the program is executed from
	- the while loop that runs the game (aka the game loop) is contained here
	
PlayerProfile.java
	- this is where all fields and methods related to the player's profile are
	- tracks user data and authentication
	
Question.java
	- this is where all field and methods related to questions (monster encounters) are
	- models quiz challenges with topics/keywords

=======================================

The premise of the game:

1. Register a player profile, requiring a username and password
2. Choose topics related to CSE 118 level of Java programming you are interested in being challenged with 
3. Bug monsters appear with questions related to the topics you choose
4. Answer correctly and you will move up a level and you will get points, based off how fast you answer 
[this program uses System.currentTimeMillis() to calculate based off start and end of monster encounters to determine your points!]
5. Answer incorrectly and you will lose one life
6. The game loop ends once the player's life reaches 0 or if the player chooses not to continue.
7. After the game loop ends, a Scoreboard of high scores is displayed.

=======================================

Topics/keywords for questions are related to CSE118:
- primitive variables
- reference variables
- classes
- objects
- access modifiers
- static methods
- boolean operators
- relational operators
- decisions
- loops
- arrays

=======================================