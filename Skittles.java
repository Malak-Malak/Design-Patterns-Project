public class Skittles extends CakeDecorator {
    public Skittles(Cake cake) {
        super(cake);
    }
    
    @Override
    public String getDescription() {
        return cake.getDescription() + ", Skittles";
    }
    
    @Override
    public double getPrice() {
        return cake.getPrice() + 3.0;
    }
}