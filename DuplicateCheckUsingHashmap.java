import java.util.HashMap;
public class DuplicateCheckUsingHashmap {


    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2}; 
        HashMap<Integer, Boolean> map = new HashMap<>();
        boolean hasDuplicate = false;

        for (int num : arr) {
            if (map.containsKey(num)) {
                hasDuplicate = true;
                break;
            } else {
                map.put(num, true);
            }
        }

        if (hasDuplicate) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}

    

