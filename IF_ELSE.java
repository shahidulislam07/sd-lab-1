public class IF_ELSE{
	public static void main(String[] args){
		String country = "AMERICA";

		if(country == "AMERICA"){
			System.out.println("user is from America");
		} else if(country == "UK"){
			System.out.println("user is from the UK");
		} else {
			System.out.println("user is from Unknown country");
		}

		int time = 18;

		String message = (time >= 18) ? "Good Evening" : "Good Morning";

		System.out.println(message);	
	}
}
