public class duplicates {
    public static void main(String[] args) {
        String s = "programming";
        int[] freq = new int[256];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }
        System.out.println("Duplicate characters and counts:");
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (freq[ch] > 1) {
                System.out.println(ch + " = " + freq[ch]);
                freq[ch] = 0;
            }
        }
    }
}

