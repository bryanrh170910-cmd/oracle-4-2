# Latihan Oracle Academy: Java Fundamentals 4-2 (Object Class & Driver Class)

Repositori ini berisi hasil pengerjaan aktivitas latihan modul 4-2 mengenai Object Class dan Driver Class pada materi Oracle Academy Java Fundamentals. Di dalamnya terdapat jawaban untuk bagian kosakata, pertanyaan teori, serta source code Java yang sudah disesuaikan dengan instruksi soal.

## Struktur Folder

- `README.md` : Berisi rangkuman jawaban teori dan panduan menjalankan program.
- `src/student/Student.java` : Object class untuk menyimpan data mahasiswa (Soal No. 4).
- `src/student/StudentDriver.java` : Driver class untuk menjalankan dan menampilkan objek Student (Soal No. 5).
- `src/people/Person.java` : Object class Person dengan constructor, getter, dan setter (Soal No. 7).
- `src/people/ManagePeople.java` : Driver class untuk membandingkan usia dua objek Person (Soal No. 8).

---

## Bagian 1: Jawaban Kosakata

Berikut adalah istilah-istilah dalam Java yang sesuai dengan definisi pada lembar latihan:

1. **Package**: Sekelompok class-class Java yang saling berkaitan.
2. **Code Block**: Bagian-bagian kode yang diapit oleh sepasang kurung kurawal `{}`.
3. **Upper Camel Case**: Penulisan dengan huruf pertama kapital dan huruf pertama dari setiap kata di dalamnya juga kapital (Contoh: `SavingsAccount`).
4. **Constant**: Sebuah nilai bernama yang sifatnya tetap dan tidak dapat diubah.
5. **Lower Camel Case**: Penulisan dengan huruf pertama kecil dan huruf pertama dari kata-kata berikutnya kapital (Contoh: `studentFirstName`).
6. **Driver Class**: Sebuah class yang memiliki `main` method sebagai titik awal eksekusi program.
7. **Import Statement**: Pernyataan dalam kode Java untuk menyertakan class atau library dari package lain.
8. **Object Class**: Class yang berfungsi mendefinisikan kerangka atau instance object agar bisa dipakai di class lain.
9. **Comment**: Baris kode yang diawali tanda `//` untuk memberi catatan penjelasan logika program dan akan diabaikan oleh compiler.
10. **Keyword**: Kata kunci yang sudah memiliki fungsi khusus di dalam bahasa Java sehingga tidak boleh dipakai sebagai nama class, method, maupun variabel.
11. **Java API**: Kumpulan library class bawaan Java yang siap diimpor ke dalam program yang kita buat.
12. **Class**: Kerangka dasar dari sebuah object yang mencakup variabel, constructor, dan method.
13. **Constructor**: Method khusus yang berfungsi sebagai template untuk membuat dan menginisialisasi sebuah object baru.
14. **Arguments**: Nilai-nilai yang dikirimkan ke dalam parameter method atau constructor saat dipanggil.
15. **Data Types**: Jenis nilai seperti angka, karakter, boolean, maupun referensi ke sebuah object.
16. **Access Modifier**: Kata kunci untuk mengatur hak akses sebuah class beserta isi di dalamnya, seperti `public`, `private`, `protected`, dan `default`.
17. **Method**: Blok kode di dalam class yang digunakan untuk menjalankan perilaku tertentu, seperti mengakses atau mengubah data object.

---

## Bagian 2: Jawaban Pertanyaan Latihan (No. 1 - 6)

### 1. Urutan Komponen Pembentuk File `.java`
Secara berurutan dari atas ke bawah, struktur file `.java` terdiri dari:
1. Deklarasi package (opsional, jika file berada di dalam package tertentu).
2. Import statement (opsional, jika memanggil class dari Java API atau package lain).
3. Deklarasi class (`public class NamaClass`).
4. Instance variables / fields (variabel untuk menyimpan atribut object).
5. Constructors (method khusus untuk inisialisasi object).
6. Methods (fungsi-fungsi milik class, termasuk `main` method jika file tersebut adalah Driver Class).

### 2. Perbedaan Upper Camel Case dan Lower Camel Case
- **Upper Camel Case** diawali dengan huruf kapital pada kata pertama dan setiap kata berikutnya. Aturan ini digunakan saat memberikan nama pada **Class** dan **Interface**, misalnya `Student` dan `ManagePeople`.
- **Lower Camel Case** diawali dengan huruf kecil pada kata pertama, lalu huruf kapital pada kata-kata berikutnya. Aturan ini digunakan untuk menamai **variabel** dan **method**, misalnya `fName`, `stuId`, dan `getName()`.

### 3. Sintaks Mengimpor Seluruh Package Utilitas Java
Untuk mengimpor seluruh class di dalam package utilitas Java, sintaks yang digunakan adalah:
```java
import java.util.*;
```
Jika sudah menggunakan tanda bintang (`*`), kita tidak perlu lagi mengimpor class tambahan yang berada langsung di dalam package `java.util` secara terpisah. Pengecualian hanya berlaku jika kita membutuhkan class yang berada di dalam sub-package (misalnya `java.util.regex`).

### 4 & 5. Class Student dan StudentDriver
Implementasi kode untuk kedua soal ini sudah ditulis secara terpisah pada folder `src/student/`.

### 6. Contoh 10 Keyword pada Java
Sepuluh contoh kata kunci bawaan dalam bahasa Java antara lain: `public`, `private`, `protected`, `class`, `static`, `void`, `int`, `new`, `return`, dan `import`.

### 7 & 8. Class Person dan ManagePeople
Implementasi kode lengkap untuk melengkapi class `Person` beserta pengujiannya di `ManagePeople` tersedia pada folder `src/people/`.

---

## Cara Menjalankan Kode Program

Jika ingin menguji program melalui terminal atau command prompt dari folder utama repositori ini, gunakan perintah berikut:

**Untuk menjalankan program Student (Soal 4 & 5):**
```bash
javac src/student/*.java
java -cp src student.StudentDriver
```

**Untuk menjalankan program ManagePeople (Soal 7 & 8):**
```bash
javac src/people/*.java
java -cp src people.ManagePeople
```