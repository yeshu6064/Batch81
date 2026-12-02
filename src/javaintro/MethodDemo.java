package javaintro;

public class MethodDemo {
	
	
	static void  Method1() {
		System.out.println("static method 1");
	}
	
	
	static void Method2() {
		System.out.println("static method 2");
		
	}
	
	void Method3() {
		
		System.out.println("Instance method 1");
	}
	
	void Method4() {
		System.out.println("Instance method 2");
	}

     public static void main(String[] args) {
    	 
    	 MethodDemo obj = new MethodDemo();
    	
		Method1();
		Method2();
		obj.Method3();
 		obj.Method4();
		

	}

}
