public class CheeseCake extends Cake {
    public CheeseCake() {
        description = "Cheese Cake";
        basePrice = 30.0;
    }
    
    @Override
    public double getPrice() {
        return basePrice;
    }
}