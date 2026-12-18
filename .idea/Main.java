public class Main {
    public static void main(String[] args) {
        Painting s1 = new Painting();
        Gallery c1 = new Gallery("Uffizi Gallery", "Florence");
        s1.setName("The Birth of Venus");
        s1.setAuthor("Sandro Botticelli");
        s1.printInfo();
        s1.setYear(1486);
        c1.printLoc();
        System.out.println();

        Painting s2 = new Painting();
        Gallery c2 = new Gallery("Museo del Prado", "Madrid");
        s2.setName("The Garden of Earthly Delights");
        s2.setAuthor("Hieronymus Bosch");
        s2.printInfo();
        s2.setYear(1510);
        c2.printLoc();
        System.out.println();

        Painting s3 = new Painting();
        Gallery c3 = new Gallery("Royal Museums of Fine Arts of Belgium", "Brussels");
        s3.setName("The Death of Marat");
        s3.setAuthor("Jacques-Louis David");
        s3.printInfo();
        s3.setYear(1793);
        c3.printLoc();
        System.out.println();

        s1.compAccept(s2);
        s2.compAccept(s3);
        s3.compAccept(s1);


    }
}