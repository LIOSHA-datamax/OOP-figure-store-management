package product;

public class HeroModel extends Product {
    private String heroName;
    private String universe;

    public HeroModel(String name, double price, int quantity, String heroName, String universe) {
        super(name, price, quantity);
        this.heroName = heroName;
        this.universe = universe;
    }

    public HeroModel(int id, String name, double price, int quantity, String heroName, String universe) {
        super(id, name, price, quantity);
        this.heroName = heroName;
        this.universe = universe;
    }

    @Override
    public void showDetails() {
        System.out.printf("[HERO]  ID: %-3d | Tên: %-20s | Giá: %,10.0f VND | SL: %d | Hero: %s | Vũ trụ: %s%n",
                id, name, price, quantity, heroName, universe);
    }

    @Override
    public String toFileString() {
        return String.format("HERO,%d,%s,%.0f,%d,%s,%s",
                id, name, price, quantity, heroName, universe);
    }

    public String getHeroName() {
        return heroName;
    }

    public void setHeroName(String heroName) {
        this.heroName = heroName;
    }

    public String getUniverse() {
        return universe;
    }

    public void setUniverse(String universe) {
        this.universe = universe;
    }
}