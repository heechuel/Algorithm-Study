import java.util.*;
import java.io.*;

/*
   사용하는 클래스명이 Solution 이어야 하므로, 가급적 Solution.java 를 사용할 것을 권장합니다.
   이러한 상황에서도 동일하게 java Solution 명령으로 프로그램을 수행해볼 수 있습니다.
 */
class Solution
{
	public static void main(String args[]) throws Exception
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int T = Integer.parseInt(st.nextToken());
        
		for(int test_case = 1; test_case <= T; test_case++)
		{
            System.out.println("#" + test_case);
            int size = Integer.parseInt(br.readLine());
            int[][] board = new int[size][size];
            int num = 1;
            for(int col = 0; col < size; col++){
                st = new StringTokenizer(br.readLine());
             	for(int row = 0; row < size; row++){
                 	board[col][row] = Integer.parseInt(st.nextToken());
                }
            }
            
            int[][] r90 = rotate(board, size);
            int[][] r180 = rotate(r90, size);
            int[][] r270 = rotate(r180, size);
            
            for(int i = 0; i< size; i++){
             	for(int j = 0; j < size; j++)  System.out.print(r90[i][j]); System.out.print(" ");
                for(int j = 0; j < size; j++)  System.out.print(r180[i][j]); System.out.print(" ");
                for(int j = 0; j < size; j++)  System.out.print(r270[i][j]); System.out.print(" ");                
                System.out.println("");
            }
		}
	}
    
    static int[][] rotate(int[][] src, int M){
        int[][] res = new int[M][M];
        for(int i = 0; i< M; i++){
         	for(int j = 0; j < M; j++){
             	res[i][j] = src[M-1-j][i];   
            }
        }
        return res;
    }
}