class A{
    public void showA()
    {
        System.out.println("The Value of A is X");
    }
    class B{  //child class
        public void showB()
        {
            System.out.println("The Value of B is Y");
        }
    }
}
class Main{
    public static void main() {
        A obj1=new A();
        obj1.showA();

        A.B obj =obj1.new B();
        obj.showB();



    }
}