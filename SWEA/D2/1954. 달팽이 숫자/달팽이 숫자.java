/////////////////////////////////////////////////////////////////////////////////////////////
// 기본 제공코드는 임의 수정해도 관계 없습니다. 단, 입출력 포맷 주의
// 아래 표준 입출력 예제 필요시 참고하세요.
// 표준 입력 예제
// int a;
// double b;
// char g;
// String var;
// long AB;
// a = sc.nextInt();                           // int 변수 1개 입력받는 예제
// b = sc.nextDouble();                        // double 변수 1개 입력받는 예제
// g = sc.nextByte();                          // char 변수 1개 입력받는 예제
// var = sc.next();                            // 문자열 1개 입력받는 예제
// AB = sc.nextLong();                         // long 변수 1개 입력받는 예제
/////////////////////////////////////////////////////////////////////////////////////////////
// 표준 출력 예제
// int a = 0;                            
// double b = 1.0;               
// char g = 'b';
// String var = "ABCDEFG";
// long AB = 12345678901234567L;
//System.out.println(a);                       // int 변수 1개 출력하는 예제
//System.out.println(b); 		       						 // double 변수 1개 출력하는 예제
//System.out.println(g);		       						 // char 변수 1개 출력하는 예제
//System.out.println(var);		       				   // 문자열 1개 출력하는 예제
//System.out.println(AB);		       				     // long 변수 1개 출력하는 예제
/////////////////////////////////////////////////////////////////////////////////////////////
import java.util.*;
import java.io.*;

/*
   사용하는 클래스명이 Solution 이어야 하므로, 가급적 Solution.java 를 사용할 것을 권장합니다.
   이러한 상황에서도 동일하게 java Solution 명령으로 프로그램을 수행해볼 수 있습니다.
 */
class Solution
{
    static int[] dr = {0, 1 , 0, -1};
    static int[] dc = {1, 0 , -1, 0};
    
	public static void main(String args[]) throws Exception
	{
	
		//System.setIn(new FileInputStream("res/input.txt"));

		//Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
        int T;
		T=Integer.parseInt(st.nextToken());

		for(int test_case = 1; test_case <= T; test_case++)
		{
            System.out.println("#" + test_case);
            int num = Integer.parseInt(br.readLine());
            int r = 0, c = 0, d =0;
            int[][] map = new int[num][num];
            
            for(int i = 1; i <= num * num; i++){
            	map[r][c] = i;
                int nr = r + dr[d];
                int nc = c + dc[d];
                if( nr < 0 || nr >= num || nc < 0 || nc >=num || map[nr][nc] != 0){
                    d = (d + 1 ) % 4;
                    nr = r + dr[d];
                    nc = c + dc[d];
                }
                r = nr;
                c = nc;
            }
            
            for(int s = 0; s<num; s++){
             	for(int t = 0; t<num;t++){
                 	System.out.print(map[s][t] + " ");   
                }
                System.out.println("");
            }
		}
	}
}