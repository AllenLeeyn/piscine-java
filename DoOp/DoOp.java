package DoOp;

public class DoOp {
    public static String operate(String[] args) {
        if (args == null || args.length < 3) {
            return "Error";
        }

        int a = 0;
        int b = 0;
        try{
            a = Integer.parseInt(args[0]);
            b = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            return "Error";
        }

        switch (args[1]) {
        case "+":
            return String.valueOf(a+b);
        case "-":
            return String.valueOf(a-b);
        case "*":
            return String.valueOf(a*b);
        case "/":
            if (b == 0) {
                return "Error";
            }
            return String.valueOf(a/b);
        case "%":
            if (b == 0) {
                return "Error";
            }
            return String.valueOf(a%b);
        default:
            return "Error";
        }
    }
}
