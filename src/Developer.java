import java.util.ArrayList;

public abstract class Developer {

    protected String name;
    protected ArrayList<Skill> skills;

    public Developer(String name) {
        this.name = name;
        this.skills = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Skill> getSkills() {
        return skills;
    }

    public void addSkill(Skill skill) {
        for (Skill s : skills) {
            if (s.getName().equalsIgnoreCase(skill.getName())) {
                System.out.println("Skill already exists");
                return;
            }
        }
        skills.add(skill);
    }

    public void updateSkillLevel(String skillName, int newLevel) {
        for (Skill s : skills) {
            if (s.getName().equalsIgnoreCase(skillName)) {
                s.setLevel(newLevel);
                return;
            }
        }
        System.out.println("Skill not found");
    }
}
