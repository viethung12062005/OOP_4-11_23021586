public class Student extends Person {
    private String id;

    public Student(String id, String fullname, String email) {
        super(fullname, email);
        this.id = id;
    }

    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return String.format("Student[id=%s, name=%s, email=%s]", id, fullname, email);
    }
}
