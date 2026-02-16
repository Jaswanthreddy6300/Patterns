package Singleton_Pattern;

public class Singleton_Logger {
	private Singleton_Logger() {
		
	}
	private static Singleton_Logger instance=null;
//	public static Singleton_Logger instanceCreation() {
//		if(instance == null) {
//			instance=new Singleton_Logger();
//		}
//		return instance;
//	}
	
	// double locking
	 public static Singleton_Logger instanceCreation() {
	        if (instance == null) {                     // First check
	            synchronized (Singleton_Logger.class) {  // Lock on class object
	                if (instance == null) {             // Second check
	                    instance = new Singleton_Logger();
	                }
	            }
	        }
			return instance;
			}
	public void logger(String message) {
		System.out.println(message);
	}
}
