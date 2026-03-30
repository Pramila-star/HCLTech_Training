public class pacakages_static_singletonClass {
    public static void main(String args[]){
       Human pramila = new Human( 22, "Pramila Rai", 10000, false);
       Human uma = new Human( 32, "Uma Rai", 330000, true);
       
       System.out.println(pramila.name);
       System.out.println(pramila.population);
    //   System.out.println(uma.population);

       System.out.println(Human.population);// static variables are not dependent on objects even if you don't make the object it can be directly accessed by class name.
    }
}
  class Human {
    int age;
    String name;
    int salary;
    boolean married;
    static long population; // which is common to all human or for all is declaried as ststic and itcannot used by this variable it uses the class name to make a constructor.
 // static function or method does not depend on instances or object

    public Human(int age , String name, int salary, boolean married){
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.married = married;
        Human.population += 1;

    }
 }
  // IF WE ARE CREATING CLASS INSIDE A CLASS THAN THE OUTER MOST CLASS CANNOT BE STATIC.
  // the inner classes must be static because by making it static it is not deopendent on the object of the outer class.

  class InnerClasses {

    static class Test {
        String name;
        public Test(String name){
            this.name = name;
        }
    }

    public static void main(String args[]) {
        Test a = new Test("Pramila");
        Test b = new Test("Rahul");

        System.out.println(a.name);
        System.out.println(b.name);
    }
  }