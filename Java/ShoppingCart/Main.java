import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Inventory inventory = new Inventory(
            new Item[] {
                new Item("Apple", 10),
                new Item("Banana", 20),
                new Item("Orange", 15),
                new Item("Soap", 5),
                new Item("Shampoo", 8),
                new Item("Toothpaste", 12),
                new Item("Milk", 6)
            }
        );

        ArrayList<Item> cart = new ArrayList<>();

        boolean continueShoppping = true;
        while(continueShoppping){

            System.out.println("SHOPPING CART");
            System.out.println("1. View Inventory");
            System.out.println("2. Add Item To Cart");
            System.out.println("3. Bill And Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            switch(choice){
                case 1 -> System.out.println(inventory);
                case 2 -> {
                    int continueAdding = 0;
                    do{
                        System.out.print("Enter the name of the item : ");
                        String itemName = scanner.nextLine();
                        Item item;
                        if ((item = getItemByName(itemName, inventory, cart)) != null){
                            cart.add(item);
                            System.out.println(itemName + " added to Cart.");
                        }
                        else{
                            break;
                        }
                    }while(true);
                }

                case 3 -> {
                    for(int i=0; i<cart.size(); i++){
                        System.out.println(cart.get(i).name + " - $" + cart.get(i).price);
                    }
                    System.out.println("Total Bill - $" + billTotal(cart));
                    continueShoppping = false;
                }
                    
                default -> System.out.println("Invalid input:");
            }
            System.out.println();
        }
    }
    public static Item getItemByName(String name, Inventory inventory, ArrayList<Item> cart){
        for(Item item : inventory.items){
            if (name.equals(item.name)){
                return item;
            }
        }
        System.out.println("Item not found.");
        return null;
    }
    public static double billTotal(ArrayList<Item> arrayList){
        double total = 0;
        for(int i=0; i<arrayList.size(); i++){
            total += arrayList.get(i).price;
        }
        return total;
    }
}