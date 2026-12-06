package model;

public abstract class Pet {
    private String name;
    private int hunger;
    private int happiness;
    private int stamina;
    private int clean;

    public Pet(String name) {
        this.name = name;
        hunger = GameConfig.MAX_STAT;
        happiness = GameConfig.MAX_STAT;
        stamina = GameConfig.MAX_STAT;
        clean = GameConfig.MAX_STAT;
    }

    //Static helper: keeps a stat between 0 and the max
    private static int clamp(int value) {
        return Math.max(0, Math.min(GameConfig.MAX_STAT, value));
    }

    public String getName()   { return name; }
    public int getHunger()    { return hunger; }
    public int getHappiness() { return happiness; }
    public int getStamina()   { return stamina; }
    public int getClean()     { return clean; }

    public void changeHunger(int amount)    { hunger = clamp(hunger + amount); }
    public void changeHappiness(int amount) { happiness = clamp(happiness + amount); }
    public void changeStamina(int amount)   { stamina = clamp(stamina + amount); }
    public void changeClean(int amount)     { clean = clamp(clean + amount); }

    //Time passes: every pet loses stats
    public void tick() {
        changeHunger(-GameConfig.HUNGER_DECAY);
        changeHappiness(-GameConfig.HAPPINESS_DECAY);
        changeStamina(-GameConfig.STAMINA_DECAY);
        changeClean(-GameConfig.CLEAN_DECAY);
    }

    //Each kind of pet makes its own sound
    public abstract String speak();
}