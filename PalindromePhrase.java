import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Question11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int t = 0; t < T; t++) {
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < line.length(); i++) {
                char ch = Character.toLowerCase(line.charAt(i));
                if (Character.isLetterOrDigit(ch)) {
                    stack.push(ch);
                    queue.add(ch);
                }
            }

            boolean isPalindrome = true;
            while (!queue.isEmpty() && !stack.isEmpty()) {
                if (!stack.pop().equals(queue.remove())) {
                    isPalindrome = false;
                    break;
                }
            }

            if (isPalindrome) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
        sc.close();
    }
}
