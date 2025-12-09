public abstract class CakeDecorator extends Cake {
    Cake cake;
    
    public CakeDecorator(Cake cake) {
        this.cake = cake;
    }
    
    @Override
    public abstract String getDescription();
    
    @Override
    public abstract double getPrice();
}