import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //SmartExpense_BudgetManagers

        Scanner scanner = new Scanner(System.in);
        ExpenseManager expenseManager = new ExpenseManager();
        Budget budget = new Budget();
        FileManager fileManager = new FileManager(expenseManager, budget);

        //Variables
        boolean isRunning = true;
        String expenseName;
        String category = " ";
        double monthlyBudget = 0;
        double amount = 0;
        int choice = 0;

        fileManager.loadBgtToMain();// Load Budget from txt to the Main
        fileManager.loadExpToMain();// Load Exp from txt to the ArrayList


        // Adding a Loading Screen to Simulate Loading Data
        for(int i =0 ; i < 3; i++){

            // Adding '.' after every second
            if(i == 0){
                System.out.print("Loading data.");
            }
            else if(i == 1){
                try {
                    Thread.sleep(1000);
                    System.out.print(".");
                }
                catch(InterruptedException e){
                    System.out.println("Thread Was Interrupted");
                }
            }
            else{
                try {
                    Thread.sleep(1000);
                    System.out.print(".\n");
                    Thread.sleep(1000);
                }
                catch(InterruptedException e){
                    System.out.println("Thread Was Interrupted");
                }
            }
        }

        //Runs until the user exit
        while (isRunning){
            //Displaying the Menu
            System.out.println("===== SMART BUDGET MANAGER ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Expenses By Category");
            System.out.println("4. Set Monthly Budget");
            System.out.println("5. View Budget Status");
            System.out.println("6. Delete Expense");
            System.out.println("7. Save & Exit");
            System.out.println("===============================");

            //Error Handling User's Menu choice
            try{
                System.out.print("Enter an option: ");
                choice = scanner.nextInt();
            }
            catch(InputMismatchException e){
                System.out.println("Invalid Input! Enter a Number.");
                //We make the choice invalid so the program doesn't run on an old selected choice
                scanner.nextLine();
                choice = -1;
                continue;
            }
            catch(Exception e){
                System.out.println("Something went wrong!");
            }
            //------------------Ends here-----------------------
            scanner.nextLine();//clearing the input buffer

            switch (choice) {
                // Accepting user Input from the menu
                case 1 -> {
                    System.out.print("Enter an expense name: ");
                    expenseName = scanner.nextLine();

                    //Error handling for the enum constant
                    try{
                        System.out.print("Enter category (FOOD/ TRANSPORT/ ENTERTAINMENT/ OTHER): ");
                        category = scanner.nextLine().toUpperCase();

                        switch (Category.valueOf(category)) {
                            case FOOD, TRANSPORT, ENTERTAINMENT, OTHER -> System.out.println("Category Added");
                        }
                    }
                    catch(IllegalArgumentException e){
                        System.out.println("Invalid Category choose (FOOD/ TRANSPORT/ ENTERTAINMENT/ OTHER)");
                        scanner.nextLine();
                        continue;
                    }
                    catch (Exception e) {
                        System.out.println("Something went wrong");
                    }
                    //--------------------------Ends here---------------------

                    //Error Handling User's amount choice
                    try{
                        System.out.print("Enter an amount: ");
                        amount = scanner.nextDouble();
                    }
                    catch(InputMismatchException e){
                        System.out.println("Invalid Input! Enter a number.");
                        scanner.nextLine();
                        continue;
                    }
                    catch(Exception e){
                        System.out.println("Something went wrong!");
                    }
                    scanner.nextLine();//clearing the input buffer
                    //--------------------Ends here----------------

                    //Putting User Input Into An Expense Object & adding it to ExpenseManager List
                    Expense expense = new Expense(expenseName, Category.valueOf(category), amount);
                    expenseManager.addExpenses(expense);
                }
                case 2 ->  expenseManager.getExpenses();
                case 3 ->  expenseManager.getExpByCategory();
                case 4 -> {
                    //Error Handling User's amount choice
                    try{
                        System.out.print("Set Your Monthly Budget: ");
                        monthlyBudget = scanner.nextDouble();

                        //Preventing negative monthly budget
                        if(monthlyBudget > 0){
                            budget.setMonthlyBudget(monthlyBudget);

                        }
                        else{
                            System.out.println("Budget can't be negative");
                        }
                    }
                    catch(InputMismatchException e){
                        System.out.println("Invalid Input! Enter a number.");
                    }
                    catch(Exception e){
                        System.out.println("Something went wrong!");
                    }
                    //--------------------Ends here----------------
                    scanner.nextLine();//clearing the input buffer
                }
                case 5 -> {
                    try{
                        System.out.println("Monthly Budget: R" + budget.getMonthlyBudget());
                        System.out.println("Total Spend: R" + expenseManager.getTotalSpent());
                        System.out.println("Remaining: R" + (budget.getMonthlyBudget() - expenseManager.getTotalSpent()));
                    }
                    catch(NullPointerException e){
                        System.out.println("No Monthly Budget Has Been Set Up. ");
                    }
                }
                case 6 -> {
                    try{
                        System.out.println("Remove Expense BY ID");
                        System.out.print("Enter the ID: ");
                        int ID = scanner.nextInt();
                        expenseManager.removeExpenses(ID); //Call the removeExpenses method from the expenseManager
                    }
                    catch(InputMismatchException e){
                        System.out.println("Invalid Input! Enter a number.");
                    }
                    catch(Exception e){
                        System.out.println("Something went wrong!");
                    }
                    scanner.nextLine();//clearing the input buffer
                    //--------------------Ends here----------------

                }
                case 7 -> {

                    // Adding a Saving Screen to Simulate Saving Data
                    for(int i =0 ; i < 3; i++){

                        // Adding '.' after every second
                        if(i == 0){
                            System.out.print("Saving data.");
                        }
                        else if(i == 1){
                            try {
                                Thread.sleep(1000);
                                System.out.print(".");
                            }
                            catch(InterruptedException e){
                                System.out.println("Thread Was Interrupted");
                            }
                        }
                        else{
                            try {
                                Thread.sleep(1000);
                                System.out.print(".\n");
                                Thread.sleep(1000);
                            }
                            catch(InterruptedException e){
                                System.out.println("Thread Was Interrupted");
                            }
                        }
                    }

                    fileManager.saveBgtToFile();
                    fileManager.saveExpToFile();

                    isRunning = false;
                }
                default -> System.out.println("Invalid Option");

            }
        }

    }
}