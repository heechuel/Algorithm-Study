import java.util.*;
import java.io.*;


public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int N = Integer.parseInt(br.readLine());
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int max = Integer.parseInt(st.nextToken());
		int min = max;
		
		while(st.hasMoreTokens()){
		    int temp = Integer.parseInt(st.nextToken());
		    
		    if(temp > max) max = temp;
		    
		    if(temp < min) min = temp;
		}
		
		System.out.println(min + " " + max);
	}
}
