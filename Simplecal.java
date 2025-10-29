import javax.swing.*;

public class Simplecal{

    public static void main(String args[]){

        while (true) {

            String option = JOptionPane.showInputDialog(null,
            "1 for addition" + "\n" +
            "2 for substraction" + "\n" +
            "3 for multiplication" + "\n" +
            "4 for division" + "\n" +
            "5 for module"+ "\n" +
            "6 for exit");

            int op = Integer.parseInt(option);

            if (op==6) {
                System.exit(0);
            }

            String num1 =JOptionPane.showInputDialog(null, "enter your first number");
            String num2 =JOptionPane.showInputDialog(null, "enter your second number");

            double n1= Double.parseDouble(num1);
            double n2= Double.parseDouble(num2);

            double value = 0;

            if (op==1) {
                value = n1+n2;
            }
            if (op==2){
                value = n1-n2;
            }
            if (op==3){
                value = n1*n2;
            }
            if (op==4){
                value = n1/n2;
            }
            if (op==5){
                value = n1%n2;
            }
            
            JOptionPane.showMessageDialog(null,Math.round(value));
        }
    }
}