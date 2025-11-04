public class KLTN<T extends Student, V extends Supervisor> implements Comparable<KLTN<T, V>> {
    private T student;
    private V supervisor;
    private String title;

    public KLTN(T student, V supervisor, String title) {
        this.student = student;
        this.supervisor = supervisor;
        this.title = title;
    }

    public T getStudent() {
        return student;
    }

    public V getSupervisor() {
        return supervisor;
    }

    public String getTitle() {
        return title;
    }

    public void setStudent(T student) { this.student = student; }

    public void setSupervisor(V supervisor) { this.supervisor = supervisor; }

    public void setTitle(String title) { this.title = title; }

    @Override
    public int compareTo(KLTN<T, V> other) {
        if (other == null) return 1;
        String t1 = (this.title == null) ? "" : this.title.trim();
        String t2 = (other.title == null) ? "" : other.title.trim();
        if (t1.isEmpty() && t2.isEmpty()) return 0;
        if (t1.isEmpty()) return -1;
        if (t2.isEmpty()) return 1;
        char c1 = Character.toLowerCase(t1.charAt(0));
        char c2 = Character.toLowerCase(t2.charAt(0));
        if (c1 != c2) return Character.compare(c1, c2);
        return t1.compareToIgnoreCase(t2);
    }

    @Override
    public String toString() {
        return String.format("\"%s\" - %s - Supervisor: %s", title, student, supervisor);
    }
}
