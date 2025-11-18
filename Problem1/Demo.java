package Problem1;

public class Demo {
    /**
     * Main method to test Person, Student, Teacher, and CollegeStudent classes
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create and test Person object
        Person bob = new Person("Coach Bob", 27, "M");
        System.out.println("Person: " + bob);
        
        // Create and test Student object
        Student lynne = new Student("Lynne Brooke", 16, "F", "HS95129", 3.5);
        System.out.println("Student: " + lynne);
        
        // Create and test Teacher object
        Teacher mrJava = new Teacher("Duke Java", 34, "M", "Computer Science", 50000);
        System.out.println("Teacher: " + mrJava);
        
        // Create and test CollegeStudent object
        CollegeStudent ima = new CollegeStudent("Ima Frosh", 18, "F", "UCB123", 4.0, 1, "English");
        System.out.println("College Student: " + ima);
        
        // Test additional functionality
        System.out.println("\n--- Testing Additional Functionality ---");
        
        // Test getter methods
        System.out.println("Teacher's subject: " + mrJava.getSubject());
        System.out.println("College Student's major: " + ima.getMajor());
        
        // Test setter methods
        ima.setMajor("Computer Science");
        ima.setYear(2);
        System.out.println("Updated College Student: " + ima);
        
        mrJava.setSalary(55000);
        System.out.println("Updated Teacher: " + mrJava);
    }
}