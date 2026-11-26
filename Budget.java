import java.util.ArrayList;



public class Budget 
{
    private double totalBudget;
    private double spentAmount;
    private double remainingBudget;
    private String category;
    private String description;                                                                                                                                                                                                                                                                                            
    private ArrayList<String> items;




    public Budget() {
        this.totalBudget = 0.0;
        this.spentAmount = 0.0;
        this.remainingBudget = 0.0;
        this.category = "";
        this.description = "";
        this.items = new ArrayList<>();
    }

    public void addItem(String item, double amount, String category) {
        this.category = category;
        spentAmount += amount;
        remainingBudget = totalBudget - spentAmount;
        items.add(item + " ($" + amount + ")" + " - Category: " + category);
    }

    public void setTotalBudget(double totalBudget) {
        this.totalBudget = totalBudget;
        remainingBudget = totalBudget - spentAmount;
    }

    public double getRemainingBudget() {
        return remainingBudget;
    }

    public double getSpentAmount() {
        return spentAmount;
    }

    public void printSummary() {
        System.out.println("Budget Summary:");
        System.out.println("Total Budget: $" + totalBudget);
        System.out.println("Spent Amount: $" + spentAmount);
        System.out.println("Remaining Budget: $" + remainingBudget);
        System.out.println("Items:");
        for (String item : items) {
            System.out.println("- " + item);
        }
    }




}


