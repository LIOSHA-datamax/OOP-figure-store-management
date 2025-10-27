package product;

public class AnimeModel extends Product {
    private String animeName;
    private String characterName;

    public AnimeModel(String name, double price, int quantity, String animeName, String characterName) {
        super(name, price, quantity);
        this.animeName = animeName;
        this.characterName = characterName;
    }

    public AnimeModel(int id, String name, double price, int quantity, String animeName, String characterName) {
        super(id, name, price, quantity);
        this.animeName = animeName;
        this.characterName = characterName;
    }

    @Override
    public void showDetails() {
        System.out.printf("[ANIME] ID: %-3d | Tên: %-20s | Giá: %,10.0f VND | SL: %d | Anime: %s | NV: %s%n",
                id, name, price, quantity, animeName, characterName);
    }

    @Override
    public String toFileString() {
        return String.format("ANIME,%d,%s,%.0f,%d,%s,%s",
                id, name, price, quantity, animeName, characterName);
    }

    public String getAnimeName() {
        return animeName;
    }

    public void setAnimeName(String animeName) {
        this.animeName = animeName;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }
}