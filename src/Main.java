public class Main {

// Bài tập 3
    public static int sumEven(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i += 2) {
            sum += i;
        }
        return sum;
    }
// Bài tập 4
    public static int countWords(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0;
        }

        String[] words = str.trim().split("\\s+");
        return words.length;
    }

    static void main(String[] args) {

        // kết quả của bài tập 3
        System.out.println(sumEven(10)); // 30
        System.out.println(sumEven(5)); // 6
        // kết quả của bài tập 4
        System.out.println(countWords("       ")); //0
        System.out.println(countWords("  Xin    chào các bạn")); // 4
        System.out.println(countWords("Hello World")); // 2
    }


}