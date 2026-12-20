
class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {

        super(name, location);
        this.university = university;
        this.departments = departments;

        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);
        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
        super.cleanup();
    }
}

class CollegeStd{
    public static void main(String[] args) {

        Department d = new Department(
            "Hindusthan Institution",
            "Coimbatore",
            "Anna University",
            8,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\nDepartment Details:");
        System.out.println("Institution: " + d.name);
        System.out.println("Location: " + d.location);
        System.out.println("University: " + d.university);
        System.out.println("Departments: " + d.departments);
        System.out.println("Department Name: " + d.deptName);
        System.out.println("HOD: " + d.hod);

        System.out.println("\nCleanup Order:");
        d.cleanup();
    }
}