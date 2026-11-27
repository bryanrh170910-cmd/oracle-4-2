package student;

/**
 * Driver Class StudentDriver
 * Membuat instance object Student dan mencetak datanya ke layar (Latihan 4-2 Nomor 5).
 */
public class StudentDriver {
    public static void main(String[] args) {
        // Instansiasi object Student
        Student stu = new Student();

        // Menampilkan informasi student sesuai format yang diminta
        System.out.println("Student Name: " + stu.fName + " " + stu.lName);
        System.out.println("Student ID: " + stu.stuId);
        System.out.println("Student Status: " + stu.stuStatus);
    }
}
