class Student extends Person {

    public Student(String name) {
        super(name);
    }

    @Override
    void show() {
        System.out.println("Student: " + getName());
    }
}
