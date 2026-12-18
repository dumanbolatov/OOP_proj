public class Painting {
    private String name;
    private int year;
    private String author;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }
    void printInfo() {
        System.out.println(getName() + ", Author: " + getAuthor());
    }
    boolean isAcceptable(int year) {
        return year >= 1300 && year <=1600;
    }
    public void setYear(int year){
        this.year=year;
        if (isAcceptable(year)) {
            System.out.println("Date: " + getYear()+ " -> Painting Is Suitable for Exhibition");
        } else {
            System.out.println("This painting Is not from Renaissance");
        }
    }
    public void compAccept(Painting other) {
        if (this.year < other.year){
            System.out.println(this.name + " is older than " + other.name + " by " + (other.year-this.year) + " years");
        } else if (this.year > other.year) {
            System.out.println(this.name + " is newer than " + other.name + " by " + (this.year-other.year + " years"));
        }
        else {
            System.out.println(this.name + " and " + other.name + " were painted in the same year");
        }
    }
}
