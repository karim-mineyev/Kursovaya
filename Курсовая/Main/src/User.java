import java.util.ArrayList;
import java.util.List;

class User {
    private String username;
    private String password;
    private List<Lekarstva> medicines = new ArrayList<>();

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public boolean checkPassword(String pwd) { return password.equals(pwd); }

    public void addMedicine(Lekarstva m) { medicines.add(m); }
    public List<Lekarstva> getMedicines() { return medicines; }
}