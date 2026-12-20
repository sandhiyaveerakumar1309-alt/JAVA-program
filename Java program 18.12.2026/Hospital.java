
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
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double fee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        this.fee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + (fee * patients);
    }
}

class Nurse extends Staff {
    String shift;
    int wardNo;

    Nurse(int id, String name, double salary,
          String shift, int wardNo) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNo = wardNo;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 2000;
        }
        return salary;
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + (certifications * 1000);
    }
}

class Hospital{
    public static void main(String[] args) {

        Staff[] staff = {
            new Doctor(101, "Arun", 50000, "Heart", 500, 10),
            new Nurse(102, "Priya", 25000, "Night", 2),
            new Technician(103, "Kumar", 30000, "Blood Lab", 3)
        };

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staff) {
            s.display();
            System.out.println("------------------");
        }
    }
}
