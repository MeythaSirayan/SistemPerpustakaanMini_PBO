public class Member {
    private String level;

    public Member(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }

    public double getDiskon() {
        if (level.equalsIgnoreCase("Silver")) {
            return 0.10;
        } else if (level.equalsIgnoreCase("Gold")) {
            return 0.20;
        } else if (level.equalsIgnoreCase("Platinum")) {
            return 0.30;
        } else {
            return 0.0;
        }
    }
}