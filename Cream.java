public class Cream extends CakeDecorator {
    public Cream(Cake cake) {
        super(cake);
    }
    
    @Override
    public String getDescription() {
        return cake.getDescription() + ", Cream";
    }
    
    @Override
    public double getPrice() {
        return cake.getPrice() + 1.5;
    }
}