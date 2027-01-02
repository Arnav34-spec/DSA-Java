package Arrays;
//    Rotate Image
public class Video15 {
//    BRUTE
    public void rotate(int[][] matrix){ // TC -> O(N*N), SC -> O(N*N)
        int[][] answer = new int[matrix.length][matrix[0].length] ;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                answer[j][matrix.length-i-1] = matrix[i][j] ;
            }
        }
    }
//    OPTIMAL (Calculate Transpose)
    public void rotate1(int[][] matrix){ // TC -> O(N*N), SC -> O(1)
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i+1; j < matrix[i].length; j++) {
                int temp = matrix[i][j] ;
                matrix[i][j] = matrix[j][i] ;
                matrix[j][i] = temp ;
            }
        }
//        reverse each row now
        for (int i = 0; i < matrix.length; i++) {
            int start = 0 ;
            int end = matrix[i].length-1 ;
            while (start <= end){
                int temp = matrix[i][start] ;
                matrix[i][start] = matrix[i][end] ;
                matrix[i][end] = temp ;
                start++ ;
                end-- ;
            }
        }
    }
}
