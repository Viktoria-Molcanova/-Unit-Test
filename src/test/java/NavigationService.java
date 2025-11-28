public class NavigationService {
    private String[] blockedAreas;

    public NavigationService(String[] blockedAreas) {
        this.blockedAreas = blockedAreas;
    }

    public boolean isAreaAccessible(String area) {
        for (String blocked : blockedAreas) {
            if (blocked.equals(area)) return false;
        }
        return true;
    }

    public String returnToBase() {
        return "Возвращаюсь на базу. Путь свободен.";
    }
}
