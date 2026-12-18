
public class EOQ {
    public static void main(String[] args) {
        final int DEMAND_RATE=100;
        final int SEUP_COST=50;
        final int HOLDING_COST=2;
        double Eoq=Math.sqrt((2.0*DEMAND_RATE*SEUP_COST)/HOLDING_COST);
        System.out.println("The Economic Order of Quantity is:"+Eoq+" Units");
        double Tbo=Math.sqrt((2.0*SEUP_COST)/(DEMAND_RATE*HOLDING_COST));
        System.out.println("The Optimal Time betwwen the Orders is: "+Tbo);

    }
    
}
