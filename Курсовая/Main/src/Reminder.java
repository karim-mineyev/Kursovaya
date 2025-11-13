import java.time.LocalTime;
import java.util.concurrent.*;


class Reminder {
    private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public void startReminders(User user) {
        for (Lekarstva med : user.getMedicines()) {
            long delay = java.time.Duration.between(LocalTime.now(), med.getTime()).getSeconds();
            if (delay < 0) continue;
            scheduler.schedule(() -> {
                System.out.println(user.getUsername() + ", пора принять " + med.getName() + " (" + med.getDosage() + ")");
            }, delay, TimeUnit.SECONDS);
        }
    }
}


