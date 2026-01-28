import java.util.regex.Pattern;

public class Contact {
	private String name;
	private String number;
	private String email;
	private String address;
	private static int count;
	
	public Contact(String name, String number, String email, String address){
		this.name =name;
		this.number =number;
		this.email =email;
		this.address =address;
		count++;
	}
	
	public boolean setEmail(String email){
		
		if(Pattern.matches("[a-zA-Z]+@[a-zA-Z]+.[a-zA-Z]+",email)){
			this.email = email;
			return true;
		}
		else{
			System.out.println("wrong email!");
			return false;
		}
		
//		int atInd = 0, dotInd = 0;
//		int atUse = 0, dotUse =0;
//		for(int i=0;i<email.length();i++){
//			if(email.charAt(i) == '@'){
//				atInd = i;
//				atUse++;
//			}
//			if(email.charAt(i) == '.'){
//				dotInd = i;
//				dotUse++;
//			}
//		}
//		if((atInd<dotInd) && (atInd != (dotInd+1)) && (atUse ==1) && (dotUse ==1)){
//			this.email = email;
//			return true;
//		}
//		else{
//			System.err.println("wrong email try again!");
//			return false;
//		}
	}
	
	public boolean setNumber(String number){
		boolean isDone =false;
		if(number.length() == 10){
			boolean isDigits = true;
			for(int i =0; i< number.length(); i++){
				if(!Character.isDigit(number.charAt(i))){
					isDigits = false;
					break;
				}
			}
			if(isDigits){
				if(number.substring(0, 2).equalsIgnoreCase("05")){
					this.number = number;
					isDone = true;
				}
				else{
					System.out.println("Number Doesn't Start With '05' ");
				}
			}
			else{
				System.out.println("Number have not digits chars!");
			}
		}
		else{
			System.out.println("Number is not of 10 digits!");
		}
		return isDone;
	}
	
	public String toString(){
		return name +" | "+number+" | "+email +" | "+address;
	}
	
}
