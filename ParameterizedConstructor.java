// public class ParameterizedConstructor {
//     public ParameterizedConstructor(int a){
//         System.out.println("Parameterized Constructor");
//     }
//     public static void main(String[] args) {
//         // new ParameterizedConstructor(); --> CTE
//         new ParameterizedConstructor(2);
//     }
// }

public class ParameterizedConstructor{
    String title;
    String author;
    double price;
    public ParameterizedConstructor(String title,String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public void display(){
        System.out.println("author: "+title +"\n" +"title: "+author +"\n"+ "price: "+price );
    }
    public static void main(String[] args) {
        ParameterizedConstructor b1 = new ParameterizedConstructor("java", "JG", 200);
        ParameterizedConstructor b2 = new ParameterizedConstructor("sql", "codd", 250);
        b1.display();
        b2.display();
    }
}