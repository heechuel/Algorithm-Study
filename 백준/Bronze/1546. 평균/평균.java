import java.util.*;
import java.io.*;


public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int[] arr = new int[N];
		
		st = new StringTokenizer(br.readLine());
		int max = 0;
		
		for(int i = 0; i<N;i++){
		    arr[i] = Integer.parseInt(st.nextToken());
		    max = Math.max(max, arr[i]);
		}
		
		double sum = 0;
		for(int j = 0; j < N;j++){
		    sum += ((double)arr[j]/max*100);
		}
		
		
		
		System.out.println(sum/N);
	}
}
