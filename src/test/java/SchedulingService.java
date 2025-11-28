import java.util.ArrayList;
import java.util.List;

public class SchedulingService {
    private List<String> schedules = new ArrayList<>();

    public boolean addSchedule(String time) {
        if (!time.matches("\\d{2}:\\d{2}")) {
            return false;
        }
        schedules.add(time);
        return true;
    }

    public List<String> getSchedules() {
        return new ArrayList<>(schedules);
    }
}
