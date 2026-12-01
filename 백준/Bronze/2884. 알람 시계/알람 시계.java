import java.util.*;
import java.io.*;


public class Main
{
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int H = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		if(M >= 45){
		    M -= 45;
		}else if( H <= 0){
		    H += 24 - 1;
		    M += 60 - 45;
		}else{
		    H -= 1;
		    M += 60 - 45;
		}
		
		System.out.println(H + " " + M);
	}
}
