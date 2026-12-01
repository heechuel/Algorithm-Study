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
		
		for(int cnt = 1; cnt<=N;cnt++){
		    arr[cnt] = cnt;
		}
		
		
		for(int s = 0; s<M;s++){
		    st = new StringTokenizer(br.readLine());
		    int i = Integer.parseInt(st.nextToken());
		    int j = Integer.parseInt(st.nextToken());
		    
		    for(int n = 0; n < (j-i+1)/2; n++){
		        int temp = arr[i+n];
		        arr[i+n] = arr[j-n];
		        arr[j-n] = temp;
		    }
		}
		
		
		StringBuilder sb = new StringBuilder();
		for(int num = 1; num <=N; num++){
		    sb.append(arr[num]);
		    if(num < N) sb.append(' ');
		}
		
		System.out.println(sb);
	}
}
