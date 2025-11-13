import java.time.LocalTime;

class Lekarstva {
    private String name;
    private String dosage;
    private LocalTime time;

    public Lekarstva(String name, String dosage, LocalTime time) {
        this.name = name;
        this.dosage = dosage;
        this.time = time;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public String toString() {
        return name + " (" + dosage + ") — принять в " + time;
    }
}
