import java.util.Scanner;

public class ContactTest {
	public static void main(String args[]){
		Scanner in = new Scanner(System.in);
		Contact contact1 = new Contact("Faris", "0500000000", "faris@me.com","diriyah");
		System.out.println(contact1);
		System.out.print("Enter new Email: ");
		
		if(!contact1.setEmail(in.next())){
			boolean wrong = true;
			while(wrong){
				System.out.print("Enter new Email: ");
				wrong = !contact1.setEmail(in.next());
			}
		}
		System.out.print("Enter new number: ");
		
		if(!contact1.setNumber(in.next())){
			boolean wrong = true;
			while(wrong){
				System.out.print("Enter new number: ");
				wrong = !contact1.setNumber(in.next());
			}
		}
		System.out.println(contact1);
		
	}
}
