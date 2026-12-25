import java.util.Scanner;

class MatrixBase {
    protected int[][] a;

    public MatrixBase(int[][] inputMatrix) {
        this.a = inputMatrix;
    }
}

public class MatrixMaxOfColumnMinima extends MatrixBase {

    public MatrixMaxOfColumnMinima(int[][] inputMatrix) {
        super(inputMatrix);
    }

    public int findMaxOfColumnMinima() {
        int n = a.length;
        int[] columnMinima = new int[n];

        for (int j = 0; j < n; j++) {
            int min = a[0][j];
            for (int i = 1; i < n; i++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                }
            }
            columnMinima[j] = min;
            System.out.println((j + 1) + "-ე სვეტის მინიმუმია: " + min);
        }

        int maxOfMinima = columnMinima[0];
        for (int j = 1; j < n; j++) {
            if (columnMinima[j] > maxOfMinima) {
                maxOfMinima = columnMinima[j];
            }
        }
        return maxOfMinima;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrixData = new int[7][7];

        System.out.println("შემოიტანეთ 7x7 მატრიცის ელემენტები (49 რიცხვი):");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrixData[i][j] = sc.nextInt();
            }
        }

        MatrixMaxOfColumnMinima myMatrix = new MatrixMaxOfColumnMinima(matrixData);
        int result = myMatrix.findMaxOfColumnMinima();

        System.out.println("\nსვეტების მინიმუმებს შორის უდიდესია: " + result);
    }
}