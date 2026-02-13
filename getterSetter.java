// public class getterSetter{
//     private String name;
//     private int salary;
//     public String getname(){
//         return name;
//     }
//     public void setname(String name){
//         this.name=name;
//     }
//     public int getsalary(){
//         return salary;
//     }
//     public void setsalary(int salary){
//         this.salary=salary;
//     }
//     public static void main(String[]args){
//         getterSetter obj=new getterSetter();
//         obj.setname("John");
//         obj.setsalary(50000);
//         System.out.println("Name: "+obj.getname());
//         System.out.println("Salary: "+obj.getsalary());

//     }
// }



// public class getterSetter{
//     private String name;
//     private String author;
//     private int price;
//     public getterSetter(String name, String author, int price){
//         this.name=name;
//         this.author=author;
//         this.price=price;
//     }
//     public static void main(String[] args) {
//         getterSetter book = new getterSetter("fairy Tale", "Brothers Grimm", 100);
//         System.out.println("Book Name: " + book.name);
//         System.out.println("Author: " + book.author);
//         System.out.println("Price: " + book.price);
    
//     }
// }


import java.util.Scanner;
public class getterSetter {
    private String stuname;
    private int marks;

    public void setmarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid");
        }
    }

    public int getmarks() {
        return marks;
    }

    public void setname(String stuname) {
        this.stuname = stuname;
    }

    public String getname() {
        return stuname;
    }    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        getterSetter student = new getterSetter();
        String name = sc.nextLine();
        int marks = sc.nextInt();
        student.setname(name);
         student.setmarks(marks);
         System.out.println("Marks: " + student.getname());
        System.out.println("Marks: " + student.getmarks());
    }
}








