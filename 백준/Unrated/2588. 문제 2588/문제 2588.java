import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int A = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int B = Integer.parseInt(st.nextToken());
        
        int firstNum = B / 100;
        int secondNum = (B % 100) / 10;
        int thirdNum = B % 10;
        
        
        System.out.println( A * thirdNum);
        System.out.println( A * secondNum);
        System.out.println( A * firstNum);
        System.out.println( A * B);
        
    }
}