abstract class Person {
    private String name;
    private int age;
    private String gen;
    private String con_num;

    public Person(String name, int age, String gen, String con_num) {
        setName(name);
        setAge(age);
        setGen(gen);
        setCon_num(con_num);
    }

    // abstract method force subclasses to define profile display (Polymorphism)
    public abstract void displayProfile();

    // Setters & Getters (Encapsulation) so this can be accessable
    public void setName(String name) {
        this.name = (name != null && !name.trim().isEmpty()) ? name.trim() : "Unknown";
    }//public setter
    public void setAge(int age) {
        this.age = (age > 0 && age < 120) ? age : 18; //this.age = age if age is between 0-120 or this.age set to 18 anyway
    }//public setter
    public void setGen(String gen) {
        if (gen != null && (gen.equalsIgnoreCase("Male") || gen.equalsIgnoreCase("Female"))) {
            this.gen = gen.toUpperCase(); // MALE / FEMALE
        } else {
            this.gen = "UNSPECIFIED"; //if not entered correctly
        }
    }//public setter
    public void setCon_num(String con_num) {
        this.con_num = (con_num != null && con_num.matches("\\d{10}")) ? con_num : "0000000000";
        //check phone number is in 10 digit by "\\d{10}" or we can use "07[01245678]\\d{7}" or "\\+947[01245678]\\d{7}" also
    }//public setter

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGen() { return gen; }
    public String getCon_num() { return con_num; }
    //public getters
}