import java.util.*;

public class validAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String s = sc.nextLine();

        System.out.println("Enter second string:");
        String t = sc.nextLine();

        char[] a = s.toCharArray();
        char[] b = t.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        String p = new String(a);
        String q = new String(b);

        boolean result = p.equals(q);

        System.out.println("Is Anagram: " + result);
    }
}