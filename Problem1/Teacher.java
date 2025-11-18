package Problem1;
class Teacher extends Person {
    private String subject; // teacher's subject (e.g., "Computer Science")
    private double salary;  // teacher's annual salary

    /**
     * Constructor for Teacher class
     * @param name the teacher's name
     * @param age the teacher's age
     * @param gender the teacher's gender
     * @param subject the subject taught
     * @param salary the annual salary
     */
    public Teacher(String name, int age, String gender, String subject, double salary) {
        // use the super class' constructor
        super(name, age, gender);
        
        // initialize Teacher-specific variables
        this.subject = subject;
        this.salary = salary;
    }

    // Getter methods for Teacher class
    public String getSubject() {
        return subject;
    }

    public double getSalary() {
        return salary;
    }

    // Setter methods for Teacher class
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Returns string representation of Teacher object
     * @return string with teacher's details
     */
    public String toString() {
        return super.toString() + ", subject: " + subject + ", salary: $" + String.format("%,.2f", salary);
    }
}