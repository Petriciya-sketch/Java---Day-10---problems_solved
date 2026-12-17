
import java.util.ArrayList;

// Parent class
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Pay: " + calculatePay());
    }
}

// Doctor class
class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = fee;
        this.patientsSeen = patients;
    }

    @Override
    double calculatePay() {
        return salary + (consultationFee * patientsSeen);
    }
}

// Nurse class
class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }

        return salary;
    }
}

// Technician class
class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculatePay() {
        return salary + (certifications * 2000);
    }
}

// Main class
public class Main8 {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(101, "Arun", 50000,
                                 "Cardiologist", 500, 20));

        staffList.add(new Nurse(102, "Priya", 25000,
                                "Night", 5));

        staffList.add(new Technician(103, "Kumar", 30000,
                                     "Blood Lab", 1));

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staffList) {
            System.out.println("--------------------");
            s.display();
        }
    }
}
