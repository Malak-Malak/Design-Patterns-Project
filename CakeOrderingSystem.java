import java.util.HashMap;
import java.util.Map;

public class CakeOrderingSystem extends OrderSubject {
    private static CakeOrderingSystem instance;
    private int orderCounter = 0;
    private Map<String, Integer> salesReport = new HashMap<>();
    private ConcreteCakeCreator cakeFactory;
    
    private CakeOrderingSystem() {
        cakeFactory = new ConcreteCakeCreator();
        salesReport.put("Apple Cake", 0);
        salesReport.put("Cheese Cake", 0);
        salesReport.put("Chocolate Cake", 0);
    }
    
    public static synchronized CakeOrderingSystem getInstance() {
        if (instance == null) {
            instance = new CakeOrderingSystem();
        }
        return instance;
    }
    
    public String placeOrder(String cakeType, String... decorations) {
        orderCounter++;
        String orderId = "ORD-" + orderCounter;
        
        Cake cake = cakeFactory.createCake(cakeType);
        
        for (String decoration : decorations) {
            cake = applyDecoration(cake, decoration);
        }
        
        String cakeTypeForReport = extractCakeType(cake.getDescription());
        salesReport.put(cakeTypeForReport, salesReport.getOrDefault(cakeTypeForReport, 0) + 1);
        
        notifyObservers(orderId, cakeTypeForReport, cake.getDescription());
        
        return orderId;
    }
    
    private Cake applyDecoration(Cake cake, String decoration) {
        switch (decoration.toLowerCase()) {
            case "chocolate chips":
                return new ChocolateChips(cake);
            case "cream":
                return new Cream(cake);
            case "skittles":
                return new Skittles(cake);
            default:
                return cake;
        }
    }
    
    private String extractCakeType(String description) {
        if (description.contains("Apple Cake")) return "Apple Cake";
        if (description.contains("Cheese Cake")) return "Cheese Cake";
        if (description.contains("Chocolate Cake")) return "Chocolate Cake";
        return "Unknown";
    }
    
    public Map<String, Integer> getSalesReport() {
        return new HashMap<>(salesReport);
    }
    
    public int getTotalOrders() {
        return orderCounter ;
    }
}