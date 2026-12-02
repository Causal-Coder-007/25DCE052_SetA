public class Main extends Exception{
    public static void main(String[] args) {
        double total = 0;
        Membership m[] = {
            new BasicMembership("Asha",3),new BasicMembership("Ravi",1),new PremiumMembership("Meera",6),new PremiumMembership("Karan",12)
        }; 

        for(Membership s:m){
            System.out.println("Created: "+s.receipt());
            total +=  s.totalFee();

        }
        //BasicMembership m2 = new BasicMembership("Tina",0); //Exception line
        for(Membership s:m){
             if(!(s instanceof Freezable)){
                System.out.println(s.getName()+": Freezing not Available for BASIC");
            }
        }


        System.out.println("Memberships created: "+Membership.getCreated());
        System.out.println("Total Fees: "+total);
       
    }

}
