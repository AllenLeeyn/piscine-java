public class WithColdMeats  extends RacletteDecorator{

    public WithColdMeats(Raclette raclette) {
        super(raclette);
    }

    public WithPickles RacletteDecorator(Raclette raclette) {
        return new WithPickles(raclette);
    }

    public int getCalories() {
        return 350 + super.getCalories();
    }

    public String getIngredients() {
        return super.getIngredients() + ", charcuterie";
    }

    public String toString() {
        return String.format("%s pour %d calories",
            this.getIngredients(), this.getCalories());
    }
}
