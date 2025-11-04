public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("S1", "Nguyen Van A", "a@example.com");
        Student s2 = new Student("S2", "Nguyen Van B", "b@example.com");
        Student s3 = new Student("S3", "Nguyen Van C", "c@gmail.com");
        Student s4 = new Student("S4", "Nguyen Van D", "d@gmail.com");

        Teacher t1 = new Teacher("T100", "Dr. Hung", "viethung3905@gmail.com", "Dr.");
        Teacher t2 = new Teacher("T101", "Prof. Hung", "viethung3905@gmail.com", "Prof.");
        Advisor a1 = new Advisor("Mr. Hưng", "viethung3905@gmail.com");

        KLTN<Student, Teacher> k1 = new KLTN<>(s1, t1, "Nghiên cứu hệ thống phân tán");
        KLTN<Student, Teacher> k2 = new KLTN<>(s2, t2, "API cho ứng dụng di động");
        KLTN<Student, Advisor> k3 = new KLTN<>(s3, a1, "Blockchain cho truy xuất nguồn gốc");
        KLTN<Student, Teacher> k4 = new KLTN<>(s4, t1, "An ninh mạng và mật mã");

        ListSortable<KLTN<?, ?>> list = new ListSortable<>();
        list.add(k1);
        list.add(k2);
        list.add(k3);
        list.add(k4);

        list.print();
    }
}

