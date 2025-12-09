public class ConcreteCakeCreator implements CakeCreator {
    
    @Override
    public Cake createCake(String type) {
        switch (type.toLowerCase()) {
            case "apple": return new AppleCake();
            case "cheese": return new CheeseCake();
            case "chocolate": return new ChocolateCake();
            default: System.out.println("Unknown cake type: " + type);
                return null;
        }
    }
}
