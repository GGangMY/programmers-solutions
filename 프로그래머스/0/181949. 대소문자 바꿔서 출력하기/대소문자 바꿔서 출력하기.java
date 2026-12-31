import java.io.*;

public class Solution {
    private static final int CASE_DIFF = 'a' - 'A';
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                sb.append((char) (ch + CASE_DIFF));
            } else if (ch >= 'a' && ch <= 'z') {
                sb.append((char) (ch - CASE_DIFF));
            } else {
                sb.append(ch);
            }
        }
        
        System.out.println(sb);
    }
}