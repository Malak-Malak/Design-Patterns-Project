import java.util.Map;

public class ManagerDashboard implements Observer {
    private CakeOrderingSystem orderingSystem;
    
    public ManagerDashboard(CakeOrderingSystem orderingSystem) {
        this.orderingSystem = orderingSystem;
    }
    
    @Override
    public void update(String orderId, String cakeType, String decorations) {
        Map<String, Integer> salesReport = orderingSystem.getSalesReport();
        
        System.out.println("Manager Dashboard");
        System.out.println("New Order: " + orderId);
        System.out.println("Cake Type: " + cakeType);
        System.out.println("Total Orders: " + orderingSystem.getTotalOrders());
        System.out.println("\nSales Report:");
        
        for (Map.Entry<String, Integer> entry : salesReport.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        
        System.out.println("=========================\n");
    }
}