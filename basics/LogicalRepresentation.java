public class LogicalRepresentation {

    public static void main(String[] args) {

        int a = 4;

        System.out.println(a++);   // Post-increment: use the value first, then increment
        System.out.println(++a);   // Pre-increment: increment first, then use the value

        int b = --a;               // Pre-decrement: decrement first, then assign
        System.out.println(b);

        int c = b++;               // Post-increment: assign first, then increment b
        System.out.println(c);

        System.out.println(b);     // To see the updated value of b

        System.out.println(a/b);
        System.out.println(a%b);
    }
}