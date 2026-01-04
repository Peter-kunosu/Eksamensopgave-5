public class Skill {

    private String name;
    private int level;

    public Skill(String name, int level) {
        this.name = name;
        setLevel(level);
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        if (level < 1 || level > 10) {
            throw new IllegalArgumentException("Skill level must be between 1 and 10");
        }
        this.level = level;
    }
}
