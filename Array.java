import java.util.*;

public class Array {
    /*
     * //creation of array
     * int marks[]=new int[50];
     * int numbers[]={2,4,6};
     */

    // input &output
    /*
     * int marks[] = new int[100];
     * Scanner sc = new Scanner(System.in);
     * marks[0] = sc.nextInt();
     * marks[1] = sc.nextInt();
     * marks[2] = sc.nextInt();
     * System.out.println("phy:" + marks[0] +" " + "maths:" + marks[1] + "phy:" +
     * marks[2]);
     * marks[2]=46;
     * System.out.println("phy:" + marks[0] +" " + "maths:" + marks[1] + "phy:" +
     * marks[2]);
     * System.out.println("length of array="+marks.length);
     */

    // passing array as argument
    public static void update(int marks[]) {
        for (int i = 0; i <= marks.length; i++) {
            marks[i] = marks[i] + 1;
        }

    }

    public static void main(String args[]) {
        int marks[] = { 13, 25, 36 };
        update(marks);

        // print our marks
        for (int i = 0; i <= marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
        System.out.println();
    }
}