public class Main {

   public static void main(String []args) {

      // CREATE 2 Pet objects with different initial values
      Pet petey = new Pet("ferret","petey",6,3.08,true);
      Pet jimmy = new Pet("racoon","jimmy",3,8.29,false);

      // TEST all Pet methods (getters, toString, setters)
      System.out.println(petey);
      System.out.println(jimmy);
      
      System.out.println (petey.getType() );

      String type = jimmy.getType();
      System.out.println( type );

      int age = petey.getAge();
      System.out.println( age );

      double weight = petey.getWeight();
      System.out.println( weight );


      petey.setName("Oompa");
      petey.setAge(9);
      
      System.out.println(petey);
   }
}
