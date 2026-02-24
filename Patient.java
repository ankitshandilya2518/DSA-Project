import java.time.LocalDate;

public class Patient {
    int id;
    String name;
    int severity;
    LocalDate arrivalDate;

    public Patient(int id, String name, int severity, LocalDate arrivalDate) {
        this.id = id;
        this.name = name;
        this.severity = severity;
        this.arrivalDate = arrivalDate;
    }

    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Severity: " + severity +
                " | Date: " + arrivalDate;
    }
} 
    


