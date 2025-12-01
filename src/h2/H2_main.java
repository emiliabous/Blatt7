package h2;
import java.util.Arrays;
public class H2_main {
	public static void main (String [] args) {
		int[] a= {2,7,1,9}; 
		int[] b= {2,7,1,9}; 
		int start= 2; 
		int end= 2; 
		
		int[] c=change(a,b,start,end);
		System.out.print("Rückgabe von change: " + Arrays.toString(c)); 
	}
	
	static public int[] change(int[] a, int[] b, int start, int end) {
		if (end>start && Arrays.compare(a, b)!=0) {
			int[] c=a;
			return c; 
		}
		if (end>start && Arrays.compare(a, b)==0) {
			for (int i=0; i<a.length-i; i++) {
				for (int j=0; j<a.length-1-i; j++) {
				if (a[j] > a[j+1]) {
					int t=a[j]; 
					a[j]= a[j+1]; 
					a[j+1]=t; 
					}
				}
			}
		int[] c= new int[end-start]; 
		for (int i=0; i<c.length; i++) {
			c[i]=a[start+i]; 
		}
		return c; 
		}
		int[] c= {}; 
		return c; 
	}
}
