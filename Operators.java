public class Operators{
	public static void main(String args[]){
		int a = 20;
		int b = 4;

		System.out.println(a/b);

		double c = 20d;
		double d = 4d;

		System.out.println(c/d);

		int age = 18;

		System.out.println(age >= 18);

		boolean isLoggedin = true;
		boolean isAdmin = false;

		System.out.println("User is a customer " + (isLoggedin && !isAdmin));
		System.out.println("User is a admin " + (isLoggedin && isAdmin));

		int result = (4 + 2) * 2;
		System.out.println(result);
	}
}
