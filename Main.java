import java.util.Scanner;

class Celsius {
    static void Temperature(double f){
        double c;
        c=((f-32)/1.80);
        System.out.println("The temperature in celsius is :"+c+"Celsius");

    }
    
}
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double f;

        System.out.println("Enter the value:");
        f = sc.nextDouble();
        Celsius.Temperature(f);

    }
}
