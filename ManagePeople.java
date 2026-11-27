package people;

/**
 * Driver Class ManagePeople
 * Menguji class Person dengan membandingkan usia dua instance object (Latihan 4-2 Nomor 8).
 */
public class ManagePeople {
    public static void main(String[] args) {
        // Membuat dua object Person
        Person p1 = new Person("Arial", 37);
        Person p2 = new Person("Joseph", 15);

        // Membandingkan umur p1 dan p2
        if (p1.getAge() == p2.getAge()) {
            System.out.println(p1.getName() + " is the same age as " + p2.getName());
        } else {
            System.out.println(p1.getName() + " is NOT the same age as " + p2.getName());
        }
    }
}
