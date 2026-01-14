package Utils;

public class WaitHelper {

	 public static void waitForSeconds(int sec) {
	        try {
	            Thread.sleep(sec * 1000L);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }
	}
