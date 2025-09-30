package MIdterm;

mport java.util.ArrayList;

public class MainApp {
    public static void main(String[] args) {
        ArrayList<Item> items = new ArrayList<>();

        Book book1 = new Book(1, "Effective Java", 45.99, "Addison-Wesley", "Programming", 416);
        Book book2 = new Book(2, "Clean Code", 35.99, "Prentice Hall", "Programming", 464);

        Car car1 = new Car(3, "Tesla Model S", 79999.99, "Tesla", "Electric");
        Car car2 = new Car(4, "Ford Mustang", 55999.99, "Ford", "Gasoline");

        items.add(book1);
        items.add(book2);
        items.add(car1);
        items.add(car2);

        for (Item item : items) {
            item.display();
            System.out.println();
        }
    }
}
