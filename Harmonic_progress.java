import java.util.Scanner;

class Harmonic_progress{
    public static void main(String[] args) {//the code can also be written by dividing main and harmonic_progress class seperately.
        Scanner sc=new Scanner(System.in);

        int n;
        double sum=0;
        System.out.println("Enter the value : ");
        n=sc.nextInt();
        for(int i=1;i<=n;i++){
            sum+=1.0/i;

        }
        System.out.println("Sum is:"+sum);
    }


}