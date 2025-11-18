package Problem1;
class Person {
    protected String myName;   // name of the person
    protected int myAge;       // person's age
    protected String myGender; // "M" for male, "F" for female

    /**
     * Constructor for Person class
     * @param name the person's name
     * @param age the person's age
     * @param gender the person's gender ("M" or "F")
     */
    public Person(String name, int age, String gender) {
        myName = name;
        myAge = age;
        myGender = gender;
    }

    // Getter methods
    public String getName() {
        return myName;
    }

    public int getAge() {
        return myAge;
    }

    public String getGender() {
        return myGender;
    }

    // Setter methods
    public void setName(String name) {
        myName = name;
    }

    public void setAge(int age) {
        myAge = age;
    }

    public void setGender(String gender) {
        myGender = gender;
    }

    /**
     * Returns string representation of Person object
     * @return string with person's details
     */
    public String toString() {
        return myName + ", age: " + myAge + ", gender: " + myGender;
    }
}