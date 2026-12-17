import java.util.Scanner;
public class Depreciation {
    public static void main(String[] args) {
        int years;
        double pur_price;
        double Salvage;
        final double DEP=5000.0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the years of Service:");
        years=sc.nextInt();
        System.out.println("Enter the purchase price of the item : ");
        pur_price=sc.nextDouble();
        Salvage=pur_price-(DEP*years);
        System.out.println("The Salvage value of the item is: "+Salvage);
        

    }
    
}
