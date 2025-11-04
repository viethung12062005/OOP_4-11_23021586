public class Teacher implements Supervisor {
    private String id;
    private String fullname;
    private String email;
    private String title;

    public Teacher(String id, String fullname, String email, String title) {
        this.id = id;
        this.fullname = fullname;
        this.email = email;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }


    public void setId(String id) { this.id = id; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public void setEmail(String email) { this.email = email; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public String getFullname() {
        return fullname;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("Teacher[id=%s, title=%s, name=%s, email=%s]", id, title, fullname, email);
    }
}
