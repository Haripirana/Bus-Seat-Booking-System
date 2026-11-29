class Customer extends Person {
    private String cus_id;

    public Customer(String cus_id, String name, int age, String gen, String con_num) {
        super(name, age, gen, con_num);
        this.cus_id = cus_id;
    }

    @Override
    public void displayProfile() {
        System.out.println("Customer ID: " + cus_id + " | Name: " + getName() + " | Age: " + getAge());
    }

    public String getCus_id() { return cus_id; }
    //public getter
}
