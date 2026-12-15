import java.util.Scanner;

public class Rupee_paisa {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double r,p;
        System.out.println("enter teh value of money in Rupees:");
        r=sc.nextDouble();
        p=r*100;
        System.out.println("The money value in paise is :"+p);
    }
    
}
