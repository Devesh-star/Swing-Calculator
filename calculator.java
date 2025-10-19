import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Stack;

public class calculator extends JFrame {
    private final JTextField display;
    private StringBuilder expression = new StringBuilder();
    private boolean startNewNumber = true;

    public calculator() {
        setTitle("Gradient Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 520);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ===== Background gradient panel =====
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(102, 126, 234),
                        getWidth(), getHeight(), new Color(118, 75, 162)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BorderLayout(15, 15));
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // ===== Display =====
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBackground(new Color(30, 30, 46));
        displayPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        display = new JTextField("0");
        display.setEditable(false);
        display.setBackground(new Color(45, 45, 68));
        display.setForeground(Color.WHITE);
        display.setFont(new Font("Segoe UI", Font.BOLD, 36));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        displayPanel.add(display, BorderLayout.CENTER);
        backgroundPanel.add(displayPanel, BorderLayout.NORTH);

        // ===== Buttons =====
        String[] buttons = {
            "C", "←", "/", "*",
            "7", "8", "9", "-",
            "4", "5", "6", "+",
            "1", "2", "3", "=",
            "0", "."
        };

        // Adjusted grid layout to fit all buttons neatly
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 12, 12));
        buttonPanel.setBackground(new Color(30, 30, 46));

        for (String b : buttons) {
            JButton btn = new JButton(b);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 22));
            btn.setFocusPainted(false);
            btn.setForeground(Color.WHITE);
            btn.setBorderPainted(false);
            btn.setOpaque(true);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            // ===== Colors =====
            if (b.matches("[0-9\\.]")) btn.setBackground(new Color(61, 61, 92));
            else if (b.equals("C")) btn.setBackground(new Color(238, 90, 111));
            else if (b.equals("=")) btn.setBackground(new Color(0, 210, 255));
            else btn.setBackground(new Color(255, 159, 67));

            // ===== Hover effect =====
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(btn.getBackground().brighter());
                }

                public void mouseExited(MouseEvent e) {
                    if (b.matches("[0-9\\.]")) btn.setBackground(new Color(61, 61, 92));
                    else if (b.equals("C")) btn.setBackground(new Color(238, 90, 111));
                    else if (b.equals("=")) btn.setBackground(new Color(0, 210, 255));
                    else btn.setBackground(new Color(255, 159, 67));
                }
            });

            btn.addActionListener(this::onButtonClick);
            buttonPanel.add(btn);
        }

        backgroundPanel.add(buttonPanel, BorderLayout.CENTER);
        add(backgroundPanel);
        setVisible(true);
    }

    // ===== Logic =====
    private void onButtonClick(ActionEvent e) {
        String cmd = ((JButton) e.getSource()).getText();

        if ("0123456789".contains(cmd) || cmd.equals(".")) {
            appendToExpression(cmd);
        } else if ("+-*/".contains(cmd)) {
            appendOperator(cmd);
        } else if (cmd.equals("C")) {
            clearAll();
        } else if (cmd.equals("←")) {
            backspace();
        } else if (cmd.equals("=")) {
            calculateResult();
        }
    }

    private void appendToExpression(String s) {
        if (startNewNumber) {
            expression = new StringBuilder();
            startNewNumber = false;
        }
        expression.append(s);
        display.setText(expression.toString());
    }

    private void appendOperator(String op) {
        if (expression.length() == 0) return;
        char last = expression.charAt(expression.length() - 1);
        if ("+-*/".indexOf(last) >= 0)
            expression.setCharAt(expression.length() - 1, op.charAt(0));
        else
            expression.append(op);
        display.setText(expression.toString());
    }

    private void clearAll() {
        expression = new StringBuilder();
        display.setText("0");
        startNewNumber = true;
    }

    private void backspace() {
        if (expression.length() > 0) {
            expression.deleteCharAt(expression.length() - 1);
            display.setText(expression.length() == 0 ? "0" : expression.toString());
        }
    }

    private void calculateResult() {
        if (expression.length() == 0) return;
        String expr = expression.toString();

        try {
            double result = evaluate(expr);
            if (Double.isInfinite(result) || Double.isNaN(result)) {
                display.setText("Error");
            } else {
                String resultStr = (result == (long) result) ?
                        String.valueOf((long) result) : String.valueOf(result);
                display.setText(resultStr);
                expression = new StringBuilder(resultStr);
            }
            startNewNumber = true;
        } catch (Exception ex) {
            display.setText("Error");
            expression = new StringBuilder();
            startNewNumber = true;
        }
    }

    // ===== Simple arithmetic parser =====
    private double evaluate(String expr) {
        Stack<Double> numbers = new Stack<>();
        Stack<Character> ops = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    sb.append(expr.charAt(i++));
                }
                i--;
                numbers.push(Double.parseDouble(sb.toString()));
            } else if ("+-*/".indexOf(c) >= 0) {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(c))
                    numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()));
                ops.push(c);
            }
        }

        while (!ops.isEmpty())
            numbers.push(applyOp(ops.pop(), numbers.pop(), numbers.pop()));

        return numbers.pop();
    }

    private int precedence(char op) {
        return (op == '+' || op == '-') ? 1 : 2;
    }

    private double applyOp(char op, double b, double a) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> (b == 0) ? Double.NaN : a / b;
            default -> 0;
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(calculator::new);
    }
}
