import java.io.PrintStream;

public class InterfaceOverloadOverrideDemo {
    public InterfaceOverloadOverrideDemo() {
   }

   public static void main(String[] args) {
      System.out.println("== Overriding vs Overloading Demo ==\n");
      Animal generic = new Animal();
      Dog rex = new Dog("Rex");
      System.out.println("1) Method overriding (runtime polymorphism):");
      generic.speak();
      rex.speak();
      System.out.println("\n2) Method overloading (compile-time resolution):");
      rex.speak(3);
      System.out.println("\n3) Static method hiding (not overriding):");
      Animal.info();
      Dog.info();
      System.out.println("\n4) Overloading examples with Calculator:");
      Calculator calc = new Calculator();
      System.out.println("add(int,int): " + calc.add(2, 3));
      System.out.println("add(double,double): " + calc.add(2.5, 3.1));
      System.out.println("add(int,int,int): " + calc.add(1, 2, 3));
      PrintStream var10000 = System.out;
      int var10001 = calc.add(new int[]{1, 2, 3, 4, 5});
      var10000.println("add(varargs): " + var10001);
      System.out.println("\n5) Overloading vs overriding in inheritance:");
      Animal ref = new Dog("Buddy");
      ref.speak();
      System.out.println("\n6) Extra: overloaded eat method:");
      rex.eat();
      rex.eat("bone");
      System.out.println("\nDemo complete.");
   }
}
