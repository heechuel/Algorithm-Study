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
		
		for(int k = 0; k <= N;k++){
		    arr[k] = k;
		}
		
		for(int cnt = 0 ; cnt < M; cnt++){
		    st = new StringTokenizer(br.readLine());
		    int i = Integer.parseInt(st.nextToken());
		    int j = Integer.parseInt(st.nextToken());
		    int temp = arr[i];
		    arr[i] = arr[j];
		    arr[j] = temp;
		}
		StringBuilder sb = new StringBuilder();
		for(int num = 1; num <=N; num++){
		    sb.append(arr[num]);
		    if(num <N) sb.append(' ');
		}
		
		System.out.println(sb);
	}
}
