public class BuscaBinaria {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int x = 40;
        int resultado = binarySearch(arr, x);
        System.out.println("Elemento encontrado no índice: " + resultado);
    }

    public static int binarySearch(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == x) return mid;
            if (arr[mid] < x) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}