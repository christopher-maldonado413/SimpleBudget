public class Main {
    public static void main(String[] args) {
        Budget budget = new Budget();
        budget.setTotalBudget(1000.0);
        budget.add("Groceries", 150.0, "Food");
        budget.add("Movie Tickets", 30.0, "Entertainment");
        budget.add("Electricity Bill", 75.0, "Utilities");
        budget.add("Dining Out", 60.0, "Food");
        budget.remove("Movie Tickets");
        budget.add("Concert Tickets", 120.0, "Entertainment");
        budget.add("New Shoes", 80.0, "Clothing");
        budget.add("Gym Membership", 50.0, "Health");
        budget.add("Vacation", 500.0, "Travel");
        budget.add("Books", 40.0, "Education");
        budget.add("Car Maintenance", 200.0, "Transportation");
        budget.add("Coffee", 15.0, "Food");
        budget.add("Streaming Service", 12.0, "Entertainment");
        budget.add("Gift for Friend", 25.0, "Gifts");
        budget.add("Home Decor", 100.0, "Home");
        budget.add("Charity Donation", 30.0, "Charity");

        // Print the summary of the budget
        String summary = budget.printSummary();
        System.out.println(summary);
    }
    
}
