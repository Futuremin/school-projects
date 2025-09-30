package MIdterm;

public abstract class Item {
    protected int itemNo;
    protected String description;
    protected double unitPrice;

    public Item(int itemNo, String description, double unitPrice) {
        this.itemNo = itemNo;
        this.description = description;
        this.unitPrice = unitPrice;
    }

    public abstract void display();
}

