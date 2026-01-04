import java.util.ArrayList;
import java.util.Map;

public class Team {

    private String name;
    private ArrayList<Developer> developers;

    public Team(String name) {
        this.name = name;
        this.developers = new ArrayList<>();
    }

    public void addDeveloper(Developer developer) {
        developers.add(developer);
    }

    public void removeDeveloper(String name) {
        Developer d = findDeveloper(name);
        if (d != null) {
            developers.remove(d);
        }
    }

    public Developer findDeveloper(String name) {
        for (Developer developer : developers) {
            if (developer.getName().equalsIgnoreCase(name)) {
                return developer;
            }
        }
        return null;
    }

    // 1️⃣ Print overview
    public void printTeamOverview() {
        System.out.println("Team: " + name);
        System.out.println("------------------");

        for (Developer developer : developers) {
            System.out.println("Name: " + developer.getName());

            for (Skill skill : developer.getSkills()) {
                System.out.println(skill.getName() + " (" + skill.getLevel() + ")");
            }
            System.out.println();
        }
    }

    // Finder den bedste dev ved skill niveau.
    public Developer findBestDeveloperForSkill(String skillName) {
        Developer bestDeveloper = null;
        int highestLevel = 0;

        for (Developer developer : developers) {
            for (Skill skill : developer.getSkills()) {
                if (skill.getName().equalsIgnoreCase(skillName)) {
                    if (skill.getLevel() > highestLevel) {
                        highestLevel = skill.getLevel();
                        bestDeveloper = developer;
                    }
                }
            }
        }
        return bestDeveloper;
    }

    /*public ArrayList<Developer> findDevelopersMeetingRequirements(Map<String, Integer> requirements) {
        ArrayList<Developer> result = new ArrayList<>();

        for (Developer developer : developers) {
            boolean meetsAll = true;

            for (Map.Entry<String, Integer> req : requirements.entrySet()) {

        }
    } */
}
