import java.util.ArrayList;
import java.util.Scanner;

class Question {

    String question;
    String option1;
    String option2;
    String option3;
    String option4;
    int correctAnswer;

    // Constructor
    Question(String question,
             String option1,
             String option2,
             String option3,
             String option4,
             int correctAnswer) {

        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctAnswer = correctAnswer;
    }

    // Display Question
    void displayQuestion() {

        System.out.println("\n" + question);
        System.out.println("1. " + option1);
        System.out.println("2. " + option2);
        System.out.println("3. " + option3);
        System.out.println("4. " + option4);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Question> questions = new ArrayList<>();

        // Add Questions
        questions.add(new Question(
                "What is the capital of India?",
                "Mumbai",
                "Delhi",
                "Kolkata",
                "Chennai",
                2
        ));

        questions.add(new Question(
                "Which language is used for Android Development?",
                "Python",
                "Java",
                "C++",
                "Swift",
                2
        ));

        questions.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                "this",
                "super",
                "extends",
                "implements",
                3
        ));

        questions.add(new Question(
                "Which company developed Java?",
                "Google",
                "Microsoft",
                "Apple",
                "Sun Microsystems",
                4
        ));

        int score = 0;

        System.out.println("===== Welcome to Java Quiz App =====");

        // Quiz Loop
        for (Question q : questions) {

            q.displayQuestion();

            System.out.print("Enter your answer (1-4): ");
            int userAnswer = sc.nextInt();

            if (userAnswer == q.correctAnswer) {

                System.out.println("✅ Correct!");
                score++;

            } else {

                System.out.println("❌ Wrong!");
                System.out.println("Correct Answer: Option " + q.correctAnswer);
            }
        }

        // Final Score
        System.out.println("\n===== Quiz Finished =====");
        System.out.println("Your Score: " + score + "/" + questions.size());

        // Performance Message
        if (score == questions.size()) {

            System.out.println("🏆 Excellent!");

        } else if (score >= 2) {

            System.out.println("👍 Good Job!");

        } else {

            System.out.println("📚 Keep Practicing!");
        }

        sc.close();
    }
}