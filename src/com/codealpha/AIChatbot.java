package com.codealpha;

import java.util.Scanner;

public class AIChatbot {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🤖 AI Chatbot Started");
        System.out.println("Type 'bye' to exit");

        while(true) {

            System.out.print("\nYou: ");
            String user = sc.nextLine().toLowerCase();


            if(user.contains("hello") || user.contains("hi")) {

                System.out.println("Bot: Hello! How can I help you?");

            }
            else if(user.contains("name")) {

                System.out.println("Bot: My name is CodeAlpha AI Chatbot.");

            }
            else if(user.contains("java")) {

                System.out.println("Bot: Java is an object-oriented programming language.");

            }
            else if(user.contains("how are you")) {

                System.out.println("Bot: I am good. Thank you!");

            }
            else if(user.contains("bye")) {

                System.out.println("Bot: Goodbye! Have a nice day.");
                break;

            }
            else {

                System.out.println("Bot: Sorry, I don't understand.");

            }

        }

        sc.close();
    }
}
