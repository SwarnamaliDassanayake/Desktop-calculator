
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Menu;
import java.awt.MenuBar;
import java.awt.MenuItem;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class close extends WindowAdapter {

    @Override
    public void windowClosing(WindowEvent close) {//close the window
        System.exit(0);
    }

}

class cal implements ActionListener {

    Frame frame1;
    Panel panel1, panel2;
    Color colourLightblue, colourYellow, colourOrange, colourWhite, colourLightgreen, colourRed, colourBlue, colourGray, colourBlack, colourBrown,colourDarkYellow,colourDarkred,colourDarkblue;
    MenuBar menuBar;
    MenuItem menuItem1, menuItem2, menuItem3, menuItem4, menuItem5, menuItem6;
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0, btn00, btnDot, btnSquared, btnAlpha, btnSquareroot, btnAC, btnDel, btnPlus, btnMinus, btnMultiple, btnDevide, btnEqual, btnPercent, btnPlusMin;
    TextField textField;
    String firstValue, secondValue, oparator;
    double doubleValue1, doubleValue2, total;

    cal() {

        //create a frame
        frame1 = new Frame();
        frame1.setTitle("Cal Expert");//Set name
        frame1.setBackground(Color.WHITE);
        frame1.addWindowListener(new close());//close button funtion
        frame1.setBounds(100, 100, 460, 600);//marginLeft,marginTop,width,Hight
        frame1.setVisible(true);

        //cursor
        Cursor hand = new Cursor(Cursor.HAND_CURSOR);

        //my colors for light mode
        colourLightblue = new Color(240, 248, 255);
        colourYellow = new Color(245, 245, 220);
        colourOrange = new Color(255, 228, 196);
        colourWhite = new Color(248, 248, 250);
        colourLightgreen = new Color(240, 255, 240);
        colourRed = new Color(251, 132, 132);
        colourBlue=new Color(109,163,250);

        //my colors for dark mode
        colourGray = new Color(143, 143, 147);
        colourBrown = new Color(201, 118, 90);
        colourDarkYellow = new Color(224, 123, 0);
        colourDarkred=new Color(175,5,5);
         colourDarkblue=new Color(15,1,115);
        

        //fonts
        Font font1 = new Font("STENCIL", Font.BOLD, 32);
        Font font2 = new Font("STENCIL", Font.BOLD, 35);
        Font font3 = new Font("STENCIL", Font.BOLD, 50);
        Font font4 = new Font("STENCIL", Font.PLAIN, 15);

        //create menubar
        menuBar = new MenuBar();

        //create menubar items
        menuItem1 = new MenuItem("Standerd");
        menuItem2 = new MenuItem("Scientific");
        menuItem3 = new MenuItem("Copy");
        menuItem4 = new MenuItem("Light Mode");
        menuItem5 = new MenuItem("Dark Mode");
        menuItem6 = new MenuItem("New Window");

        menuItem1.setFont(font4);
        menuItem2.setFont(font4);
        menuItem3.setFont(font4);
        menuItem4.setFont(font4);
        menuItem5.setFont(font4);
        menuItem6.setFont(font4);

        //create menu lists
        Menu menuList1 = new Menu("View");
        Menu menuList2 = new Menu("Copy");
        Menu menuList3 = new Menu("Theme");
        Menu menuList4 = new Menu("More");

        //set menulist items
        menuList1.add(menuItem1);
        menuList1.add(menuItem2);
        menuList2.add(menuItem3);
        menuList3.add(menuItem4);
        menuList3.add(menuItem5);
        menuList4.add(menuItem6);

        //set menu lists
        menuBar.add(menuList1);
        menuBar.add(menuList2);
        menuBar.add(menuList3);
        menuBar.add(menuList4);

        //set menubar
        frame1.setMenuBar(menuBar);
        menuBar.setFont(font4);

        //create textField
        textField = new TextField(14);
        textField.setEditable(false);//non editable text field
        textField.setFont(font3);
        textField.setBackground(colourLightblue);
        textField.setForeground(Color.BLACK);

        // create buttons
        btn1 = new Button("1");
        btn2 = new Button("2");
        btn3 = new Button("3");
        btn4 = new Button("4");
        btn5 = new Button("5");
        btn6 = new Button("6");
        btn7 = new Button("7");
        btn8 = new Button("8");
        btn9 = new Button("9");
        btn0 = new Button("0");
        btn00 = new Button("00");
        btnPlusMin = new Button("+/-");
        btnDot = new Button(".");
        btnSquared = new Button("x²");
        btnAlpha = new Button("1/x");
        btnSquareroot = new Button("√");
        btnAC = new Button("AC");
        btnDel = new Button("Del");
        btnPercent = new Button("%");
        btnPlus = new Button("+");
        btnMinus = new Button("-");
        btnMultiple = new Button("×");
        btnDevide = new Button("÷");
        btnEqual = new Button("=");

        btn1.setBackground(colourLightgreen);
        btn2.setBackground(colourLightgreen);
        btn3.setBackground(colourLightgreen);
        btn4.setBackground(colourLightgreen);
        btn5.setBackground(colourLightgreen);
        btn6.setBackground(colourLightgreen);
        btn7.setBackground(colourLightgreen);
        btn8.setBackground(colourLightgreen);
        btn9.setBackground(colourLightgreen);
        btn0.setBackground(colourLightgreen);
        btnPlusMin.setBackground(colourLightgreen);
        btnDot.setBackground(colourLightgreen);
        btnPercent.setBackground(colourYellow);
        btn00.setBackground(colourYellow);
        btnSquared.setBackground(colourOrange);
        btnSquareroot.setBackground(colourOrange);
        btnAlpha.setBackground(colourOrange);
        btnDevide.setBackground(colourOrange);
        btnMinus.setBackground(colourOrange);
        btnMultiple.setBackground(colourOrange);
        btnPlus.setBackground(colourOrange);
        btnEqual.setBackground(colourBlue);
        btnAC.setBackground(colourRed);
        btnDel.setBackground(colourRed);

        btn1.setFont(font1);
        btn2.setFont(font1);
        btn3.setFont(font1);
        btn4.setFont(font1);
        btn5.setFont(font1);
        btn6.setFont(font1);
        btn7.setFont(font1);
        btn8.setFont(font1);
        btn9.setFont(font1);
        btn0.setFont(font1);
        btn00.setFont(font2);
        btnAlpha.setFont(font2);
        btnSquared.setFont(font2);
        btnSquareroot.setFont(font2);
        btnDot.setFont(font2);
        btnPlusMin.setFont(font2);
        btnDel.setFont(font2);
        btnAC.setFont(font2);
        btnPercent.setFont(font2);
        btnDevide.setFont(font2);
        btnEqual.setFont(font2);
        btnMinus.setFont(font2);
        btnMultiple.setFont(font2);
        btnPlus.setFont(font2);

        btn1.setCursor(hand);
        btn2.setCursor(hand);
        btn3.setCursor(hand);
        btn4.setCursor(hand);
        btn5.setCursor(hand);
        btn6.setCursor(hand);
        btn7.setCursor(hand);
        btn8.setCursor(hand);
        btn9.setCursor(hand);
        btn0.setCursor(hand);
        btn00.setCursor(hand);
        btnDot.setCursor(hand);
        btnPlusMin.setCursor(hand);
        btnDel.setCursor(hand);
        btnAC.setCursor(hand);
        btnAlpha.setCursor(hand);
        btnPercent.setCursor(hand);
        btnSquared.setCursor(hand);
        btnSquareroot.setCursor(hand);
        btnDevide.setCursor(hand);
        btnEqual.setCursor(hand);
        btnMinus.setCursor(hand);
        btnMultiple.setCursor(hand);
        btnPlus.setCursor(hand);

        //grid layout
        GridLayout grid1 = new GridLayout(6, 3, 5, 5);

        //pannels
        panel1 = new Panel();
        panel2 = new Panel();
        panel1.setBackground(colourWhite);
        panel2.setBackground(colourWhite);

        //set paels
        panel1.add(textField);
        panel2.setLayout(grid1);//set gridlayout

        panel2.add(btnAC);
        panel2.add(btnPercent);
        panel2.add(btn00);
        panel2.add(btnDel);
        panel2.add(btnSquared);
        panel2.add(btnSquareroot);
        panel2.add(btnAlpha);
        panel2.add(btnDevide);
        panel2.add(btn7);
        panel2.add(btn8);
        panel2.add(btn9);
        panel2.add(btnMultiple);
        panel2.add(btn4);
        panel2.add(btn5);
        panel2.add(btn6);
        panel2.add(btnMinus);
        panel2.add(btn1);
        panel2.add(btn2);
        panel2.add(btn3);
        panel2.add(btnPlus);
        panel2.add(btnPlusMin);
        panel2.add(btn0);
        panel2.add(btnDot);
        panel2.add(btnEqual);

        //set pannels
        frame1.add(panel1, BorderLayout.NORTH);
        frame1.add(panel2, BorderLayout.CENTER);

        //actionListner for buttons
        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);
        btn5.addActionListener(this);
        btn6.addActionListener(this);
        btn7.addActionListener(this);
        btn8.addActionListener(this);
        btn9.addActionListener(this);
        btn0.addActionListener(this);
        btn00.addActionListener(this);
        btnDel.addActionListener(this);
        btnAC.addActionListener(this);
        btnSquared.addActionListener(this);
        btnAlpha.addActionListener(this);
        btnSquareroot.addActionListener(this);
        btnDevide.addActionListener(this);
        btnDot.addActionListener(this);
        btnEqual.addActionListener(this);
        btnMinus.addActionListener(this);
        btnMultiple.addActionListener(this);
        btnPercent.addActionListener(this);
        btnPlus.addActionListener(this);
        btnPlusMin.addActionListener(this);

        //actionListner for menu items
        menuItem3.addActionListener(this);
        menuItem4.addActionListener(this);
        menuItem5.addActionListener(this);
        menuItem6.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent actions) {

        Object object = actions.getSource();

        if (object.equals(btn1)) {
            textField.setText(textField.getText() + btn1.getLabel());
        } else if (object.equals(btn2)) {
            textField.setText(textField.getText() + btn2.getLabel());
        } else if (object.equals(btn3)) {
            textField.setText(textField.getText() + btn3.getLabel());
        } else if (object.equals(btn4)) {
            textField.setText(textField.getText() + btn4.getLabel());
        } else if (object.equals(btn5)) {
            textField.setText(textField.getText() + btn5.getLabel());
        } else if (object.equals(btn6)) {
            textField.setText(textField.getText() + btn6.getLabel());
        } else if (object.equals(btn7)) {
            textField.setText(textField.getText() + btn7.getLabel());
        } else if (object.equals(btn8)) {
            textField.setText(textField.getText() + btn8.getLabel());
        } else if (object.equals(btn9)) {
            textField.setText(textField.getText() + btn9.getLabel());
        } else if (object.equals(btn0)) {
            textField.setText(textField.getText() + btn0.getLabel());
        }else if (object.equals(btn00)) {
            textField.setText(textField.getText() + btn00.getLabel());
        } else if (object.equals(btnDot)) {
            if (textField.getText().contains(".")) {
                return;
            } else {
                textField.setText(textField.getText() + btnDot.getLabel());
            }
        
        } //Delete a value
        else if (object.equals(btnDel)) {
            int length = textField.getText().length();
            int number = length - 1;

            if (length > 0) {
                StringBuilder back = new StringBuilder(textField.getText());
                back.deleteCharAt(number);
                textField.setText(back.toString());
            }

        }//+
        else if (object.equals(btnPlus)) {
            firstValue = textField.getText();
            textField.setText("");
            oparator = btnPlus.getLabel();

        }//-
        else if (object.equals(btnMinus)) {
            firstValue = textField.getText();
            textField.setText("");
            oparator = btnMinus.getLabel();

        }//×
        else if (object.equals(btnMultiple)) {
            firstValue = textField.getText();
            textField.setText("");
            oparator = btnMultiple.getLabel();

        }//÷
        else if (object.equals(btnDevide)) {
            firstValue = textField.getText();
            textField.setText("");
            oparator = btnDevide.getLabel();

        }//%
        else if (object.equals(btnPercent)) {
            firstValue = textField.getText();
            textField.setText("");
            oparator = btnPercent.getLabel();

        }//=
        else if (object.equals(btnEqual)) {
            secondValue = textField.getText();
            doubleValue1 = Double.parseDouble(firstValue);
            doubleValue2 = Double.parseDouble(secondValue);

            if (oparator.equals("+")) {
                total = doubleValue1 + doubleValue2;
                textField.setText(total + (""));

            } else if (oparator.equals("-")) {
                total = doubleValue1 - doubleValue2;
                textField.setText(total + (""));

            } else if (oparator.equals("×")) {
                total = doubleValue1 * doubleValue2;
                textField.setText(total + (""));

            } else if (oparator.equals("÷")) {
                total = doubleValue1 / doubleValue2;
                textField.setText(total + (""));

            } else if (oparator.equals("%")) {
                total = (doubleValue1 / 100) * doubleValue2;
                textField.setText(total + (""));

            }

        }//+/-
        else if (object.equals(btnPlusMin)) {
            firstValue = textField.getText();
            doubleValue1 = Double.parseDouble(firstValue);

            if (doubleValue1 > 0) {
                firstValue = "-" + firstValue;

            } else if (doubleValue1 < 0) {
                doubleValue1 = doubleValue1 * (-1);
                firstValue = Double.toString(doubleValue1);
            }
            textField.setText(firstValue);

        }//x²
        else if (object.equals(btnSquared)) {

            doubleValue1= Double.parseDouble(textField.getText());
            doubleValue2 = doubleValue1 * doubleValue1;
            textField.setText("" + doubleValue2);

        }//√
        else if (object.equals(btnSquareroot)) {
            firstValue = textField.getText();
            doubleValue1 = Double.parseDouble(firstValue);
            textField.setText(Math.sqrt(doubleValue1) + (""));

        }//1/x
        else if (object.equals(btnAlpha)) {
            doubleValue1 = Double.parseDouble(textField.getText());
            doubleValue1 = 1 / doubleValue1;
            firstValue = String.valueOf(doubleValue1);
           textField.setText(firstValue);

        }//AC
        else if (object.equals(btnAC)) {
            firstValue = "";
            secondValue = "";
            textField.setText("");

        }//copy 
        else if (object.equals(menuItem3)) {
            String copy = textField.getText();
            StringSelection select = new StringSelection(copy);
            Clipboard clipbord = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipbord.setContents(select, select);

        }//light mode 
        else if (object.equals(menuItem4)) {

            panel1.setBackground(colourWhite);
            panel2.setBackground(colourWhite);

            textField.setBackground(colourLightblue);
            textField.setForeground(Color.BLACK);

            btn1.setBackground(colourLightgreen);
            btn2.setBackground(colourLightgreen);
            btn3.setBackground(colourLightgreen);
            btn4.setBackground(colourLightgreen);
            btn5.setBackground(colourLightgreen);
            btn6.setBackground(colourLightgreen);
            btn7.setBackground(colourLightgreen);
            btn8.setBackground(colourLightgreen);
            btn9.setBackground(colourLightgreen);
            btn0.setBackground(colourLightgreen);
            btnPlusMin.setBackground(colourLightgreen);
            btnDot.setBackground(colourLightgreen);
            btnPercent.setBackground(colourYellow);
            btn00.setBackground(colourYellow);
            btnSquared.setBackground(colourOrange);
            btnSquareroot.setBackground(colourOrange);
            btnAlpha.setBackground(colourOrange);
            btnDevide.setBackground(colourOrange);
            btnMinus.setBackground(colourOrange);
            btnMultiple.setBackground(colourOrange);
            btnPlus.setBackground(colourOrange);
            btnEqual.setBackground(colourBlue);
            btnAC.setBackground(colourRed);
            btnDel.setBackground(colourRed);

            btn1.setForeground(Color.BLACK);
            btn2.setForeground(Color.BLACK);
            btn3.setForeground(Color.BLACK);
            btn4.setForeground(Color.BLACK);
            btn5.setForeground(Color.BLACK);
            btn6.setForeground(Color.BLACK);
            btn7.setForeground(Color.BLACK);
            btn8.setForeground(Color.BLACK);
            btn9.setForeground(Color.BLACK);
            btn0.setForeground(Color.BLACK);
            btn00.setForeground(Color.BLACK);
            btnPlusMin.setForeground(Color.BLACK);
            btnDot.setForeground(Color.BLACK);
            btnAC.setForeground(Color.BLACK);
            btnDel.setForeground(Color.BLACK);
            btnPercent.setForeground(Color.BLACK);
            btnAlpha.setForeground(Color.BLACK);
            btnSquared.setForeground(Color.BLACK);
            btnSquareroot.setForeground(Color.BLACK);
            btnDevide.setForeground(Color.BLACK);
            btnMultiple.setForeground(Color.BLACK);
            btnEqual.setForeground(Color.BLACK);
            btnPlus.setForeground(Color.BLACK);
            btnMinus.setForeground(Color.BLACK);

        }//drak mode
        else if (object.equals(menuItem5)) {

            panel1.setBackground(Color.BLACK);
            panel2.setBackground(Color.BLACK);

            textField.setBackground(colourGray);
            textField.setForeground(Color.WHITE);

            btn1.setBackground(colourBlack);
            btn2.setBackground(colourBlack);
            btn3.setBackground(colourBlack);
            btn4.setBackground(colourBlack);
            btn5.setBackground(colourBlack);
            btn6.setBackground(colourBlack);
            btn7.setBackground(colourBlack);
            btn8.setBackground(colourBlack);
            btn9.setBackground(colourBlack);
            btn0.setBackground(colourBlack);
            btnPlusMin.setBackground(colourBlack);
             btnDot.setBackground(colourBlack);
            btn00.setBackground(colourDarkYellow);
            btnPercent.setBackground(colourDarkYellow);
            btnSquared.setBackground(colourBrown);
            btnAlpha.setBackground(colourBrown);
            btnSquareroot.setBackground(colourBrown);
            btnDevide.setBackground(colourBrown);
            btnMinus.setBackground(colourBrown);
            btnMultiple.setBackground(colourBrown);
            btnPlus.setBackground(colourBrown);
            btnAC.setBackground(colourDarkred);
            btnDel.setBackground(colourDarkred);
             btnEqual.setBackground(colourDarkblue);

            btn1.setForeground(Color.WHITE);
            btn2.setForeground(Color.WHITE);
            btn3.setForeground(Color.WHITE);
            btn4.setForeground(Color.WHITE);
            btn5.setForeground(Color.WHITE);
            btn6.setForeground(Color.WHITE);
            btn7.setForeground(Color.WHITE);
            btn8.setForeground(Color.WHITE);
            btn9.setForeground(Color.WHITE);
            btn0.setForeground(Color.WHITE);
            btn00.setForeground(Color.WHITE);
            btnPlusMin.setForeground(Color.WHITE);
            btnDot.setForeground(Color.WHITE);
            btnAC.setForeground(Color.WHITE);
            btnDel.setForeground(Color.WHITE);
            btnPercent.setForeground(Color.WHITE);
            btnAlpha.setForeground(Color.WHITE);
            btnSquared.setForeground(Color.WHITE);
            btnSquareroot.setForeground(Color.WHITE);
            btnDevide.setForeground(Color.WHITE);
            btnMultiple.setForeground(Color.WHITE);
            btnEqual.setForeground(Color.WHITE);
            btnPlus.setForeground(Color.WHITE);
            btnMinus.setForeground(Color.WHITE);

        }//new window
        else if (object.equals(menuItem6)) {
            new cal();
        }

        throw new UnsupportedOperationException(
                "Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}

public class calculator {

    public static void main(String[] args) {
        new cal();

    }
}
