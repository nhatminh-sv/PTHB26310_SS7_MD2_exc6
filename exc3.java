package ss7;


class Animal {

    String name;
    int age;

    public void makeSound() {
        System.out.println("Animal sound");
    }
}

// ================= DOG =================
class Dog extends Animal {

    String color;

    public void bark() {
        System.out.println("Dog is barking");
    }
}

// ================= CAT =================
class Cat extends Animal {

    String breed;

    public void meow() {
        System.out.println("Cat is meowing");
    }
}

// ================= MAIN =================
 class Main {

    public static void main(String[] args) {

        // tạo đối tượng Dog
        Dog dog = new Dog();

        dog.name = "Husky";
        dog.age = 3;
        dog.color = "White";

        System.out.println("===== DOG =====");
        System.out.println("Name: " + dog.name);
        System.out.println("Age: " + dog.age);
        System.out.println("Color: " + dog.color);

        dog.makeSound();
        dog.bark();

        // tạo đối tượng Cat
        Cat cat = new Cat();

        cat.name = "Mimi";
        cat.age = 2;
        cat.breed = "British";

        System.out.println("\n===== CAT =====");
        System.out.println("Name: " + cat.name);
        System.out.println("Age: " + cat.age);
        System.out.println("Breed: " + cat.breed);

        cat.makeSound();
        cat.meow();
    }
}

class Book {

    // thuộc tính
    public String title;
    public String author;
    public double price;

    // phương thức
    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
// ===== CLASS CUSTOMER =====
class Customer {

    public int id;
    public String name;
    public String email;

    public void showInfo() {

    }
}

// ===== CLASS ORDER =====
class Order {

    public int orderId;
    public Customer customer;
    public double total;

    public void printOrder() {

    }
}
// ===== CLASS COURSE =====
class Course {

    public String code;
    public String title;

    public void showCourse() {

    }
}

// ===== CLASS STUDENT =====
class Student {

    public int id;
    public String name;
    public Course course;

    public void displayInfo() {

    }
}

















































