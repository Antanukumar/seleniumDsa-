import java.util.*;

public class suffle {
    public static void main(String[] args) {

        String str[] = { "apple", "Cherry", "Stobeery", "Chiku" };

        List<String> List = Arrays.asList(str);

        Collections.shuffle(List);

        System.out.println(List);

    }

}
