public class DrinkRecipe {
    private String name;
    private double price;
    private int waterReq;
    private int beansReq;
    private int milkReq;

    public DrinkRecipe(String name, double price, int waterReq, int beansReq, int milkReq) {
        this.name = name;
        this.price = price;
        this.waterReq = waterReq;
        this.beansReq = beansReq;
        this.milkReq = milkReq;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getWaterReq() { return waterReq; }
    public int getBeansReq() { return beansReq; }
    public int getMilkReq() { return milkReq; }
}