public class MainTest {
    public static void main(String[] args) {
        CakeOrderingSystem system = CakeOrderingSystem.getInstance();
        
        CustomerDashboard customerDashboard = new CustomerDashboard();
        ManagerDashboard managerDashboard = new ManagerDashboard(system);
        
        system.addObserver(customerDashboard);
        system.addObserver(managerDashboard);
        
        System.out.println("Cake Shop System Start ");
        
        system.placeOrder("cheese");
        system.placeOrder("chocolate", "chocolate chips", "cream");
        system.placeOrder("apple", "chocolate chips", "cream", "skittles");
        system.placeOrder("cheese", "skittles");
        system.placeOrder("chocolate", "skittles");
        
        System.out.println("Final Report ");
        System.out.println("Total Orders: " + system.getTotalOrders());
    }
}