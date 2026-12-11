public class Main {
  public static void main(String[] args) {
    // Create a matrix of integers with four rows and six columns.
    int[][] matrix = new int[4][6];

    // Using two nested loops, fill the matrix by assigning each element a value equal to the product
    // of the row number and the column number.
    for(int i=0;i<matrix.length;i++){
      for(int j=0;j<matrix[i].length;j++){
          int calc=(i+1)*(j+1);
          matrix[i][j]=calc;
      }
    }

    // Print the matrix row by row.
    for(int[] row:matrix){
      for(int number:row) {
        System.out.print(number+" ");
      }
      System.out.println();
    }
  }
}