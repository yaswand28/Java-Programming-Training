public class logicaloperations {
    public static void main(String[] args) {
        int attendance = 80;
        boolean feepaid = true;
        System.out.println(attendance == 75 && feepaid );

        boolean hasId = false;
        boolean haspass = true;

        System.out.println(hasId || haspass);
        boolean isAbsent = false;
        System.out.println(!isAbsent);
    }
}
