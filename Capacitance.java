import java.util.Scanner;
public class Capacitance {
    public static void main(String[] args) {
        final int L=1;
        final double R=0.1;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of Capacitance:");
        double cap=sc.nextDouble();
        double freq=Math.sqrt((1.0/(L*cap))-(R*R/(4.0*cap*cap)));
        System.out.println("The value of Dampled Natural Frequency is:"+freq+"Hz");
    }
    
}
