import java.io.*;

public class FileManager implements Savable{

    //Accept the ArrayList from the ExpenseManager class from main
    ExpenseManager expenseManager;
    Budget budget;
    FileManager(ExpenseManager expenseManager, Budget budget){
        this.expenseManager = expenseManager;
        this.budget = budget;
    }

    String ExpenseFilePath = "Expenses.txt";
    String BudgetFilePath = "Budget.txt'";

    //Expenses
    @Override
    public void saveExpToFile(){

        try(FileWriter writer = new FileWriter(ExpenseFilePath)){

            for(Expense e: expenseManager.expenseArrayList){
                writer.write(e.ID + "|" + e.expenseName + "|" + e.category + "|" + e.amount + "\n");

            }
            System.out.println("Data saved successfully.");
            System.out.println("Goodbye 👋");

        }
        catch(FileNotFoundException e){
            System.out.println("Could Not Locate File");
        }
        catch(IOException e){
            System.out.println("Could Not Write File");
        }
    }

    @Override
    public void loadExpToMain(){
        int ID = 0;
        String expenseName = "";
        Category category = Category.FOOD; // Initialising to a random enum constant that will be overwritten
        double amount = 0;

        try(BufferedReader reader = new BufferedReader(new FileReader(ExpenseFilePath))){

            String line;

            while((line = reader.readLine()) != null){

                //Split the string
                String[] parts = line.split("\\|");

                // Assign it to variables
                if(parts.length == 4) {
                    ID = Integer.parseInt(parts[0]);
                    expenseName = parts[1];
                    category = Category.valueOf(parts[2]);
                    amount = Double.parseDouble(parts[3]);
                }
                //Create a new Expenses object & add it to Expense manger arrayList
                expenseManager.addExpenses(new Expense(ID, expenseName, category, amount));
            }
        }

        catch(FileNotFoundException e){
            System.out.println("Could Not Locate File");
        }
        catch(IOException e){
            System.out.println("Could Not Read File");
        }
    }

    //Budget
    @Override
    public void saveBgtToFile(){
        String fileContent = String.valueOf(budget.getMonthlyBudget());//Type cast the double to string

        try(FileWriter writer = new FileWriter(BudgetFilePath)){
            writer.write(fileContent);
        }
        catch(FileNotFoundException e){
            System.out.println("Could Not Locate File");
        }
        catch(IOException e){
            System.out.println("Could Not Write File");
        }
    }

    @Override
    public void loadBgtToMain(){

        try(BufferedReader reader = new BufferedReader(new FileReader(BudgetFilePath))){
            double monthlyBudget;

            String line;

            while((line = reader.readLine()) != null){

                monthlyBudget = Double.parseDouble(line);

                budget.setMonthlyBudget(monthlyBudget);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Could Not Locate File");
        }
        catch(IOException e){
            System.out.println("Could Not Read File");
        }

    }

}
