public class Student {
    private int id;
    private String firstName;
    private String lastName;
    private int course;

    // Default konstruktor
    public Student() {
        this.id = 0;
        this.firstName = "Noma'lum";
        this.lastName = "Noma'lum";
        this.course = 1;
    }

    // Parametrli konstruktor
    public Student(int id, String firstName, String lastName, int course) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.course = course;
    }

    // Getter va Setter metodlari
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getCourse() { return course; }
    public void setCourse(int course) { this.course = course; }
}
