package model;

public class Coordinator {
    private int coordinator_id;
    private String name;
    private String email;
    private String phone;

    // Default constructor
    public Coordinator() {}

    // Parameterized constructor (optional)
    public Coordinator(int coordinator_id, String name, String email, String phone) {
        this.coordinator_id = coordinator_id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
    public int getCoordinator_id() {
        return coordinator_id;
    }

    public void setCoordinator_id(int coordinator_id) {
        this.coordinator_id = coordinator_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "Coordinator{" +
                "ID=" + coordinator_id +
                ", Name='" + name + '\'' +
                ", Email='" + email + '\'' +
                ", Phone='" + phone + '\'' +
                '}';
    }
}
