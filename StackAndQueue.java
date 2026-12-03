import java.util.*;

public class StackAndQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int T = sc.nextInt();
            sc.nextLine(); // Consume the newline character
            
            for (int t = 0; t < T; t++) {
                String line = sc.nextLine();
                Stack<Character> stack = new Stack<>();
                Queue<Character> queue = new LinkedList<>();
                
                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);
                    
                    if (Character.isLetter(ch)) {
                        stack.push(ch);
                    } else if (ch == '*') {
                        if (!stack.isEmpty()) {
                            queue.add(stack.pop());
                        }
                    }
                }
                
                System.out.println(stack + " " + queue);
            }
        }
        sc.close();
    }
}
