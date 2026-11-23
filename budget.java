public class Budget 
{
    private double totalBudget;
    private double spentAmount;
    private double remainingBudget;
    private String category;
    private String description;
    private String date;



    public Budget(double totalBudget, double spentAmount, String category, String description, String date, ArrayList<String> items) {
        this.totalBudget = totalBudget;
        this.spentAmount = spentAmount;
        this.remainingBudget = totalBudget - spentAmount;
        this.category = category;
        this.description = description;
        this.date = date;
        ArrayList<String> itemsList = new ArrayList<>(items);

        
    }
}

public class Main {
    
}
