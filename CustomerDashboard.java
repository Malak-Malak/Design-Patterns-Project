public class CustomerDashboard implements Observer {
    @Override
    public void update(String orderId, String cakeType, String decorations) {
        System.out.println("Custumer Dshboard");
        System.out.println("Order ID: " + orderId);
        System.out.println("Your Cake: " + decorations);
        System.out.println("Status: Ready for pickup");
        System.out.println("==========================\n");
    }
}