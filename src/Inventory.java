public class Inventory {
    private int waterLevel;
    private int coffeeBeansLevel;
    private int milkLevel;
    private int cupsCount;

    public Inventory(int waterLevel, int coffeeBeansLevel, int milkLevel, int cupsCount) {
        this.waterLevel = waterLevel;
        this.coffeeBeansLevel = coffeeBeansLevel;
        this.milkLevel = milkLevel;
        this.cupsCount = cupsCount;
    }

    public boolean isAvailable(DrinkRecipe recipe) {
        return waterLevel >= recipe.getWaterReq() &&
                coffeeBeansLevel >= recipe.getBeansReq() &&
                milkLevel >= recipe.getMilkReq() &&
                cupsCount > 0;
    }

    public void deductIngredients(DrinkRecipe recipe) {
        if (isAvailable(recipe)) {
            waterLevel -= recipe.getWaterReq();
            coffeeBeansLevel -= recipe.getBeansReq();
            milkLevel -= recipe.getMilkReq();
            cupsCount -= 1;
        }
    }

    public void refill(int w, int b, int m, int c) {
        this.waterLevel += w;
        this.coffeeBeansLevel += b;
        this.milkLevel += m;
        this.cupsCount += c;
    }
}