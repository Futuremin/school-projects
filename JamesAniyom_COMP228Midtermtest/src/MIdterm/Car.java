package MIdterm;

public class Car extends Item {
    private String model;
    private String type;

    public Car(int itemNo, String description, double unitPrice, String model, String type) {
        super(itemNo, description, unitPrice);
        this.model = model;
        this.type = type;
    }

    @Override
    public void display() {
        System.out.println("Car Details:");
        System.out.println("Item No: " + itemNo);
        System.out.println("Description: " + description);
        System.out.println("Unit Price: " + unitPrice);
        System.out.println("Model: " + model);
        System.out.println("Type: " + type);
    }
}


