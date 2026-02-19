import java.util.Arrays;

public class GradeManager {
    private final double[] grades;
    private int count;


    public GradeManager(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }
        grades = new double[capacity];
        count = 0;
    }


    public void addGrade(double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        if (count >= grades.length) {
            throw new ArrayIndexOutOfBoundsException("Cannot add more grades, array is full.");
        }
        grades[count++] = grade;
        System.out.println("Grade added: " + grade);
    }


    public double calculateAverage() {
        if (count == 0) return 0;
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += grades[i];
        }
        return sum / count;
    }


    public double highestGrade() {
        if (count == 0) throw new IllegalStateException("No grades available.");
        double max = grades[0];
        for (int i = 1; i < count; i++) {
            if (grades[i] > max) max = grades[i];
        }
        return max;
    }


    public double lowestGrade() {
        if (count == 0) throw new IllegalStateException("No grades available.");
        double min = grades[0];
        for (int i = 1; i < count; i++) {
            if (grades[i] < min) min = grades[i];
        }
        return min;
    }


    public void sortGrades() {
        Arrays.sort(grades, 0, count);
        System.out.println("Grades sorted: " + Arrays.toString(Arrays.copyOf(grades, count)));
    }


    public int searchGrade(double grade) {
        for (int i = 0; i < count; i++) {
            if (grades[i] == grade) return i;
        }
        return -1; // description: means not found ,so funny.
    }


    public void displayGrades() {
        System.out.println("Current grades: " + Arrays.toString(Arrays.copyOf(grades, count)));
    }
}

