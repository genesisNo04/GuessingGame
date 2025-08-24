package org.example;

import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class Main {

    /**
     * select a level then start guess number from 1-100
     * if you guess right under the number of attempt you win
     * @param args
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();
        int guessNumber = random.nextInt(1, 101);

        int numberOfGuess = 0;

        System.out.println("""
                Welcome to the Number Guessing Game!
                I'm thinking of a number between 1 and 100.
                """);
        System.out.println("""
                Please select the difficulty level:
                1. Easy (10 chances)
                2. Medium (5 chances)
                3. Hard (3 chances)
                """);


        System.out.print("Please enter level you want to play: ");
        String level = scanner.nextLine();

        switch (level.toLowerCase()) {
            case "easy":
                numberOfGuess = 10;
                break;
            case "medium":
                numberOfGuess = 5;
                break;
            case "hard":
                numberOfGuess = 3;
                break;
        }

        System.out.printf("""
                Great! You have selected the "%s" difficulty level.
                Let's start the game!
                %n""", level);


        int attemp = 0;

        while (numberOfGuess > 0) {
            System.out.print("Please enter your guess (1-100): ");
            int guess = scanner.nextInt();

            attemp++;

            if (guess == guessNumber) {
                System.out.println("Congratulations! You guessed the correct number in " + attemp + " attempts.");
                break;
            } else {
                if (guess > guessNumber) {
                    System.out.println("Incorrect! The number is less than " + guess + ".");
                } else {
                    System.out.println("Incorrect! The number is greater than " + guess + ".");
                }
            }
            numberOfGuess--;
            if (numberOfGuess == 0) {
                System.out.println("Out of guesses, better luck next time!!!");
            }
        }
    }
}