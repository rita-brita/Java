import java.util.Scanner;
public class Distance {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        final double U=10.0;
        final double ACC=2.0;
        double t;
        System.out.println("Enter the time in seconds:");
        t=sc.nextDouble();
        double dist=U*t+(1.0/2)*ACC*t*t;
        System.out.println("The resultant distance will be: "+dist+"m");


        
    }
    
}
