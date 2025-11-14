import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.Normalizer.Form;
import java.util.Date;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;

import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.text.NumberFormatter;

public class CustomJFrame extends JFrame
{

	
private JFrame frame_ = new JFrame();;
private JLabel headingLabel = new JLabel();
private JLabel firstNameLabel= new JLabel();
private JLabel lastNameLabel= new JLabel();
private JLabel phoneNumberLabel = new JLabel();
private JLabel emailLabel = new JLabel();
private JLabel dietaryLabel = new JLabel();
private JLabel genderLabel = new JLabel();
private JLabel waterLabel = new JLabel();
private JLabel mealsLabel = new JLabel();
private JLabel checkBoxLabel = new JLabel();
private JLabel walkLabel =  new JLabel();
private JLabel weightLabel = new JLabel();
private JTextField firstNameTextField = new JTextField(10);
private JTextField lastNameTextField = new JTextField(10);
private JTextField phoneNumberTextField = new JTextField(10);
private JTextField emailTextField = new JTextField(10);
private JRadioButton maleRadioButton = new JRadioButton();
private JRadioButton femaleRadioButton = new JRadioButton();
private JRadioButton preferRadioButton = new JRadioButton();
private ButtonGroup radioButtonGroup = new ButtonGroup();
int initSpin = 15;
int minSpin = 0;
int maxSpin = 50;
double step = 1;
SpinnerNumberModel spinModel = new SpinnerNumberModel(initSpin,minSpin,maxSpin,step);
private JSpinner waterIntakeSpinner = new JSpinner(spinModel);
int min = 0;
int max = 10;
int init = 3;
private JSlider mealSlider = new JSlider(SwingConstants.HORIZONTAL,min, max, init);
private JCheckBox wheatCheckBox = new JCheckBox();
private JCheckBox sugarCheckBox = new JCheckBox();
private JCheckBox dairyCheckBox = new JCheckBox();
private String[] walkOptions = {"Less than 1 Mile", "More than 1 Mile but less than 2 Miles", "More than 2 Miles but less than 3 Miles", "More than 3 Miles"};
private JComboBox walkComboBox = new JComboBox(walkOptions);
NumberFormat format = DecimalFormat.getInstance();
NumberFormatter formatter = new NumberFormatter(format);
private JFormattedTextField weightFormattedTextField = new JFormattedTextField(formatter);
private JButton clearButton = new JButton("Clear");
private JButton submitButton = new JButton("Submit");
private FileHandler fileHandler;


//creates and initialized the JFrame components 
	CustomJFrame()
	{
		
			fileHandler = new FileHandler();
	JPanel panel = new JPanel();
	formatter.setValueClass(Integer.class);
	frame_.setSize(1000,1000);
	frame_.setTitle("Dietary Survey");
	
		panel.setLayout(new GridBagLayout());
		GridBagConstraints layoutManager = new GridBagConstraints();
		
		
		headingLabel.setText("Personal Information:");
			panel.add(headingLabel);
		
		
		firstNameLabel.setText("First Name:\n");
		layoutManager.gridy = 1;
		layoutManager.gridx = 0;
			panel.add(firstNameLabel,layoutManager);
			
			layoutManager.gridy = 1;
			layoutManager.gridx = 1;
		panel.add(firstNameTextField, layoutManager);
		
		
		lastNameLabel.setText("Last Name:\n");
		layoutManager.gridy = 2;
		layoutManager.gridx = 0;
			panel.add(lastNameLabel,layoutManager);
			
			layoutManager.gridy = 2;
			layoutManager.gridx = 1;
		panel.add(lastNameTextField, layoutManager);
		
		phoneNumberLabel.setText("Phone Number:\n");
		layoutManager.gridy = 3;
		layoutManager.gridx = 0;
			panel.add(phoneNumberLabel,layoutManager);
			
			layoutManager.gridy = 3;
			layoutManager.gridx = 1;
		panel.add(phoneNumberTextField,layoutManager);
		
		
		emailLabel.setText("Email:\n");
		layoutManager.gridy = 4;
		layoutManager.gridx = 0;
			panel.add(emailLabel, layoutManager);
			
			layoutManager.gridy = 4;
			layoutManager.gridx = 1;
		panel.add(emailTextField,layoutManager);
		
		genderLabel.setText("Sex:\n");
		layoutManager.gridy = 5;
		layoutManager.gridx = 0;
			panel.add(genderLabel,layoutManager);
			
		radioButtonGroup.add(maleRadioButton);
		radioButtonGroup.add(femaleRadioButton);
		radioButtonGroup.add(preferRadioButton);
		layoutManager.gridy = 5;
		layoutManager.gridx = 1;
		
		
	
		
		panel.add(maleRadioButton, layoutManager);
		maleRadioButton.setText("Male");
		femaleRadioButton.setText("Female");
		layoutManager.gridy = 6;
		layoutManager.gridx = 1;
		panel.add(femaleRadioButton, layoutManager);
		preferRadioButton.setText("Prefer not to say");
		layoutManager.gridy = 7;
		layoutManager.gridx = 1;
		panel.add(preferRadioButton, layoutManager);
		
		
		dietaryLabel.setText("Dietary Questions:");
		layoutManager.gridy = 8;
		layoutManager.gridx = 0;
			panel.add(dietaryLabel,layoutManager);
		
		
		waterLabel.setText("How many cups of water on average do you drink a day?\n");
		layoutManager.gridy = 9;
		layoutManager.gridx = 0;
			panel.add(waterLabel, layoutManager);
	
		layoutManager.gridy = 9;
		layoutManager.gridx = 1;
			panel.add(waterIntakeSpinner,layoutManager);
		
		
			mealsLabel.setText("How many meals on average do you eat a day?\n");
			layoutManager.gridy = 10;
			layoutManager.gridx = 0;
			panel.add(mealsLabel, layoutManager);
			
			layoutManager.gridy = 10;
			layoutManager.gridx = 1;
			
			
			mealSlider.setMajorTickSpacing(1);
			mealSlider.setPaintLabels(true);
			mealSlider.setPaintTicks(true);
		panel.add(mealSlider, layoutManager);
		
		
		checkBoxLabel.setText("Do any of these meals regulary contain:\n");
		layoutManager.gridy = 11;
		layoutManager.gridx = 0;
			panel.add(checkBoxLabel, layoutManager);
			layoutManager.gridy = 12;
			layoutManager.gridx = 0;
		panel.add(dairyCheckBox, layoutManager);
		dairyCheckBox.setText("Dairy");
		layoutManager.gridy = 13;
		layoutManager.gridx = 0;
		panel.add(wheatCheckBox, layoutManager);
		wheatCheckBox.setText("Wheat");
		layoutManager.gridy = 14;
		layoutManager.gridx = 0;
		sugarCheckBox.setText("Sugar");
		panel.add(sugarCheckBox,layoutManager);
		
		
		walkLabel.setText("On average how many miles do you walk in a day?\n");
		layoutManager.gridy = 15;
		layoutManager.gridx = 0;
			panel.add(walkLabel, layoutManager);
			layoutManager.gridy = 16;
			layoutManager.gridx = 0;
			panel.add(walkComboBox, layoutManager);
			

			
		weightLabel.setText("How much do you weigh?");
		layoutManager.gridy = 17;
		layoutManager.gridx = 0;
			panel.add(weightLabel, layoutManager);
			weightFormattedTextField.setPreferredSize(new Dimension(100,25));
			layoutManager.gridy = 18;
			layoutManager.gridx = 0;
		panel.add(weightFormattedTextField, layoutManager);
		
		layoutManager.gridy = 19;
		layoutManager.gridx = 0;
		submitButton.setBackground(Color.green);
		panel.add(submitButton, layoutManager);
		layoutManager.gridy = 19;
		layoutManager.gridx = 1;
		clearButton.setBackground(Color.blue);
		panel.add(clearButton, layoutManager);
		
		InnerActionListener listener = new InnerActionListener();
		submitButton.addActionListener(listener);
		clearButton.addActionListener(listener);
	
		
		frame_.add(panel);
		
		frame_.setVisible(true);
			
		
	}
	



//inner class
class InnerActionListener implements ActionListener
{
	//calls the JFrame components and appends them to the fileHandler which calls the writeData method
	
	@Override
	public void actionPerformed(ActionEvent e) 
	{
		
		
		StringBuilder sB = new StringBuilder();
		 Date date1 = new Date();
		 SimpleDateFormat simpleDateFormat = new SimpleDateFormat("M-dd-yyyy hh:mm:ss");
		 String date = simpleDateFormat.format(date1);
		//DateTime,FirstName,LastName,PhoneNumber,Email,Sex,Water,Meals,Wheat,Sugar,Dairy,Miles,Weight"
		if(e.getSource()== submitButton)
		{
			sB.append(date+",");
			sB.append(firstNameTextField.getText()+ ",");
			sB.append(lastNameTextField.getText()+",");
			sB.append(phoneNumberTextField.getText()+",");
			sB.append(emailTextField.getText()+",");
			
			if(maleRadioButton.isSelected())
			{
				sB.append("Male");
			}
			else if(femaleRadioButton.isSelected())
			{
				sB.append("Female");
			}
			else if(preferRadioButton.isSelected())
			{
				sB.append("Prefer not to say");
			}
			sB.append(waterIntakeSpinner.getValue()+",");
			sB.append(mealSlider.getValue()+",");
			sB.append(dairyCheckBox.isSelected()+",");
			sB.append(wheatCheckBox.isSelected()+",");
			sB.append(sugarCheckBox.isSelected()+",");
			sB.append(walkComboBox.getSelectedItem()+",");
			sB.append(weightFormattedTextField.getText()+",");
			
			
			
		fileHandler.writeResults(sB.toString());
			
		}
		else if(e.getSource() == clearButton)
		{
			this.clearForm();
		}
		
		
	}
	//clears the form
	private void clearForm()
	{
		firstNameTextField.setText("");
		lastNameTextField.setText("");
		phoneNumberTextField.setText("");
		emailTextField.setText("");
		radioButtonGroup.clearSelection();
		waterIntakeSpinner.setValue(15);
		mealSlider.setValue(3);
		weightFormattedTextField.setText("");
		dairyCheckBox.setSelected(false);
		sugarCheckBox.setSelected(false);
		wheatCheckBox.setSelected(false);
		walkComboBox.setSelectedItem("Less than 1 Mile");
		
		
		
		
	}

}





	
	
}


