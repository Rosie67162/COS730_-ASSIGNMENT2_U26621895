public class Researcher {

    private String name;

    public Researcher(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void receiveNotification(
            String message) {

        System.out.println(
                "\nNotification for "
                        + name
                        + ": "
                        + message
        );
    }
}