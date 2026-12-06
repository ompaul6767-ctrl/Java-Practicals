import java.util.Scanner;

class Question {
    void evaluateAnswer(int a) {
        System.out.println("Evaluating Answer");
    }
}

class MCQQuestion extends Question {
    @Override
    void evaluateAnswer(int a) {
        if (a == 2)
            System.out.println("Correct Answer");
        else
            System.out.println("Wrong Answer");
    }
}

class TrueFalseQuestion extends Question {
    @Override
    void evaluateAnswer(int a) {
        if (a == 1)
            System.out.println("Correct Answer");
        else
            System.out.println("Wrong Answer");
    }
}

public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question q;
        int a;

        try {
            System.out.println("1. Java is a programming language?");
            System.out.println("1.True  2.False");
            System.out.print("Enter answer: ");

            a = sc.nextInt();

            if (a < 1 || a > 2)
                throw new Exception();

            q = new TrueFalseQuestion();
            q.evaluateAnswer(a);

            System.out.println("\n2. Which language is used for Java?");
            System.out.println("1.HTML  2.Java  3.CSS  4.SQL");
            System.out.print("Enter answer: ");

            a = sc.nextInt();

            if (a < 1 || a > 4)
                throw new Exception();

            q = new MCQQuestion();
            q.evaluateAnswer(a);

        } catch (Exception e) {
            System.out.println("Invalid Input!");
        }

        sc.close();
    }
}