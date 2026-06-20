import javax.swing.*;
import java.util.ArrayList;
public class ExpenseManager {

    //Keep the list private & Provide a getter when improving

    ArrayList<Expense> expenseArrayList = new ArrayList<>();

    //Takes the expense object and pass it to the ExpenseManager arraylist
    public void addExpenses(Expense expense){

        expense.ID = getHighestID();
        expenseArrayList.add(expense);
    }

    public void getExpenses(){
        if(!expenseArrayList.isEmpty()){
            //Loop through all expense object in the list
            for (Expense e : expenseArrayList) {
                System.out.println("ID: " + e.ID + "|" + e.expenseName + "|" + e.category + "|R" + e.amount);
            }
        }
        else{ System.out.println("No Expenses"); }
    }

    public void getExpByCategory(){
        if(!expenseArrayList.isEmpty()){
            //Category amount total
            double foodTotal = 0;
            double transportTotal = 0;
            double entertainmentTotal = 0;
            double otherTotal = 0;

            // Add up each category total
            for (Expense e : expenseArrayList) {
                if (e.category == Category.FOOD){
                    foodTotal += e.amount;
                }
                else if (e.category == Category.TRANSPORT){
                    transportTotal += e.amount;
                }
                else if (e.category == Category.ENTERTAINMENT){
                    entertainmentTotal += e.amount;
                }
                else{
                    otherTotal += e.amount;
                }
            }
            //Display
            System.out.println("Your Spending on each Category");
            System.out.println("FOOD : R " + foodTotal);
            System.out.println("TRANSPORT : R " + transportTotal);
            System.out.println("ENTERTAINMENT : R " + entertainmentTotal);
            System.out.println("OTHER : R " + otherTotal);
            System.out.println("Total: " + getTotalSpent());
        }
        else{ System.out.println("No Expenses"); }
    }

    public void removeExpenses(int ID){
        // IDs should never be 0 or negative
        if (ID <= 0) {
            System.out.println("Invalid ID");
            return;

        }

        for (int i = 0; i < expenseArrayList.size(); i++) {
            Expense e = expenseArrayList.get(i);
            System.out.println("ID : " + ID + " e.ID : " + e.ID);
            if (e.ID == ID) {
                expenseArrayList.remove(i);
                System.out.println("Expense successfully removed");
                return; // stop searching once found
            }
        }
        System.out.println("Invalid ID");
    }

    public double getTotalSpent(){
        double total = 0;
        for(Expense expense : expenseArrayList){
            total += expense.amount;
        }
        return total;
    }

    //Finding the highest ID no. and increment it
    public int getHighestID(){
        int maxID = 0;
        //if expenseID is greater than maxID, it becomes maxID if not we continue until we finish looping
        for(Expense e : expenseArrayList){
            if(e.ID > maxID){ maxID = e.ID; }
        }
        return maxID + 1;
    }


}
