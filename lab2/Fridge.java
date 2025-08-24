import java.util.ArrayList;
import java.util.List;

public class Fridge {
    private List<String> foodItems = new ArrayList<>();
    private int balance = 0;

    public Fridge(int initialBalance) {
       this.balance += initialBalance;
    }

    public void addFood(String item, int cost) {
        if (cost <= this.balance && item != null && cost >= 0) {
            this.foodItems.add(item);
            this.balance -= cost;
            System.out.println("Item " + item + " has been added to the fridge.");
        }
        else {
            System.out.println("Error");
        }
    }

    public void getFood(String item) {
        if (this.foodItems.contains(item)) {
            this.foodItems.remove(item);
            System.out.println("Item " + item + " has been removed from the fridge.");
        }
        else {
            System.out.println("Error");
        }
    }

    public void checkStatus() {
        System.out.println("Food items:");
        if (this.foodItems.size() == 0) {
            System.out.println("(none)");
        }
        else {
            for (int i = 0; i < this.foodItems.size(); i++) {
                System.out.println(this.foodItems.get(i));
            }
        }
        System.out.println("Balance: €" + this.balance);
    }


}

