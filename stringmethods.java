public class stringmethods {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("java programming");
        sb.append(" language");
        System.out.println(sb);
        sb.insert(0, "Its ");
        System.out.println(sb);
        sb.replace(4, 8, "Java");
        System.out.println(sb);
        sb.delete(0, 3);
        System.out.println(sb);
        sb.deleteCharAt(12);
        System.out.println(sb);
        sb.setCharAt(6,'P');
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
    }
}