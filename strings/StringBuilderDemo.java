public class StringBuilderDemo {

    public static void main(String[] args) {

        // Strings in Java are immutable.
        // StringBuilder is mutable.

        StringBuilder sb = new StringBuilder();

        sb.append("H");
        sb.append("e");
        sb.append("l");
        sb.append("l");
        sb.append("o");

        System.out.println(sb);
    }
}