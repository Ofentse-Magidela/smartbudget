public class Expense {

    String expenseName;
    Category category;
    double amount;
    int ID = 0;

    Expense(String expenseName, Category category, double amount){
        this.expenseName = expenseName;
        this.category = category;
        this.amount = amount;

    }

    Expense(int ID, String expenseName, Category category, double amount){
        this.ID = ID;
        this.expenseName = expenseName;
        this.category = category;
        this.amount = amount;

    }



}
