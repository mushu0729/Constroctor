public class StudentConstOverload {
    String name;
    int age;
    long phno;
    String email;

    public StudentConstOverload(String name, int age, long phno, String email){
        this.name = name;
        this.age = age;
        this.phno = phno;
        this.email = email;
    }
    public StudentConstOverload(String name, int age, String email){
        this.name = name;
        this.age = age;
        this.email = email;
    }
    public StudentConstOverload(String name, int age, long phno){
        this.name = name;
        this.age = age;
        this.phno = phno;
    }
    public void display(){
        System.out.println("Name: "+name +"\n" +"Age: "+age +"\n" +"Phno: "+phno +"\n"+"Email: "+email);
    }
    public static void main(String[] args) {
        StudentConstOverload s1 = new StudentConstOverload("Mushu", 21, 9844504376l, "mushu@gmail.com");
        StudentConstOverload s2 = new StudentConstOverload("Mushahid", 21, 8073976611l);
        StudentConstOverload s3 = new StudentConstOverload("Mushahedulla",21,"mushahedulla786@gmail.com");
        System.out.println();
        s1.display();
        System.out.println();
        s2.display();
        System.out.println();
        s3.display();
    }
    
    
}
