import java.util.Scanner;
public class Real_Number {
    public static void main(String[] args) {
        double r;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a real Number:");
        r=sc.nextDouble();
        double s=Math.ceil(r);
        System.out.println("The smallest Integer not less than the number"+s);
        System.out.println("The original number is:"+r);
        double l=Math.floor(r);
        System.out.println("The largest Integer not greater than the number:"+l);
    }
    
}
