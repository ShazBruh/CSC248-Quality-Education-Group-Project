# CSC248-Quality-Education-Group-Project ()
A CSC248 (Fundamental of Data Structures) course coding project of semester 3 CSC110 UiTM Perlis students. We are making a project caled CAREER & OCCUPATIONAL MATCHING VIA PERSONALITY & STUDY SYSTEM (COMPASS). In a nutshell, this system helps students or graduates to choose their careers based on the evaluation given by the system's algorithm.

> [!IMPORTANT]
> Complete this project ASAP! (Due Week 14)

## Task Distribution
- Shazwan: Develop the hardest parts (Main implemenetation, .txt record listings and Utility class)
- Kamil: Construct Data structures ADT classes (Node, LinkedList, Stack and Queue classes)
- Firash: Construct basic ADTs and UI wrapper (User, Question, History, Career, and UI classes)
- Haziq: Make report, presentation slide and test the system. Task will explained in detail in WhatsApp
- Amsyar: Make report, presentation slide and test the system. Task will explained in detail in WhatsApp

## Detailed Overview for KAMIL
Do not use AI to construct Data Structure ADTs. You may refer to the classes given in previous practices inside Madam Nora Yanti's folder in UFuture. By refer, I do NOT mean copy and pasting, but rather rewrite it back and make some few adjustments. Node, LinkedList and Queue should be available in the folder, except Stack class. You should construct the Stack class by yourself, but if you understand what have you done in Node, LinkedList and Queue class, you should be able to construct the Stack class easily. Below are the required classes for class Stack:
1. push(E data): Push/insert data into the stack
2. pop(): Return the first(top) occurrence of data in the stack, and removing it.
3. peek(): Return the first(top) occurence of data in the stack, but does NOT remove it.
4. isEmpty(): Returns boolean; true if there are no data, false if there are at least ONE data inside the stack.

## Detailed Overview for FIRASH
Do not use AI to construct class ADTs. Compared to Kamil, your are slightly easier. Based on the ERD, construct the User, Question, History, Career and UI classes. Other than class UI, all of them are basic classes with constructors, adders, getters and printers without any complex processes. Do note that:
- An attribute inside History is using a data type Question, so make sure to construct class Question first.
- Class Question and Career will be used to load questions.txt and careers.txt. Just a heads up.
- Class User may look intimidating. To test, do NOT feed to an AI and ask it to check. Instead, debug yourself by constructing a main() method and check if the classes are usable.

For the UI wrapper class, we will be using Java's built in JOptionPane. Refer to https://www.geeksforgeeks.org/java/java-joptionpane/ and make a static methods that "wraps" or simplify the built-in methods. A simple analogy for wrapper methods is a TV's remote control. User don't want to know the insides or how it actually works. User want to use the remote control by simply pushing buttons on it. Simple. Refer to src/ExampleWrapperClass.java in Shazwan's branch for example wrapper methods.
