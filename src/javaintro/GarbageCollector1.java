package javaintro;

public class GarbageCollector1 {
	
	@Override
	protected void finalize() throws Throwable{
		System.out.println("finalize call");
	}
	

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		GarbageCollector1 G1 = new GarbageCollector1 ();
		GarbageCollector1 G2 = new GarbageCollector1 ();
		GarbageCollector1 G3 = new GarbageCollector1 ();
		GarbageCollector1 G4 = new GarbageCollector1 ();
		
		
		G1 = null;
		G2 = null;
		
		G3=G2;
		G4=G3;
		
		new GarbageCollector1(); // anonymous object 
		
		System.gc();
		
		System.out.println("main method ended");
	}


}
