public class This {
    int a = 19;
    public void print(){
        int a = 78;
        System.out.println(a); //78
        System.out.println(this); //This@2f92e0f4
        System.out.println(this.a); //19
    }
    public static void main(String[] args) {
        This d = new This();
        d.print();
        System.out.println("***********************");
        This d1 = new This();
        System.out.println(d1); //This@28a418fc
        d1.print(); //78 //This@28a418fc //19
    }
}
