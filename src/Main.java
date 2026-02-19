//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GradeManager manage = new GradeManager(5);

        try {
            manage.addGrade(85);
            manage.addGrade(92);
            manage.addGrade(78);
            manage.addGrade(-10);
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {  // here we used multi-catch exception to combine them and avoiding compiler confusions to the same error message bodies.
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Attempted to add grades.");
        }

        manage.displayGrades();


        System.out.println("Average grade: " + manage.calculateAverage());


        try {
            System.out.println("Highest grade: " + manage.highestGrade());
            System.out.println("Lowest grade: " + manage.lowestGrade());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        manage.sortGrades();

        double searchValue = 92;
        int index = manage.searchGrade(searchValue);
        if (index != -1) {
            System.out.println("Grade " + searchValue + " found at index " + index);
        } else {
            System.out.println("Grade " + searchValue + " not found.");
        }


        try {
            manage.addGrade(88);
            manage.addGrade(91);
            manage.addGrade(100);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finished grade addition tests.");
        }

        manage.displayGrades();
    }
}

