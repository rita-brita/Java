import java.util.Scanner;


public class Equations {
    public static void main(String[] args) {
        final double PIE=3.142;
        final double G=9.81;
        double r,h1,h2;
        Scanner sc =new Scanner(System.in);
        int m1,m2,m;
        int a,b;
        double x;
        double acc,v;
    
         System.out.println("Enter the radius and height ");
        r=sc.nextDouble();
        h1=sc.nextDouble();
        double area=(PIE*r*r)+(2*PIE*r*h1);
        System.out.println("Area "+area);

        System.out.println("Enter two masses m1 and m2 for Torque:");
        m1=sc.nextInt();
        m2=sc.nextInt();
        double Tor=((2.0*m1*m2)/(m1+m2))*G;
        System.out.println("Torque "+Tor);


        System.out.println("Enter the value of a b :");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("enter the value of Angle x:");
        x=sc.nextDouble();
        double Side=Math.sqrt(((a*a)+(b*b)-2*a*b*Math.cos(x)));
        System.out.println("Side "+Side);


        System.out.println("Enter the value of Acceleration and velocity");
        acc=sc.nextDouble();
        v=sc.nextDouble();
        System.out.println("Enter the mass m2 and height");
        m=sc.nextInt();
        h2=sc.nextDouble();
        double Energy=m*(acc*h2+(v*v/2));
        System.out.println("Energy "+Energy);
    }
    
}
