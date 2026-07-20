import java.util.*;

// OOPROG(C2A) - DE LUNA, SHANISSE ANDREA M.

public class Main {

    // VALIDATION FUNCTIONS

    public static boolean isValidCharacter(String input) {
        String trimmed = input.trim();
        if (input == null) return false;
        return trimmed.matches("[a-zA-Z]");
    }

    public static char getValidChar(Scanner sc, String prompt) {
        char result = ' ';
        boolean isAgain = true;
        while (isAgain) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidCharacter(input)) {
                result = input.trim().charAt(0);
                isAgain = false;
            } else {
                System.out.println("!Invalid input. Please enter exactly one letter (e.g. A, b).!");
            }
        }
        return result;
    }

    public static boolean isValidString(String input) {
        if (input == null || input.trim().isEmpty()) return false;
        return input.trim().matches("[a-zA-Z]+");
    }

    public static String getValidString(Scanner sc, String prompt) {
        String result = "";
        boolean isAgain = true;
        while (isAgain) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidString(input)) {
                result = input.trim();
                isAgain = false;
            } else {
                System.out.println("Invalid input. Please enter letters only.");
            }
        }
        return result;
    }

    public static boolean isValidInteger(String input) {
        if (input == null || input.trim().isEmpty()) return false;
        return input.trim().matches("\\d+");
    }

    public static int getValidInt(Scanner sc, String prompt) {
        int result = 0;
        boolean isAgain = true;
        while (isAgain) {
            System.out.print(prompt);
            String input = sc.nextLine();
            if (isValidInteger(input)) {
                result = Integer.parseInt(input.trim());
                isAgain = false;
            } else {
                System.out.println("Invalid input. Please enter a whole number (e.g. 5, -3).");
            }
        }
        return result;
    }

    public static boolean isValidChoice(char choice, String allowedChoices) {
        return allowedChoices.toUpperCase().indexOf(Character.toUpperCase(choice)) != -1;
    }

    public static char getMenuChoice(Scanner sc, String prompt, String allowedChoices) {
        char result = ' ';
        boolean isAgain = true;
        while (isAgain) {
            char input = getValidChar(sc, prompt);
            if (isValidChoice(input, allowedChoices)) {
                result = Character.toUpperCase(input);
                isAgain = false;
            } else {
                System.out.println("Invalid choice. Please pick one of: " + allowedChoices);
            }
        }
        return result;
    }

    // FUNCTIONS FOR COMPUTATION
    public static void Letter_Grade(String class_names[], int class_grades[], int size) {
        for (int i=0;i<size;i++) {
            if (class_grades[i]>=98 && class_grades[i] <=100) {
                System.out.println(class_names[i] + " has a grade of A+");
            } else if (class_grades[i]>=92 && class_grades[i] <=97) {
                System.out.println(class_names[i] + " has a grade of A");
            } else if (class_grades[i]>=87 && class_grades[i] <=91) {
                System.out.println(class_names[i] + " has a grade of B+");
            } else if (class_grades[i]>=81 && class_grades[i] <=86) {
                System.out.println(class_names[i] + " has a grade of B");
            } else if (class_grades[i]>=77 && class_grades[i] <=80) {
                System.out.println(class_names[i] + " has a grade of C+");
            } else if (class_grades[i]>=71 && class_grades[i] <=76) {
                System.out.println(class_names[i] + " has a grade of C");
            } else if (class_grades[i]>=60 && class_grades[i] <=70) {
                System.out.println(class_names[i] + " has a grade of D");
            } else if (class_grades[i]>=0 && class_grades[i] <=59) {
                System.out.println(class_names[i] + " has a grade of F");
            }
        }
    }

    public static double Class_Average(int class_grades[], int size) {
        double class_sum = 0;
        for (int i=0;i<size;i++) {
            class_sum += class_grades[i];
        }

        return class_sum/size;
    }

    public static void Top_Students(String class_names[], int class_grades[], int size) {
        int max = class_grades[0];
        String topStudents="";

        for (int h=0;h<size;h++) {
            if (class_grades[h]>=max) {
                max = class_grades[h];
            }
        }

        for (int p = 0; p < size; p++) {
            if (class_grades[p] == max) {
                topStudents += class_names[p] + " ";
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = 0;
        String class_names[] = new String[0];
        int class_grades[] = new int[0];
        Boolean exit = true;
        int student_fail = 0;
        int student_pass = 0;
        boolean class_fail = false;
        double class_avg = 0;

        System.out.println("=== GOOD MORNING, TEACHER :) ===");

        while (exit) {

            System.out.println("\nA. Enter Students And Grades\nB. Compute Letter Grade\nC. Overall Classroom Performance\nD. Exit");

            char choice = getMenuChoice(sc, "\nEnter Choice: ", "ABCD");


            if (choice=='A'||choice=='a') {
                System.out.println("=======================================");
                size = getValidInt(sc, "How many students are in your classroom?: ");
                class_names = new String[size];
                class_grades = new int[size];
                System.out.println("Enter the student names:");
                for (int i = 0; i < class_names.length; i++) {
                    class_names[i] = getValidString(sc, "");
                }
                System.out.println("Enter their grades:");
                for (int j = 0; j < class_names.length; j++) {
                    class_grades[j] = getValidInt(sc, "");
                }


            } else if (choice=='B'||choice=='b') {
                System.out.println("========LETTER GRADE OF EACH STUDENT=========");
                Letter_Grade(class_names, class_grades, size);
            } else if (choice=='C'||choice=='c') {
                System.out.println("========OVERALL CLASS PERFORMANCE=========");
                Top_Students(class_names, class_grades, size);
                class_avg = Class_Average(class_grades, size);
                System.out.printf("Class Avg.: %.2f", class_avg);

                for (int j=0; j<class_names.length;j++) {
                    if (class_grades[j]<60) {
                        student_fail++;
                    } else {
                        student_pass++;
                    }
                }

                System.out.println("Those Who Passed: " + student_pass);
                System.out.println("Those Who Failed: " + student_fail);

                if (Class_Average(class_grades, size) < 70) {
                    class_fail = true;
                }

                System.out.println("Below 70?: " + class_fail);
            } else if (choice=='D'||choice=='d') {
                exit = false;
            }
        }

    }
}
