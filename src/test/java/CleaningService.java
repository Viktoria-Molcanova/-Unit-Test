public class CleaningService {
    private BatteryService battery;
    private NavigationService navigation;

    public CleaningService(BatteryService battery, NavigationService navigation) {
        this.battery = battery;
        this.navigation = navigation;
    }

    public String startCleaning(String area) {
        if (battery.isLow()) {
            return "Ошибка: Низкий заряд. Возвращаюсь на базу.";
        }
        if (!navigation.isAreaAccessible(area)) {
            return "Ошибка: Зона '" + area + "' недоступна.";
        }
        return "Уборка зоны '" + area + "' началась.";
    }

    public String returnToBase() {
        return navigation.returnToBase();
    }
}
