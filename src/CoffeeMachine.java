import java.util.List;
import java.util.ArrayList;

public class CoffeeMachine {
    private String currentStatus;
    private List<DrinkRecipe> menu;
    private Inventory inventory;
    private PaymentProcessor paymentProcessor;

    public CoffeeMachine() {
        this.currentStatus = "Ready";
        this.menu = new ArrayList<>();
        this.inventory = new Inventory(2000, 1000, 1000, 50);
        this.paymentProcessor = new PaymentProcessor();
    }

    public void selectDrink(String drinkName) {
        updateStatus("Processing selection...");
        for (DrinkRecipe recipe : menu) {
            if (recipe.getName().equalsIgnoreCase(drinkName)) {
                if (inventory.isAvailable(recipe)) {
                    System.out.println("Selected: " + drinkName + " | Price: $" + recipe.getPrice());
                } else {
                    updateStatus("Out of Stock: " + drinkName);
                }
                return;
            }
        }
        updateStatus("Drink not found");
    }

    public void startBrewing(DrinkRecipe recipe) {
        updateStatus("Brewing...");
        inventory.deductIngredients(recipe);
        System.out.println("Dispensing " + recipe.getName());
        updateStatus("Ready");
    }

    public void updateStatus(String status) {
        this.currentStatus = status;
        System.out.println("[System Status]: " + currentStatus);
    }

    public boolean loginAdmin(String pin) {
        return "1234".equals(pin);
    }
}