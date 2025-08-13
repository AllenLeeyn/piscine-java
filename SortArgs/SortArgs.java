import java.util.ArrayList;

public class SortArgs {
    public static void sort(String[] args) {
        if (args == null || args.length ==0) {
            System.out.println("Error");
            return ;
        }

        ArrayList<Integer> nums = new ArrayList<>();
        for (String n: args) {
            try {
                nums.add(Integer.parseInt(n));

            } catch (NumberFormatException e) {
                System.out.println("Error");
                return ;
            }
        }

        nums.sort(null);
        String result = String.valueOf(nums.get(0));
        for (int i = 1; i < nums.size(); i++) {
            result += " " + String.valueOf(nums.get(i));
        }
        System.out.print(result+"\n");
    }
}
