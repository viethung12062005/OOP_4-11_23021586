public class Advisor implements Supervisor {
    private String fullname;
    private String email;

    public Advisor(String fullname, String email) {
        this.fullname = fullname;
        this.email = email;
    }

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
        return null; // Advisor has no ID
    }

    // setters
    public void setFullname(String fullname) { this.fullname = fullname; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return String.format("Advisor[name=%s, email=%s]", fullname, email);
    }
}
