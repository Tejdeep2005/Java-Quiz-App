import java.util.*;

class Question {
    private int id;
    private String questionText;
    private List<String> options;
    int correctAnswerIndex;

    public Question(int id, String questionText, List<String> options, int correctAnswerIndex) {
        this.id = id;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public boolean isCorrectAnswer(int index) {
        return index == correctAnswerIndex;
    }
}

class Quiz {
    private List<Question> questions = new ArrayList<>();

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public List<Question> getQuestions() {
        return questions;
    }
}

class User {
    private String username;
    private String password; // In real app, store hashed

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean authenticate(String pass) {
        return this.password.equals(pass);
    }
}

public class QuizManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, User> users = new HashMap<>();
    private static Quiz quiz = new Quiz();

    public static void main(String[] args) {
        // Add sample users
        users.put("admin", new User("admin", "admin123"));
        users.put("user1", new User("user1", "user123"));

        // Add sample questions
        quiz.addQuestion(new Question(1, "What is the capital of France?",
                Arrays.asList("Berlin", "London", "Paris", "Madrid"), 2));
        quiz.addQuestion(new Question(2, "Which language runs in a web browser?",
                Arrays.asList("Java", "C", "Python", "JavaScript"), 3));
        quiz.addQuestion(new Question(3, "Who developed Java?",
                Arrays.asList("Apple", "Microsoft", "Sun Microsystems", "Google"), 2));

        System.out.println("Welcome to Online Quiz Management System");
        while (true) {
            System.out.println("\n1. Login\n2. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            if (choice == 1) {
                login();
            } else if (choice == 2) {
                System.out.println("Thank you for using the system!");
                break;
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void login() {
        System.out.print("Enter username: ");
        String uname = scanner.nextLine();
        System.out.print("Enter password: ");
        String pass = scanner.nextLine();

        User user = users.get(uname);
        if (user != null && user.authenticate(pass)) {
            System.out.println("Login successful!");

            if (uname.equals("admin")) {
                adminMenu();
            } else {
                userMenu(uname);
            }
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add Question");
            System.out.println("2. View Questions");
            System.out.println("3. Logout");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addQuestion();
            } else if (choice == 2) {
                viewQuestions();
            } else if (choice == 3) {
                System.out.println("Logging out...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void addQuestion() {
        System.out.print("Enter question text: ");
        String qText = scanner.nextLine();
        List<String> options = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            System.out.print("Option " + i + ": ");
            options.add(scanner.nextLine());
        }
        System.out.print("Enter correct option number (1-4): ");
        int correct = scanner.nextInt() - 1;
        scanner.nextLine();

        int newId = quiz.getQuestions().size() + 1;
        Question q = new Question(newId, qText, options, correct);
        quiz.addQuestion(q);
        System.out.println("Question added!");
    }

    private static void viewQuestions() {
        List<Question> questions = quiz.getQuestions();
        for (Question q : questions) {
            System.out.println("Q" + q.getId() + ": " + q.getQuestionText());
            List<String> options = q.getOptions();
            for (int i = 0; i < options.size(); i++) {
                System.out.println("\t" + (i + 1) + ". " + options.get(i));
            }
        }
    }

    private static void userMenu(String username) {
        System.out.println("Welcome, " + username + "! Starting quiz...");
        List<Question> questions = quiz.getQuestions();
        int score = 0;
        for (Question q : questions) {
            System.out.println("\n" + q.getQuestionText());
            List<String> options = q.getOptions();
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }
            System.out.print("Your answer (1-4): ");
            int ans = scanner.nextInt() - 1;
            scanner.nextLine();

            if (q.isCorrectAnswer(ans)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer was: " + 
                    options.get(q.correctAnswerIndex));
            }
        }
        System.out.println("\nQuiz finished! Your score: " + score + "/" + questions.size());
    }
}
