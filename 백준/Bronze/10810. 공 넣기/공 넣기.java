import java.util.*;
import java.io.*;


public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		int[] arr = new int[N+1];
		for(int a = 0; a<N; a++){
		    arr[a] = 0;
		}
		
		for(int s = 0; s<M; s++){
		    st = new StringTokenizer(br.readLine());
		    
		    int i = Integer.parseInt(st.nextToken());
		    int j = Integer.parseInt(st.nextToken());
		    int k = Integer.parseInt(st.nextToken());
		    
		    for(;i<=j;i++){
		        arr[i] = k;
		    }
		}
		
		
		for(int t = 1; t<=N;t++){
		    System.out.print(arr[t] +" ");
		}
	}
}
