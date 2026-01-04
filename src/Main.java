//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Team team = new Team("Team 1");

        Developer andreas = new Developer("Andreas") {
            @Override
                public String getName() {
                return super.getName();
            }
        };
        andreas.addSkill(new Skill("Java", 7));
        andreas.addSkill(new Skill("SQL", 6));

        Developer peter = new Developer("Peter") {
            @Override
            public String getName() {
                return super.getName();
            }
        };
        peter.addSkill(new Skill("Java", 1));
        peter.addSkill(new Skill("Git", 2));

        team.addDeveloper(andreas);
        team.addDeveloper(peter);

        team.printTeamOverview();
    }
}