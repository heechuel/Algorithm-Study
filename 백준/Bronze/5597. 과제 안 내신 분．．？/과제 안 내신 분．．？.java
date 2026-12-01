import java.util.*;
import java.io.*;


public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		boolean[] arr = new boolean[31];
		
		
		for(int i = 0; i<28;i++){
		    int n = Integer.parseInt(br.readLine());
		    arr[n] = true; 
		}
		
		
		StringBuilder sb = new StringBuilder();
		for(int num = 1; num <=30; num++){
		    if(!arr[num]){
		      sb.append(num);
		      sb.append("\n");
		    } 
		}
		
		System.out.println(sb);
	}
}
