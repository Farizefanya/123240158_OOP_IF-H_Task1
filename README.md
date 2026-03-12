# Berkendar-a Driving School System

Solusi Java untuk OOP Task #1.

## Struktur package

```
berkendara/
├── main/
│   └── Main.java
├── model/
│   ├── Instructor.java
│   └── Student.java
├── vehicles/
│   ├── Vehicle.java
│   ├── Motorcycle.java
│   ├── Car.java
│   └── Bus.java
└── exam/
    ├── Exam.java
    ├── MotorcycleExam.java
    ├── CarExam.java
    └── BusExam.java
```

## Konsep OOP yang digunakan

- **Encapsulation**: atribut pada `Student`, `Instructor`, dan `Vehicle` dibuat `private`.
- **Inheritance**: `Motorcycle`, `Car`, dan `Bus` mewarisi `Vehicle`.
- **Abstraction**: `Vehicle` dibuat sebagai `abstract class`.
- **Interface**: `Exam` dibuat sebagai interface.
- **Polymorphism**: `Exam[] exams` menyimpan objek `MotorcycleExam`, `CarExam`, dan `BusExam`.

## Cara compile dan run

Dari folder project jalankan:

```bash
javac berkendara/main/Main.java
java berkendara.main.Main
```
