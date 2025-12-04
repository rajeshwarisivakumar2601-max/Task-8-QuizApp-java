import java.util.Scanner;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String q, String[] op, int ans) {
        question = q;
        options = op;
        correctAnswer = ans;
    }

    public Question() {
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] quiz = {
            new Question("1. What is the capital of India?",
                    new String[]{"1. Delhi", "2. Mumbai", "3. Kolkata", "4. Chennai"}, 1),

            new Question("2. Which language is used for Android development?",
                    new String[]{"1. Java", "2. Swift", "3. Python", "4. Ruby"}, 1),

            new Question("3. Who invented Java?",
                    new String[]{"1. James Gosling", "2. Dennis Ritchie", "3. Guido Van Rossum", "4. Tim Berners-Lee"}, 1)
        };

        int score = 0;

        for (Question q : quiz) {
            System.out.println(q.question);
            for (String op : q.options) {
                System.out.println(op);
            }
            System.out.print("Enter your answer (1-4): ");
            int ans = sc.nextInt();

            if (ans == q.correctAnswer) {
                System.out.println("✔ Correct!\n");
                score++;
            } else {
                System.out.println("✘ Wrong! Correct answer is: " + q.correctAnswer + "\n");
            }
        }

   
        System.out.println("🎉 Quiz Completed!");
        System.out.println("Your Score: " + score + "/" + quiz.length);

        sc.close();
    }
}
