public class ASS_3_RuntimePolymorphism {
     static class Payment { void pay(){System.out.println("Generic payment");} }
     static class UPI extends Payment { @Override void pay(){System.out.println("Payment through UPI");} }
     static class CreditCard extends Payment { @Override void pay(){System.out.println("Payment through Credit Card");} }
     static class CashPayment extends Payment { @Override void pay(){System.out.println("Payment through Cash");} }
     public static void main(String[] args){Payment p=new UPI();p.pay();p=new CreditCard();p.pay();p=new
     CashPayment();p.pay();}
 }
