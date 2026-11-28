import java.util.ArrayList;
import java.util.HashMap;

public class Budget 
{
    private String item;
    private double amount;
    private double totalBudget;
    private double spentAmount;
    private double remainingBudget;
    private String category;
    private String description;                                                                                                                                                                                                                                                                                            
    private ArrayList<String> items;
    private ArrayList<Double> amounts;
    private ArrayList<String> categories;

    public Budget() {
        this.item = "";
        this.amount = 0.0;
        this.totalBudget = 0.0;
        this.spentAmount = 0.0;
        this.remainingBudget = 0.0;
        this.category = "";
        this.description = "";
        this.items = new ArrayList<>();
        this.amounts = new ArrayList<>();
        this.categories = new ArrayList<>();
    }

    public void add(String item, double amount, String category) {
        this.item = item;
        this.amount = amount;
        this.category = category;
        spentAmount += amount;
        remainingBudget = totalBudget - spentAmount;
        items.add(item);
        amounts.add(amount);
        categories.add(category);
        if (remainingBudget < 0) {
            System.out.println("Warning: You have exceeded your budget!");
            return;
        }
    }

    public void remove(String item) {
        int index = -1;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).startsWith(item + " ($")) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            double amount = amounts.get(index);
            spentAmount -= amount;
            remainingBudget = totalBudget - spentAmount;
            items.remove(index);
            amounts.remove(index);
            categories.remove(index);
        } else {
            System.out.println("Item not found in the budget.");
        }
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

    public double getTotalBudget() {
        return totalBudget;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String setCategory(String category) {
        this.category = category;
        return category;
    }

    public String setDescription(String description) {
        this.description = description;
        return description;
    }

    public String printSummary() {
        HashMap<String, Double> categoryTotals = new HashMap<>();
        for (int i = 0; i < categories.size(); i++) {
            String cat = categories.get(i);
            double amount = amounts.get(i);

            if (categoryTotals.containsKey(cat)) {
                categoryTotals.put(cat, categoryTotals.get(cat) + amount);
            } else {
                categoryTotals.put(cat, amount);
            }
        }

        String summary = "Budget Summary:\n";
        summary += "Total Budget: $" + totalBudget + "\n";
        summary += "Spent Amount: $" + spentAmount + "\n";
        summary += "Remaining Budget: $" + remainingBudget + "\n";
        summary += "Items:\n";
        for (String item : items) {
            summary += "- " + item + "\n";
        }

        summary += "Spending by Category:\n";
        for (String cat : categoryTotals.keySet()) {
            double total = categoryTotals.get(cat);
            summary += "- " + cat + ": $" + String.format("%.2f", total) + "\n";
        }

        summary = summary.trim();
        return summary;
    }




}


