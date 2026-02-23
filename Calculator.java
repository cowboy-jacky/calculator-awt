// JDK 1.0 code-style

import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.BorderLayout;
import java.awt.Button;

import java.awt.Color;
import java.awt.Event;
import java.awt.Font;

class Calculator extends Frame {

    private double firstNum = 0;
    private double secondNum = 0;
    private char operator;

    Calculator() {
        
        this.resize(320, 400);

        Label screenLbl = new Label("");
        screenLbl.setFont(new Font("Monospaced", Font.BOLD, 50));
        screenLbl.setBackground(Color.YELLOW);
        screenLbl.setAlignment(Label.RIGHT);

        Panel screenPanel = new Panel();
        screenPanel.setLayout(new BorderLayout());
        screenPanel.add(screenLbl);

        Button buttonOne = new Button("1") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "1");
                return true;
                
            }
        };
        Button buttonTwo = new Button("2") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "2");
                return true;
                
            }
        };
        Button buttonThree = new Button("3") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "3");
                return true;
                
            }
        };
        Button buttonFour = new Button("4") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "4");
                return true;
                
            }
        };
        Button buttonFive = new Button("5") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "5");
                return true;
                
            }
        };
        Button buttonSix = new Button("6") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "6");
                return true;
                
            }
        };
        Button buttonSeven = new Button("7") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "7");
                return true;
                
            }
        };
        Button buttonEight = new Button("8") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "8");
                return true;
                
            }
        };
        Button buttonNine = new Button("9") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "9");
                return true;
                
            }
        };
        Button buttonZero = new Button("0") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText(screenLbl.getText() + "0");
                return true;
                
            }
        };
        Button buttonCancel = new Button("C") {
            @Override
            public boolean action(Event e, Object arg) {
                screenLbl.setText("");
                firstNum = 0;
                secondNum = 0;
                return true;
                
            }
        };

        Button buttonDivide = new Button("/") {
            @Override
            public boolean action(Event e, Object arg) {
                firstNum = Double.valueOf(screenLbl.getText());
                secondNum = 0;
                operator = '/';
                screenLbl.setText("");
                return true;
                
            }
        };
        Button buttonMultiple = new Button("*") {
            @Override
            public boolean action(Event e, Object arg) {
                firstNum = Double.valueOf(screenLbl.getText());
                secondNum = 0;
                operator = '*';
                screenLbl.setText("");
                return true;
                
            }
        };
        Button buttonSubtract = new Button("-") {
            @Override
            public boolean action(Event e, Object arg) {
                firstNum = Double.valueOf(screenLbl.getText());
                secondNum = 0;
                operator = '-';
                screenLbl.setText("");
                return true;
                
            }
        };
        Button buttonAdd = new Button("+") {
            @Override
            public boolean action(Event e, Object arg) {
                firstNum = Double.valueOf(screenLbl.getText());
                secondNum = 0;
                operator = '+';
                screenLbl.setText("");
                return true;
                
            }
        };
        Button buttonEqual = new Button("=") {
            @Override
            public boolean action(Event e, Object arg) {

                if (secondNum == 0) {
                    secondNum = Double.valueOf(screenLbl.getText());
                }
                
                switch (operator) {
                    case '+':
                        firstNum += secondNum;
                        break;
                    case '-':
                        firstNum -= secondNum;
                        break;
                    case '*':
                        firstNum *= secondNum;
                        break;
                    case '/':
                        firstNum /= secondNum;
                        break;
                }

                if (Math.floor(firstNum) == firstNum && Math.ceil(firstNum) == firstNum) {
                    screenLbl.setText(Integer.toString((int)firstNum));
                } else {
                    screenLbl.setText(Double.toString(firstNum));
                }

                return true;
                
            }
        };

        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new GridLayout(4, 4));

        buttonPanel.add("Center", buttonSeven);
        buttonPanel.add("Center", buttonEight);
        buttonPanel.add("Center", buttonNine);
        buttonPanel.add("Center", buttonDivide);

        buttonPanel.add("Center", buttonFour);
        buttonPanel.add("Center", buttonFive);
        buttonPanel.add("Center", buttonSix);
        buttonPanel.add("South", buttonMultiple);
         
        buttonPanel.add(buttonOne);
        buttonPanel.add(buttonTwo);
        buttonPanel.add(buttonThree);
        buttonPanel.add(buttonSubtract);

        buttonPanel.add(buttonZero);
        buttonPanel.add(buttonCancel);
        buttonPanel.add(buttonEqual);
        buttonPanel.add(buttonAdd);

        this.add("North",screenPanel);

        this.add("Center", buttonPanel);

        this.setResizable(false);

        this.show();
    }

    @Override
    public boolean handleEvent(Event e) {
        if(e.id == Event.WINDOW_DESTROY) {
            System.exit(0);
        }
        return super.handleEvent(e);
                
    }

    public static void main(String[] args) {
        new Calculator();
    }
}