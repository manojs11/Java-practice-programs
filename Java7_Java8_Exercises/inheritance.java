//Single Inheritance

// class Parent {
//     public void demo() {
//         System.out.println("This is Parent Class");
//     }
// }

// class Child extends Parent {
//     public void data() {
//         System.out.println("This is Child Class");
//     }
// }

// public class SingleInheritance {
//     public static void main(String[] args) {
//         Child obj = new Child();

//         obj.demo();
//         obj.data();
//     }
// }


//Multilevel Inheritance

// class GrandFather {
//     void grand() {
//         System.out.println("This is GrandFather Class");
//     }
// }

// class Father extends GrandFather {
//     void father() {
//         System.out.println("This is Father Class");
//     }
// }

// class Son extends Father {
//     void son() {
//         System.out.println("This is Son Class");
//     }
// }

// public class MultilevelInheritance {
//     public static void main(String[] args) {
//         Son obj = new Son();

//         obj.grand();
//         obj.father();
//         obj.son();
//     }
// }

//Hierarchical Inheritance
// class Animal {
//     void eat() {
//         System.out.println("Eating");
//     }
// }

// class Dog extends Animal {
//     void bark() {
//         System.out.println("Barking");
//     }
// }

// class Cat extends Animal {
//     void meow() {
//         System.out.println("Meowing");
//     }
// }

// public class HierarchicalInheritance {
//     public static void main(String[] args) {

//         Cat cat = new Cat();
//         cat.eat();
//         cat.meow();

//         Dog dog = new Dog();
//         dog.eat();
//         dog.bark();
//     }
// }

//IS-A Relationship in Java

// class Animal {
//     void eat() {
//         System.out.println("Eating");
//     }
// }

// class Dog extends Animal {
//     void bark() {
//         System.out.println("Barking");
//     }
// }

// public class Main {
//     public static void main(String[] args) {
//         Dog d = new Dog();

//         d.eat();   // inherited method
//         d.bark();
//     }
// }

//HAS-A Relationship

// class Network{
//     void Operation(){
//         System.out.println("Network Connection Successfully Implemented");
//     }
// }


// class Mobile{

//     void loading(){
//         Network Network = new Network();

//         Network.Operation();

//         System.out.println("Mobile Network Connected");

//     }
// }

// class Laptop{
//     void loading(){
//   Network Network = new Network();

//         Network.Operation();

//         System.out.println("Laptop Network Connected");
//     }

// }

// class Desktop{
//     void loading(){
//  Network Network = new Network();

//         Network.Operation();

//         System.out.println("Desktop Network Connected");
//     }

// }

// public class inheritance{
//     public static void main(String[] args) {

//         Mobile Mobile = new Mobile();

//         Mobile.loading();

//         Laptop Laptop = new Laptop();
//         Laptop.loading();
        
//         Desktop Desktop = new Desktop();

//         Desktop.loading();
        
//     }
// }

