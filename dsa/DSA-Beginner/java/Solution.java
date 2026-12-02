public class Solution {



    // Bai 1 tính tổng các phần tử trong mảng
    public static long SumArray(int[] a){
        long sum = 0;
        
        for(int i = 0; i < a.length; i++){
            sum += a[i];    
        }
        
        return sum;
    }

    //Bài 2 Tìm phần tử lơn nhất
    public static int MaxElement(int[] a){
        int max = a[0];
        for(int i = 1; i< a.length; i++){
            if(a[i] > max){
                max = a[i];
            }
        }
    
        return max;
    }

    // Bài 3 tìm phần tử nhỏ nhất 

    public static void main(String[] args){

        System.out.println("Bài 1 tổng của array");
        System.out.println("Tổng của mảng là : " + SumArray(new int[]{1, 2, 3, 4}));

        System.out.println("Bài 2 tìm phấn tử lớn nhất trong mảng");
        System.out.println("phần tử lớn nhất trong mảng là : " + MaxElement(new int[]{3, 7, 2, 4, 9}));
    }
}