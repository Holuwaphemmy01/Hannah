import java.util.Scanner;
import java.util.ArrayList;
public class Checkout{
public static void main(String... args){

Scanner input = new Scanner(System.in);

//Declare Arraylist for products
ArrayList<String> products = new ArrayList<>();

//Declare array list for pieces of each product
ArrayList<Integer> productPieces = new ArrayList<>();
 
//Declare ArrayList for productPrizePerUnit
ArrayList<Double> productPrizePerUnit = new ArrayList<>();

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







}