
import java.util.Scanner;
 

public class dayone {
    public static void main(String[] args) {
        String[] questions = { "1) Which component of Java is responsible for executing Java bytecode?",
                "2) Which principle of OOP is achieved by method overriding?",
                "3) Which keyword prevents a class from being inherited?",
                "4)Which of the following is NOT a feature of Java?",
                "5) What is the default value of an instance variable of type boolean in Java?"
        };
        String[][] options = { { "1) JDK\n",
                "2) JRE\n",
                "3) JVM\n",
                "4) JAR" },
                { "1) Encapsulation\n",
                        "2) Inheritance\n",
                        "3) Polymorphism\n",
                        "4) Abstraction" },
                { "1) static\n",
                        "2) final\n",
                        "3) private\n",
                        "4) const" },
                { "1) Platform Independent\n",
                        "2) Object-Oriented\n",
                        "3) Pointer Arithmetic\n",
                        "4) Automatic Garbage Collection" },
                { "1) true\n",
                        "2) false\n",
                        "3) null\n",
                        "4) 0" }
        };

        int[] answers = { 3, 3, 2, 3, 2 };
        int score = 0;
        int guess;
        Scanner sc = new Scanner(System.in);

        System.out.println("#####################");
        System.out.println("Welcome to java quiz");
        System.out.println("#####################");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (String option : options[i]) {
                System.out.print(option);
            }
            System.out.println("Enter the correct option(1-4): ");
            guess = sc.nextInt();
            System.out.println("##########################");
            if (guess == answers[i])
                score += 1;

        }

        System.out.println("Your score: " + score + "/" + questions.length);
        sc.close();
        sc.close();

    }
}