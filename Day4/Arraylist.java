import java.util.ArrayList;
import java.util.List;

public class Arraylist {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(10);
        arr.add(20);
        arr.add(30);

        System.out.println(arr);

        arr.add(1, 40);
        System.out.println(arr);

        arr.remove(2);
        System.out.println(arr);

        arr.addFirst(30);
        System.out.println(arr);

        arr.addLast(100);
        System.out.println(arr);

        List<Integer> rev = arr.reversed();
        System.out.println(rev);

        arr.clear();
        System.out.println(arr);
    }
}
