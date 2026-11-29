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
        this.name = (name != null && !(name.trim().isEmpty())) ? name.trim() : "Unknown";
    }//public setter
    public void setAge(int age) {
        this.age = (age > 0 && age < 120) ? age : 18; //this.age = age if age is between 0-120 or this.age set to 18 anyway
    }//public setter
    public void setGen(String gen) {
        this.gen = (gen != null && (gen.equalsIgnoreCase("Male") || gen.equalsIgnoreCase("Female"))) ? gen.toUpperCase() : "Unknown";
        //gen = MALE or FEMALE or Unknown ( if not entered correctly )
    }//public setter
    public void setCon_num(String con_num) {
        this.con_num = con_num;
    }//public setter

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGen() { return gen; }
    public String getCon_num() { return con_num; }
    //public getters
}