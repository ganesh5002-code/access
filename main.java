class Student {
    int id;
    String name;
    float stipend;
    int age;

    Student(){}
    
    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, float stipend) {
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }

    Student(int id, String name, float stipend, int age) {
        this.id = id;
        this.name = name;
        this.stipend = stipend;
        this.age = age;
    }

    void displaydetalis(){
        System.out.println(this.id + " | " + this.name + " | " + this.stipend + " | " + this.age);
    }
}

class main {
    public static void main(String[] args) {
        Student obj1 = new Student();
        Student obj2 = new Student(45, "Aneek");
        Student obj3 = new Student(67, "Luck", 25000.70);
        Student obj4 = new Student(25, "Unp", 23241.95, 29);

        obj1.displaydetalis();
        obj2.displaydetalis();
        obj3.displaydetalis();
        obj4.displaydetalis();
    }
}