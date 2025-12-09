public class AppleCake extends Cake {
    public AppleCake() {
        description = "Apple Cake";
        basePrice = 20.0;
    }
    
    @Override
    public double getPrice() {
        return basePrice;
    }
}