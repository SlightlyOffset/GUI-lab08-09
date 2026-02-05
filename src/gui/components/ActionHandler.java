
package gui.components;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ActionHandler implements ActionListener {
    private TextField display;
    private TellerInfoPanel infoPanel;

    public ActionHandler(TextField display) {
        this.display = display;
    }

    public ActionHandler(TellerInfoPanel infoPanel, TellerButtonsPanel buttonsPanel) {
        this.infoPanel = infoPanel;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        switch (command) {
            case "C" -> display.setText("");
            case "=" -> {
                String expression = display.getText();
                expression = expression.replaceAll("x", "*");
                expression = expression.replaceAll("/", "/");
                try {
                    double result = eval(expression);
                    display.setText(String.valueOf(result));
                } catch (Exception ex) {
                    display.setText("Error");
                }
            }
            case "+", "-", "x", "/" -> display.setText(display.getText() + " " + command + " ");
            default -> display.setText(display.getText() + command);
        }
    }

    private double eval(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        if (tokens.length == 0) return 0;

        java.util.List<Double> numbers = new java.util.ArrayList<>();
        java.util.List<String> operators = new java.util.ArrayList<>();

        for (int i = 0; i < tokens.length; i++) {
            if (i % 2 == 0) {
                numbers.add(Double.parseDouble(tokens[i]));
            } else {
                operators.add(tokens[i]);
            }
        }

        int i = 0;
        while (i < operators.size()) {
            String op = operators.get(i);
            if (op.equals("*") || op.equals("x") || op.equals("/")) {
                double val1 = numbers.get(i);
                double val2 = numbers.get(i + 1);
                double res;

                if (op.equals("/")) {
                    if (val2 == 0) throw new ArithmeticException("Div by zero");
                    res = val1 / val2;
                } else {
                    res = val1 * val2;
                }

                numbers.set(i, res);
                numbers.remove(i + 1);
                operators.remove(i);
            } else {
                i++;
            }
        }

        double result = numbers.get(0);
        for (int j = 0; j < operators.size(); j++) {
            String op = operators.get(j);
            double val = numbers.get(j + 1);
            if (op.equals("+")) {
                result += val;
            } else if (op.equals("-")) {
                result -= val;
            }
        }

        return result;
    }
}
