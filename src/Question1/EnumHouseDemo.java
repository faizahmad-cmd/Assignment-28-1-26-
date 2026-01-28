package Question1;

enum House {

    SMALL_HOUSE(25000),
    MEDIUM_HOUSE(4500),
    LARGE_HOUSE(75000);

    // variable to store price
    private int price;

    // constructor
    House(int price) {
        this.price = price;
    }

    // getter method
    public int getPrice() {
        return price;
    }
}

public class EnumHouseDemo {

    public static void main(String[] args) {

        // loop through all enum values
        for (House house : House.values()) {
            System.out.println(house + " price is " + house.getPrice());
        }
    }
}
