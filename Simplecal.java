import javax.swing.*;

public class Simplecal {

    public static void main(String args[]) {
        while (true) {
            String option = JOptionPane.showInputDialog(null,
                    "1 for addition" + "\n" +
                            "2 for subtraction" + "\n" +
                            "3 for multiplication" + "\n" +
                            "4 for division" + "\n" +
                            "5 for modulo" + "\n" +
                            "6 to exit" + "\n" +
                            "7 for circle area",
                    "Simple Calculator",
                    JOptionPane.QUESTION_MESSAGE);

            if (option == null) {
                int confirm = JOptionPane.showConfirmDialog(null, "Exit calculator?", "Confirm",
                        JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION)
                    System.exit(0);
                else
                    continue;
            }

            int op;
            try {
                op = Integer.parseInt(option.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid menu number (1-7).");
                continue;
            }

            if (op == 6)
                System.exit(0);

            Double result = null;

            if (op == 7) {
                // Circle area: prompt for radius only
                String radiusStr = JOptionPane.showInputDialog(null, "Enter the radius of the circle:");
                if (radiusStr == null)
                    continue;
                double r;
                try {
                    r = Double.parseDouble(radiusStr.trim());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid radius. Please enter a numeric value.");
                    continue;
                }
                if (r < 0) {
                    JOptionPane.showMessageDialog(null, "Radius cannot be negative.");
                    continue;
                }
                result = circleArea(r);
                JOptionPane.showMessageDialog(null, formatResult(result));
                continue;
            }

            // For binary operations ask for two numbers
            String num1 = JOptionPane.showInputDialog(null, "Enter your first number:");
            if (num1 == null)
                continue;
            String num2 = JOptionPane.showInputDialog(null, "Enter your second number:");
            if (num2 == null)
                continue;

            double n1, n2;
            try {
                n1 = Double.parseDouble(num1.trim());
                n2 = Double.parseDouble(num2.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Invalid number format. Please try again.");
                continue;
            }

            switch (op) {
                case 1:
                    result = add(n1, n2);
                    break;
                case 2:
                    result = subtract(n1, n2);
                    break;
                case 3:
                    result = multiply(n1, n2);
                    break;
                case 4:
                    if (n2 == 0) {
                        JOptionPane.showMessageDialog(null, "Cannot divide by zero.");
                        continue;
                    }
                    result = divide(n1, n2);
                    break;
                case 5:
                    if (n2 == 0) {
                        JOptionPane.showMessageDialog(null, "Cannot modulo by zero.");
                        continue;
                    }
                    result = modulo(n1, n2);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Unknown option. Please select 1-7.");
                    continue;
            }

            JOptionPane.showMessageDialog(null, formatResult(result));
        }
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        return a / b;
    }

    public static double modulo(double a, double b) {
        return a % b;
    }

    public static double circleArea(double r) {
        return Math.PI * r * r;
    }

    private static String formatResult(double v) {
        // If the result is an integer value, show without decimal point.
        if (Math.abs(v - Math.round(v)) < 1e-9) {
            return "Result: " + Math.round(v);
        }
        // Otherwise show up to 6 decimal places and trim trailing zeros.
        String s = String.format("Result: %.6f", v);
        // remove trailing zeros after decimal point
        s = s.replaceAll("(\\.\\d*?)0+$", "$1");
        // if decimal point is left at the end, remove it
        s = s.replaceAll("\\.$", "");
        return s;
    }
}
