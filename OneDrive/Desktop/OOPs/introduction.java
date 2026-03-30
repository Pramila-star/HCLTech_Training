public class introduction {
    public static void main(String args[]){
        Student[] students = new Student[5];

        Student pramila = new Student(45, "Riya", 88.05f);
        System.out.println(pramila);

    //    pramila.rno = 44;
    //       pramila.name ="Pramila Rai";
    //    pramila.marks = 85.05f;
        
    //     pramila.changeName("Shoe lover");
        pramila.greeting();
       

        System.out.println(pramila.rno);
        System.out.println(pramila.name);
        System.out.println(pramila.marks);

        Student random = new Student(pramila);
        System.out.println(random.name);
    }
}
 class Student {
     int rno ;
      String name;
      float marks= 90.0f;

      void greeting() {
        System.out.println("Hello! my name is " + name);
      }

      void changeName (String newName){
        name = newName;
      }

      Student (Student other){
        this.name = other.name;
        this.rno = other.rno;
        this.marks = other.marks;
      }

      Student(int rno, String name, float marks) {
        this.rno = rno;
        this.name = name;
        this.marks = marks;
      }
 }