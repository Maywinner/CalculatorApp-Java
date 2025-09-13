import java.awt.*;
import java.awt.event.*;

public class CalculatorGui extends Frame implements ActionListener{
	
	TextField tf;
	Button nums[];
	Button symbu[];
	char sym[] = {'+','-','C','x','/','='};
	Panel p;
	double num1,num2,result;
	char sign;
	
	CalculatorGui(){
		setSize(400,400);
		setTitle("Calculator PRO MAX THRAX");
		setBackground(Color.BLACK);
		setLayout(new BorderLayout());
		setVisible(true);
		
		tf = new TextField();
		tf.setFont(new Font("Serif",Font.BOLD,60));
		tf.setBackground(Color.BLACK);
		tf.setForeground(Color.WHITE);
		tf.setEditable(false);
		
		nums = new Button[10];
		for(int i=0;i<nums.length;i++){
			nums[i] = new Button(String.valueOf(i));
			nums[i].setFont(new Font("Serif",Font.PLAIN,30));
			nums[i].setBackground(Color.DARK_GRAY);
			nums[i].setForeground(Color.WHITE);
			nums[i].addActionListener(this);
		}
		
		symbu = new Button[sym.length];
		for(int i=0;i<sym.length;i++){
			symbu[i] = new Button(String.valueOf(sym[i]));
			symbu[i].setFont(new Font("Serif",Font.PLAIN,30));
			symbu[i].setBackground(Color.DARK_GRAY);
			symbu[i].setForeground(Color.WHITE);
			symbu[i].addActionListener(this);
			
		}
		
		p = new Panel();
		p.setLayout(new GridLayout(4,4));
		p.setBackground(Color.BLACK);
		
		
		add(tf,BorderLayout.NORTH);
		for(int i=0;i<nums.length;i++){
			p.add(nums[i]);
		}
		for(int i=0;i<sym.length;i++){
			p.add(symbu[i]);
		}
		add(p);
		
		addWindowListener(new WindowAdapter(){
			public void windowClosing(WindowEvent e){
				dispose();
			}
		});
	}
	
	public void actionPerformed(ActionEvent e){
		String command = e.getActionCommand();
		
		if(command.matches("[0-9]")){
			tf.setText(tf.getText()+command);
		}
		
		else if(command.equals("C")){
			tf.setText("");
			num1=num2=result=0;
			sign='\0';
		}
		
		else if(command.equals("=")){
			num2 = Double.parseDouble(tf.getText());
			switch(sign){
				case '+': result=num1+num2; break;
				case '-': result=num1-num2; break;
				case 'x': result=num1*num2; break;
				case '/': 
					if (num2 != 0) result = num1 / num2; 
                    else {
                        tf.setText("Error: Divided by 0");
                        return;
                    } break;
			}
			tf.setText(String.valueOf(result));
		}
		else{
		for(int i=0;i<sym.length;i++){
			if(command.equals(String.valueOf(sym[i]))){
				sign=sym[i];
				num1 = Double.parseDouble(tf.getText());
				tf.setText("");
			}
		}
		}
	}
	public static void main(String uw[]){
		new CalculatorGui();
	}
}
