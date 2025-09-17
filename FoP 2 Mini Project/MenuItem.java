// MenuItem class representing items in the menu
class MenuItem {
    private String name; // Name of the menu item
    private double price; // Price of the menu item

    // Constructor to initialize name and price of the menu item, what will be included in the menu
    MenuItem(String name, double price){
        this.name = name; // Initialize name
        this.price = price; // Initialize price
    }
    // Get method for name
    public String getName(){
        return name; // Return the name of the menu item
    }
    // Get method for price
    public double getPrice(){
        return price; // Return the price of the menu item
    }
}