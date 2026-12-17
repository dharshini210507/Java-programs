class SpiralRotation {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3, 4},
            {12, 13, 14, 5},
            {11, 16, 15, 6},
            {10, 9, 8, 7}
        };

        int top = 0, bottom = 3;
        int left = 0, right = 3;

        while(top <= bottom && left <= right) {

            for(int i = left; i <= right; i++)
                System.out.print(a[top][i] + " ");
            top++;

            for(int i = top; i <= bottom; i++)
                System.out.print(a[i][right] + " ");
            right--;

            if(top <= bottom) {
                for(int i = right; i >= left; i--)
                    System.out.print(a[bottom][i] + " ");
                bottom--;
            }

            if(left <= right) {
                for(int i = bottom; i >= top; i--)
                    System.out.print(a[i][left] + " ");
                left++;
            }
        }
    }
}