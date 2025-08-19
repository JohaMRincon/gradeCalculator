import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // validación de entrada de cantidad de estudiantes
        int numberOfStudents;
        while (true) {
            System.out.print("Enter the number of students: ");
            if (sc.hasNextInt()) {
                numberOfStudents = sc.nextInt();
                sc.nextLine(); // limpiar buffer
                if (numberOfStudents > 0) break;
                System.out.println("It must be a positive number.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                sc.next(); // descarta entrada inválida
            }
        }

        Student[] students = new Student[numberOfStudents];

        int passedCount = 0;
        int failedCount = 0;

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\n=== Student " + (i + 1) + " ===");

            System.out.print("Enter the name: ");
            String name = sc.nextLine();

            // solicitar 3 notas y validar que estén en el rango correcto y sean números
            double[] grades = new double[3];
            for (int j = 0; j < 3; j++) {
                while (true) {
                    System.out.print("Enter grade " + (j + 1) + " (0.0 - 5.0): ");
                    if (sc.hasNextDouble()) {
                        double g = sc.nextDouble();
                        if (g >= 0.0 && g <= 5.0) {
                            grades[j] = g;
                            break; // si la nota es valida, salir de while
                        } else {
                            System.out.println("Invalid grade. It must be between 0.0 and 5.0.");
                        }
                    } else {
                        System.out.println("Invalid input. Please enter a number.");
                        sc.next(); // descarta entrada no numérica
                    }
                }
            }
            sc.nextLine(); // limpiar buffer

            students[i] = new Student(name, grades);

            // conteo de aprobacion y no aprobacion
            if (students[i].calculateAverage() >= 3.0) {
                passedCount++;
            } else {
                failedCount++;
            }
        }

        // Mostrar el listado de estudiantes
        System.out.println("\n--- Students List ---");
        for (Student st : students) {
            System.out.println("Name: " + st.getName() +
                    " - Average: " + st.calculateAverage() +
                    " - Category: " + st.getCategory());
        }

        // ver el conteo de resultados
        System.out.println("\nTotal students passed: " + passedCount);
        System.out.println("Total students failed: " + failedCount);

        sc.close();
    }}