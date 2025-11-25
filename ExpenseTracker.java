import java.util.ArrayList;
import java.util.Scanner;

class Transactions {
      static String type;
      static String category;
      static double amount;
      static String date;
      public Transactions(String type, String category,double amount,String date) {
    	  this.type=type;
    	  this.category=category;
    	  this.amount=amount;
    	  this.date=date;
    	  
      }
      public String toString() {
    	  return date+"|"+type+"|"+category+"|Rs."+amount;
      }
}
 public class ExpenseTracker{
	static  ArrayList<Transactions> al=new ArrayList<>();
		static Scanner sc=new Scanner(System.in);
public static void main(String[] args) {
		int choice; 
		do {
			System.out.println("\n===EXPENSE TRACKER===");
			System.out.println("1.Add Income");
			System.out.println("2.Add Expense");
			System.out.println("3.View Transactions");
			System.out.println("4.Generate Report");
			System.out.println("5.Leave");
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			sc.nextLine();
			
			switch(choice){
			case 1:
				AddTransactions("Income");
				break;
			case 2:
				AddTransactions("Expense");
				break;
			case 3:ViewTransactions();
			break;
			case 4:GenerateReport();
			break;
			case 5:
				System.out.println("Leaving!.... Thank You!");
				break;
				default:
					System.out.println("Invalid Choice!..."
							+ "!Try Again!"
							);
					
			}
		}while(choice!=5);
		
	}
//Add income or expenses
public static void AddTransactions(String type) {
System.out.println("enter category:");
String category=sc.nextLine();
System.out.println("enter amount:");
double amount=sc.nextDouble();
sc.nextLine();
System.out.println("enter date(DD-MM-YYYY):");
String date=sc.nextLine();



al.add(new Transactions(type,category,amount,date));
System.out.println(type+" is successfully added!..");

}
//View transactions
public static void ViewTransactions() {
	if(al.isEmpty()) {
		System.out.println("No Transactions are found!..");
	}
	
	for(Transactions et:al) {
		System.out.println(et);
	}
}

//Generate report
public static void GenerateReport() {
	double totalamount = 0;
	double totalexpense=0;
	for(Transactions et:al) {
		if(et.type.equals("Income")) {
			totalamount+=et.amount;
		}else {
			totalexpense+=et.amount;
		}
		}
	System.out.println("\n--Financial Report---");
	System.out.println("Total Income:Rs"+totalamount);
	System.out.println("Total Expenses:Rs"+totalexpense);
	System.out.println("Balance:Rs"+(totalamount-totalexpense));
	}
}

