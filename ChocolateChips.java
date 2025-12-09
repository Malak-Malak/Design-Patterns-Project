public class ChocolateChips extends CakeDecorator {
    public ChocolateChips(Cake cake) {
        super(cake);
    }
    
    @Override
    public String getDescription() {
        return cake.getDescription() + ", Chocolate Chips";
    }
    
    @Override
    public double getPrice() {
        return cake.getPrice() + 2.5;
    }
}