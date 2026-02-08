public class Calculator{
	public static int add( int x, int y){
		int result= x + y;
		return result;
		
	}
	
	public static int multiply( int x, int y){
		int result= x * y;
		return result;
		
	}
	
	public static int square( int x){
		int result= x * x;
		return result;
		
	}
	
	
	public static void main (String [] args){

	int a= square( add( multiply(3,4) , multiply(5,7)));
	int b= add(square(add(4,7)) , square(add(8,3)));
		
	System.out.println("1- " + a + "\n" + "2- " + b);
		
	}	
		
		
		
		
	
}