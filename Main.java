/* class Student{
    String name;
    Student(String n){
        name=n;
    
    }
    public static void main(String[] args){
        Student s1=new Student("Dhanashree");
        System.out.println(s1.name);
    }
} */

/* class Student {
    String name;

    Student(String name){
        this.name=name;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Dhanashree");
        System.out.println(s1.name);
    }
} */

class Animal {
    String color = "White";
}

class Dog extends Animal {
    String color = "Black";

    void display() {
        System.out.println(color);
        System.out.println(super.color);
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}