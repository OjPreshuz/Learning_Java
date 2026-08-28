package app;

import arrays.ArrayDemo;
import basics.HelloWorld;
import basics.InputDemo;
import basics.OperatorsDemo;
import basics.VariablesDemo;
import controlflow.IfElseDemo;
import controlflow.SwitchDemo;
import loops.ForLoopDemo;
import loops.WhileLoopDemo;
import methods.MethodDemo;

public class Main {
    public static void runAll() {
        System.out.println("=== Java Basics Learning Project ===");
        System.out.println("This project is organized for beginners before Object-Oriented Programming.\n");

        System.out.println("[1] Hello World");
        HelloWorld.main(new String[0]);
        System.out.println();

        System.out.println("[2] Variables and Data Types");
        VariablesDemo.main(new String[0]);
        System.out.println();

        System.out.println("[3] Operators");
        OperatorsDemo.main(new String[0]);
        System.out.println();

        System.out.println("[4] Input from Keyboard");
        InputDemo.main(new String[0]);
        System.out.println();

        System.out.println("[5] If / Else");
        IfElseDemo.main(new String[0]);
        System.out.println();

        System.out.println("[6] Switch");
        SwitchDemo.main(new String[0]);
        System.out.println();

        System.out.println("[7] For Loop");
        ForLoopDemo.main(new String[0]);
        System.out.println();

        System.out.println("[8] While Loop");
        WhileLoopDemo.main(new String[0]);
        System.out.println();

        System.out.println("[9] Arrays");
        ArrayDemo.main(new String[0]);
        System.out.println();

        System.out.println("[10] Methods");
        MethodDemo.main(new String[0]);
        System.out.println();

        System.out.println("You are now ready to move into Object-Oriented Programming.");
    }

    public static void main(String[] args) {
        runAll();
    }
}
