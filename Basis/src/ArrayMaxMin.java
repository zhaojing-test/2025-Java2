public class ArrayMaxMin {
    public static void main(String[] args) {
        int[] arr = {13, 36, 48, 42, 56};
        int max = arr[0];
        int min = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
        }
        System.out.println("数组最大数："+max);
        System.out.println("数组最小数："+min);
    }
}
