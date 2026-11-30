class A{
    void show(){
        System.out.println("Hello Gaurav Singh");
    }
}

class B extends A{
    void show(){
        System.out.println("Hello versha");
    }
}

class overriding {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}