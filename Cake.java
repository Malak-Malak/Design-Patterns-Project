public abstract class Cake {
    protected String description = "Unknown Cake";
    protected double basePrice = 0.0;
    
    public String getDescription() {
        return description;
    }
    
    public abstract double getPrice();
    
    @Override
    public String toString() {
        return description + " - $" + String.format("%.2f", getPrice());
    }
}