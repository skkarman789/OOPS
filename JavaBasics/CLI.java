public class CLI {
    public static void main(String []args) {
        System.out.println("this is arg[0]: "+ args[0]);
        System.out.println("this is arg[1]: "+ args[1]);
       // System.out.println("this is arg[1]: "+ args[2]);  //Exception in thread "main"
        // java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2

    }
}
/*
  Program Compile           :  javac CLI.java
  Program Run               :  java CLI "LLM" "SYSTEM DESIGN"


  Program OUTPUT :
                  this is arg[0]: LLM
                  this is arg[1]: SYSTEM DESIGN

 Now the question arises what if we try to print args[2]
      output : since args[2] is not passed in cli
               it will throw segmentation error : viz. Index Out Of Bound Exception

 */