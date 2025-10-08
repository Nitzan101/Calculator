import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener{

    JFrame frame; //A frame that can be shown on screen.
    JTextField textField; //A field that the user can type in.
    JButton[] numberButtons = new JButton[10];
    JButton[] functionButtons = new JButton[11];
    JButton addButton, subButton, mulButton, divButton, powButton, facButton;
    JButton decButton, equalButton, delButton, clrButton, negButton;
    JPanel panel; //A panel shown on the frame.

    Font myFont = new Font("Ink Free",Font.BOLD,36);

    double num1 = 0, num2 = 0, result = 0;
    char operator;

    Calculator(){
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Option to close the frame window.
        frame.setSize(510,660);
        frame.setLayout(null);

        textField = new JTextField();
        textField.setBounds(50, 25, 300, 50);
        textField.setFont(myFont);
        textField.setEditable(false);

        addButton = new JButton("+"); //Set what written on the buttons.
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equalButton = new JButton("=");
        delButton = new JButton("Delete");
        clrButton = new JButton("Clear");
        negButton = new JButton("(-)");
        powButton = new JButton("^");
        facButton = new JButton("!");

        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equalButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = negButton;
        functionButtons[9] = powButton;
        functionButtons[10] = facButton;

        for (int i = 0; i < 11; i++){ //Array with the function buttons.
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
        }

        negButton.setFont(new Font("Ink Free",Font.BOLD, 30));


        for (int i = 0; i < 10; i++){ //Array with the number buttons.
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
        }

        delButton.setBounds(80, 530, 170, 60); //Set a place on the screen for the button.
        clrButton.setBounds(260, 530, 170, 60);

        panel = new JPanel();
        panel.setBounds(50, 100, 400, 400);
        panel.setLayout(new GridLayout(4, 5, 10, 10));

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        panel.add(subButton);
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(mulButton);
        panel.add(divButton);
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(powButton);
        panel.add(facButton);
        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(negButton);
        panel.add(equalButton);

        frame.add(panel);
        frame.add(delButton); //Adding the button to be shown on the screen.
        frame.add(clrButton);
        frame.add(textField);
        frame.setVisible(true);
    }

    public static void main(String[] args){
        Calculator calculator = new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (textField.getText().equals("Undefined"))
            textField.setText("");

        for (int i = 0; i < 10; i++){
            if (e.getSource() == numberButtons[i]){
                textField.setText(textField.getText().concat(String.valueOf(i)));
            }
        }

        if (e.getSource() == decButton){
            if (!textField.getText().contains("."))
                textField.setText(textField.getText().concat("."));
        }

        else if (e.getSource() == addButton){
            num1 = Double.parseDouble(textField.getText());
            operator = '+';
            textField.setText("");
        }

        else if (e.getSource() == subButton){
            num1 = Double.parseDouble(textField.getText());
            operator = '-';
            textField.setText("");
        }

        else if (e.getSource() == mulButton){
            num1 = Double.parseDouble(textField.getText());
            operator = '*';
            textField.setText("");
        }

        else if (e.getSource() == divButton){
            num1 = Double.parseDouble(textField.getText());
            operator = '/';
            textField.setText("");
        }

        else if (e.getSource() == equalButton){
            num2 = Double.parseDouble(textField.getText());
            switch (operator){
                case '+': result = num1 + num2;
                break;
                case '-': result = num1 - num2;
                break;
                case '*': result = num1 * num2;
                break;
                case '/': result = num1 / num2;
                break;
                case '^': result = Math.pow(num1, num2);
                break;
                default: result = num2;
                break;
            }
            textField.setText(String.valueOf(result));
            num1 = result;
            operator = '\0';
            fix();
        }

        else if (e.getSource() == delButton){
            if(!textField.getText().isEmpty()){
                String text = textField.getText();
                textField.setText(text.substring(0, text.length()-1));
            }
        }

        else if (e.getSource() == clrButton){
            textField.setText("");
            num1 = 0;
            operator = '\0';
        }

        else if (e.getSource() == negButton){
            Double temp = Double.parseDouble(textField.getText());
            temp *= -1;
            textField.setText(String.valueOf(temp));
        }

        else if (e.getSource() == powButton){
            num1 = Double.parseDouble(textField.getText());
            operator = '^';
        }

        else if (e.getSource() == facButton){
            Double temp = Double.parseDouble(textField.getText());
            if (temp < 0) {
                textField.setText("Undefined");
            }

            else if (temp == 0)
                textField.setText("0");
            
            else {
                for (int i = 1; i < temp; i++) {
                    temp = temp * i;
                }
                textField.setText(String.valueOf(temp));
            }
        }

    }

    private void fix(){
        String text = textField.getText();
        while (text.contains(".") && (text.charAt(text.length()-1) == '0' || text.charAt(text.length()-1) == '.'))
            text = text.substring(0, text.length()-1);
    }

}
