import java.util.Scanner;
import java.util.ArrayList;
public class Checkout{

//Declare Arraylist for products
static ArrayList<String> products = new ArrayList<>();

//Declare array list for pieces of each product
static ArrayList<Integer> productPieces = new ArrayList<>();
 
//Declare ArrayList for productPrizePerUnit
static ArrayList<Double> productPrizePerUnit = new ArrayList<>();


//Declare Arraylist for totalPrize for each product
static ArrayList<Double> totalPrizePerProduct = new ArrayList<>();





public static void main(String... args){

Scanner input = new Scanner(System.in);


//Taking customers name
System.out.print("What is the customer's Name");
String customerName = input.nextLine();


String userResponse = "Yes";

while(!userResponse.equalsIgnoreCase("no")){

//Accepting user products and saving it inside arraylist of products
System.out.println("what did the user buy: ");
products.add(input.next());

//Accepting pieces of each products bought by the user
System.out.println("How many pieces: ");
productPieces.add(input.nextInt());


//Accepting pieces of each products bought by the user
System.out.println("How much per unit: ");
productPrizePerUnit.add(input.nextDouble());


System.out.print("Enter yes to add more items or enter any key to end");
userResponse = input.next();

  }

System.out.println("What is your name: ");
String cashierName = input.nextLine();

System.out.println("How much discount will he get: ");
int discount = input.nextInt();


















	
	
}







public static String storeAndCustomerDetails(String cashierName, String customerName){
	return """
		SEMICOLON STORES
		MAIN BRANCH
		LOCATION: 312, HERBERT MACAULAY WAY, SABO YABA, LAGOS
		TEL: 09015678765
		Date: 
		Cashier:  """ + cashierName +"\nCustomer Name: " + customerName;
}


public static void calculateEachProducts(){

	for(int index = 0; index <= products.size(); index++){

		int pieces = productPieces.get(index);
		double prizePerUnit = productPrizePerUnit.get(index);
		
		double totalPrizeOfEachProductBought = pieces * prizePerUnit;

		totalPrizePerProduct.add(totalPrizeOfEachProductBought);
	}
	

}




}