
public class Demo1 {
	
	// 2 no return val... but having param
	
	static void m1(char ch) {
		System.out.println();
		for(int i=1;i<=20;i++) {
			System.out.print(ch);
		}
		
	}
	

	public static void main(String[] args) {
		
		m1('*');
		System.out.println("\nHello");
		m1('.');
		
		m1('-');
		System.out.println("\n Welcome");
		m1('#');
		

	}

}
