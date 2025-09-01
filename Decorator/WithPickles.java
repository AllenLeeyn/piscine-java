public class WithPickles extends RacletteDecorator{

    public WithPickles(Raclette raclette) {
        super(raclette);
    }

    public WithPickles RacletteDecorator(Raclette raclette) {
        return new WithPickles(raclette);
    }

    public int getCalories() {
        return 50 + super.getCalories();
    }

    public String getIngredients() {
        return super.getIngredients() + ", cornichons";
    }

    public String toString() {
        return String.format("%s pour %d calories",
            this.getIngredients(), this.getCalories());
    }
}
