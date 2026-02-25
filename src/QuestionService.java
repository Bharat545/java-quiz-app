import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[10];
    String[] selection = new String[10];

    public QuestionService() {
        questions[0] = new Question(1, "size of int", "2", "6", "4", "8", "4");
        questions[1] = new Question(2, "size of double", "2", "6", "4", "8", "8");
        questions[2] = new Question(3, "size of char", "2", "6", "4", "8", "2");
        questions[3] = new Question(4, "size of long", "2", "6", "4", "8", "8");
        questions[4] = new Question(5, "size of boolean", "1", "2", "4", "8", "1");
        questions[5] = new Question(6, "size of float", "2", "4", "6", "8", "4");
        questions[6] = new Question(7, "Which keyword is used to inherit a class?", "implement", "inherits", "extends", "super", "extends");
        questions[7] = new Question(8, "Which method is the entry point of Java program?", "start()", "run()", "main()", "init()", "main()");
        questions[8] = new Question(9, "Which operator is used for comparison?", "=", "==", "!=", "+", "==");
        questions[9] = new Question(10, "Which keyword is used to create an object?", "class", "new", "object", "create", "new");

    }

    public void playQuiz() {
        int i = 0;
        for (Question q : questions) {
            System.out.println("Question no. : " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            System.out.print("Your answer: ");
            selection[i] = sc.nextLine();
            i++;

        }

        System.out.println("My answers are:");

        for (String s : selection) {
            System.out.println(s);
        }

    }

    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            Question que = questions[i];
            String actualanswer = que.getAnswer();
            String userAnswer = selection[i];
            if (actualanswer.equals(userAnswer)) {
                score++;
            }
        }
        System.out.println("Your Total score out of: " + questions.length+" is "+score);
    }
}