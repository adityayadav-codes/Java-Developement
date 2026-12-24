public class Student {

    //Properties----------
    int id;
    String name;
    int age;

    // calling Methods----------
    void study() {

        System.out.println(name +" is studying");
    }
    
    void displayDetails() {

        System.out.println("ID "+ id);
        System.out.println("Name  "+name);
        System.out.println("age"+age);
    }

    public static void main(String[] args) {
        
        // Obnject 1----------
        Student stu1 = new Student();
        stu1.id = 101;
        stu1.name = "Aditya Yadav";
        stu1.age = 21;


        stu1.displayDetails();
        stu1.study();

        System.out.println("------------------------------");
        // Onject 2 -----------
        Student stu2 = new Student();
        stu2.id = 102;
        stu2.name = "Akash Yadav";
        stu2.age = 21;
        stu2.displayDetails();
        stu2.study();
    }
}


