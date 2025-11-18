package Problem1;
class Student extends Person {
    protected String myIdNum; // Student Id Number
    protected double myGPA;   // grade point average

    /**
     * Constructor for Student class
     * @param name the student's name
     * @param age the student's age
     * @param gender the student's gender
     * @param idNum the student's ID number
     * @param gpa the student's GPA
     */
    public Student(String name, int age, String gender, String idNum, double gpa) {
        // use the super class' constructor
        super(name, age, gender);

        // initialize what's new to Student
        myIdNum = idNum;
        myGPA = gpa;
    }

    // Getter methods for Student class
    public String getIdNum() {
        return myIdNum;
    }

    public double getGPA() {
        return myGPA;
    }

    // Setter methods for Student class
    public void setIdNum(String idNum) {
        myIdNum = idNum;
    }

    public void setGPA(double gpa) {
        myGPA = gpa;
    }

    /**
     * Returns string representation of Student object
     * @return string with student's details
     */
    public String toString() {
        return super.toString() + ", id: " + myIdNum + ", gpa: " + myGPA;
    }
}