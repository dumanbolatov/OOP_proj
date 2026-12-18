public class Gallery {
    private String name;
    private String city;

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public Gallery(String name, String city) {
        this.name = name;
        this.city = city;
    }
    void printLoc() {
        System.out.println("Location:" + getName() + " in " + getCity());
    }
}
