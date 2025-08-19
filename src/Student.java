public class Student {

    String name;
    double[] grades;

    // Variables estáticas para contar aprobados y no aprobados
    static int approvedCount = 0;
    static int failedCount = 0;

    public Student(String name, double[] grades) {
        this.name = name;
        this.grades = grades;
        // Actualizar el contador en el momento de crear el estudiante
        if (isApproved()) {approvedCount++;}
        else {failedCount++;}
    }

    public String getName() {
        return name;
    }

    public double[] getGrades() {
        return grades;
    }

    //Calcular promedio y verificar que existan datos
    public double calculateAverage() {
        if (grades == null || grades.length == 0) {
            return 0.0;}
        double sum = 0.0;
        for (double grade : grades) {
            sum = sum + grade;}
        return sum / grades.length;
    }

    //Validar si aprueba o no
    public boolean isApproved() {
        return calculateAverage() >= 3.0;
    }

    //Definir la categoria segun calificación
    public String getCategory() {
        double average = calculateAverage();
        if (average >= 4.5 && average <= 5.0) return "Excellent";
        else if (average >= 3.5 && average < 4.5) return "Good";
        else if (average >= 3.0 && average < 3.5) return "Acceptable";
        else return "Failed";
    }

    //Imprimir el resultado y categoria
    public void approvalStatus() {
        if (isApproved()) {
            System.out.println("You have passed and your level is " + getCategory());}
        else {
            System.out.println("You have failed");}
    }

    //Mostrar el conteo de quiene aprueban o no
    public static void showResultsSummary() {
        System.out.println("Approved students: " + approvedCount);
        System.out.println("Failed students: " + failedCount);
    }
}
