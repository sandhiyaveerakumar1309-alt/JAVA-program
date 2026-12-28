class Configuration {
    static final String appName = "Student App";
    static final String version = "1.0";
    static final int maxUsers = 100;

    static {
        System.out.println("Application Loaded Successfully");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static boolean checkVersion(String v) {
        return version.equals(v);
    }

    public static void main(String[] args) {
        Configuration.display();

        System.out.println("Version Supported: "
                + Configuration.checkVersion("1.0"));
    }
}