import java.util.*;
import java.io.*;


public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int X = Integer.parseInt(br.readLine());
		int N = Integer.parseInt(br.readLine());
		long sum = 0;
		
		
		for(int i = 0; i<N;i++){
		    StringTokenizer st = new StringTokenizer(br.readLine());
		    long price = Long.parseLong(st.nextToken());
		    long num = Long.parseLong(st.nextToken());
		    sum += (price * num);
		}
		
		
		if(X == sum) System.out.println("Yes");
		else System.out.println("No");
	}
}
