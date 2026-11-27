package people;

/**
 * Object Class Person
 * Programmer-created object class dengan enkapsulasi, constructor, getter, dan setter (Latihan 4-2 Nomor 7).
 */
public class Person {
    // Instance variables
    private String name;
    private int age;

    // Constructor untuk inisialisasi object Person
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter untuk mengambil nilai name
    public String getName() {
        return name;
    }

    // Getter untuk mengambil nilai age
    public int getAge() {
        return age;
    }

    // Setter untuk mengubah nilai age
    public void setAge(int age) {
        this.age = age;
    }
}
