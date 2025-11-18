package Problem1;
class CollegeStudent extends Student {
    private int year;    // college year (1=FROSH, 2=SOPH, etc.)
    private String major; // college major

    /**
     * Constructor for CollegeStudent class
     * @param name the student's name
     * @param age the student's age
     * @param gender the student's gender
     * @param idNum the student's ID number
     * @param gpa the student's GPA
     * @param year the college year (1-4)
     * @param major the college major
     */
    public CollegeStudent(String name, int age, String gender, String idNum, double gpa, int year, String major) {
        // use the super class' constructor
        super(name, age, gender, idNum, gpa);
        
        // initialize CollegeStudent-specific variables
        this.year = year;
        this.major = major;
    }

    // Getter methods for CollegeStudent class
    public int getYear() {
        return year;
    }

    public String getMajor() {
        return major;
    }

    // Setter methods for CollegeStudent class
    public void setYear(int year) {
        this.year = year;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * Returns string representation of CollegeStudent object
     * @return string with college student's details
     */
    public String toString() {
        return super.toString() + ", year: " + year + ", major: " + major;
    }
}