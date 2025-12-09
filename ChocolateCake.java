public class ChocolateCake extends Cake {
    public ChocolateCake() {
        description = "Chocolate Cake";
        basePrice = 18.0;
    }
    
    @Override
    public double getPrice() {
        return basePrice;
    }
}