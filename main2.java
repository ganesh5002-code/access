class Parent {
    public void SayHello() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    @Override
    public void SayHello() {
        System.out.println("Hello from Child");
    }  
}

class main2 {
    public static void main(String[] args) {
        Parent p = new Child();
        p.SayHello();
    }
}