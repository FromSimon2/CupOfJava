public class Dog extends Animal {
   private String name;

   public Dog(String name) {
      this.name = name;
   }

   public void speak() {
      System.out.println(this.name + " (Dog): woof!");
   }

   public void speak(int times) {
      for(int i = 0; i < times; ++i) {
         System.out.print("woof ");
      }

      System.out.println();
   }

   public static void info() {
      System.out.println("Dog: static info() (hides Animal.info)");
   }

   public void eat(String food) {
      System.out.println(this.name + " eats " + food + ".");
   }
}