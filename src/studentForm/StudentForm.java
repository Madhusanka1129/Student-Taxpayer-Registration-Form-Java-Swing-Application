package studentForm;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Calendar;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import java.awt.Scrollbar;
import javax.swing.JScrollPane;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class StudentForm extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField referensesTexBox;
    private JTextField nameEnglishTextBox;
    private JTextField nameTextBoxSinhala;
    private JTextField nameTextBoxTamil;
    private JTextField initialNaameTexBox;
    private JTextField initialNameSinhalaexBox;
    private JTextField initialNameTextBoxTamil;
    private JTextField urlTextBox;
    private JTextField otheSpecifyTextBox;
    private JTextField othePlaceSpecifyComboBox02;
    private JTextField permanetNoEnglishTextBox;
    private JTextField unitNoEnglishTextBox;
    private JTextField addressLine01TextBox;
    private JTextField addressline02TextBox;
    private JTextField addressLine03TextBox;
    private JTextField sinhalaAddressLine03TextBox;
    private JTextField SinhalaAddressLine02TextBox;
    private JTextField sinhalaAddressLine01TextBox;
    private JTextField UnitNoSinhalaTextBox;
    private JTextField paymentNoSinhalaTextBox;
    
    // Declare components as instance variables to access them in the action listener
    private JComboBox registationTypeComboBox;
    private JComboBox ReferencesComboBox;
    private JComboBox initialsComboBox;
    private JSpinner dob;
    private JComboBox countryDOB;
    private JComboBox genderComboBox;
    private JComboBox languageComboBox;
    private JComboBox communicationModeComboBox;
    private JComboBox statusComboBox;
    private JComboBox citizenshipComboBox;
    private JRadioButton yesRadioButton;
    private JRadioButton noRadioButton;
    private JComboBox citizenshipCountryComboBox;
    private JCheckBox businessCheckBox;
    private JCheckBox empCheckBox;
    private JCheckBox investmentCheckBox;
    private JCheckBox othersCheckBox;
    private JComboBox profesionalComboBox;
    private JComboBox regionalOfficeComboBox;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    StudentForm frame = new StudentForm();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public StudentForm() {
    	setResizable(false);
        setTitle("Student Registration Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 751, 700);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        // Create a scroll pane
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 11, 719, 700);
        contentPane.add(scrollPane);
        
        // Create a container panel for all your components
        JPanel containerPanel = new JPanel();
        containerPanel.setBounds(10, 11, 725, 609);
        containerPanel.setLayout(null);
        scrollPane.setViewportView(containerPanel);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(128, 0, 0));
        panel.setBounds(10, 21, 681, 32);
        containerPanel.add(panel);
        panel.setLayout(null);
        
        JLabel lblNewLabel = new JLabel("Taxpayer Registration Details");
        lblNewLabel.setBounds(30, 11, 342, 14);
        panel.add(lblNewLabel);
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setFont(new Font("Arial", Font.BOLD, 15));
        
        JPanel panel_1 = new JPanel();
        panel_1.setBackground(new Color(255, 255, 210));
        panel_1.setBounds(10, 53, 681, 50);
        containerPanel.add(panel_1);
        panel_1.setLayout(null);
        
        registationTypeComboBox = new JComboBox();
        registationTypeComboBox.setModel(new DefaultComboBoxModel(new String[] {"INDIVIDUAL ", "LOCAL", "INTERNATIONAL ", "GROUP"}));
        registationTypeComboBox.setBounds(205, 11, 410, 22);
        panel_1.add(registationTypeComboBox);
        
        JLabel lblNewLabel_1 = new JLabel("Registration Type :");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1.setBounds(53, 14, 151, 14);
        panel_1.add(lblNewLabel_1);
        
        JPanel panel_1_1 = new JPanel();
        panel_1_1.setToolTipText("");
        panel_1_1.setLayout(null);
        panel_1_1.setBackground(new Color(255, 255, 204));
        panel_1_1.setBounds(10, 111, 681, 1021);
        containerPanel.add(panel_1_1);
        
        ReferencesComboBox = new JComboBox();
        ReferencesComboBox.setModel(new DefaultComboBoxModel(new String[] {"NIC", "PASSPORT"}));
        ReferencesComboBox.setBounds(205, 11, 135, 22);
        panel_1_1.add(ReferencesComboBox);
        
        JLabel lblNewLabel_1_1 = new JLabel("Full name of applicant:");
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1.setBounds(35, 46, 151, 14);
        panel_1_1.add(lblNewLabel_1_1);
        
        referensesTexBox = new JTextField();
        referensesTexBox.setBounds(350, 12, 265, 20);
        panel_1_1.add(referensesTexBox);
        referensesTexBox.setColumns(10);
        
        JLabel lblNewLabel_1_1_1 = new JLabel("Applicant reference No:");
        lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_1.setBounds(31, 19, 151, 14);
        panel_1_1.add(lblNewLabel_1_1_1);
        
        nameEnglishTextBox = new JTextField();
        nameEnglishTextBox.setColumns(10);
        nameEnglishTextBox.setBounds(205, 46, 410, 25);
        panel_1_1.add(nameEnglishTextBox);
        
        JLabel lblNewLabel_1_1_2 = new JLabel("(English) :");
        lblNewLabel_1_1_2.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblNewLabel_1_1_2.setBounds(122, 59, 151, 14);
        panel_1_1.add(lblNewLabel_1_1_2);
        
        JLabel lblNewLabel_1_1_3 = new JLabel("Full name of applicant:");
        lblNewLabel_1_1_3.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_3.setBounds(35, 82, 151, 14);
        panel_1_1.add(lblNewLabel_1_1_3);
        
        JLabel lblNewLabel_1_1_2_1 = new JLabel("(Sinhala) :");
        lblNewLabel_1_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblNewLabel_1_1_2_1.setBounds(121, 95, 58, 14);
        panel_1_1.add(lblNewLabel_1_1_2_1);
        
        nameTextBoxSinhala = new JTextField();
        nameTextBoxSinhala.setColumns(10);
        nameTextBoxSinhala.setBounds(205, 82, 410, 25);
        panel_1_1.add(nameTextBoxSinhala);
        
        JLabel lblNewLabel_1_1_3_1 = new JLabel("Full name of applicant:");
        lblNewLabel_1_1_3_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_3_1.setBounds(35, 117, 151, 14);
        panel_1_1.add(lblNewLabel_1_1_3_1);
        
        JLabel lblNewLabel_1_1_2_1_1 = new JLabel("(Tamil) :");
        lblNewLabel_1_1_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblNewLabel_1_1_2_1_1.setBounds(128, 130, 58, 14);
        panel_1_1.add(lblNewLabel_1_1_2_1_1);
        
        nameTextBoxTamil = new JTextField();
        nameTextBoxTamil.setColumns(10);
        nameTextBoxTamil.setBounds(205, 117, 410, 25);
        panel_1_1.add(nameTextBoxTamil);
        
        JLabel lblNewLabel_1_1_4 = new JLabel("Name with initials :");
        lblNewLabel_1_1_4.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4.setBounds(57, 151, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4);
        
        JLabel lblNewLabel_1_1_2_2 = new JLabel("(English) :");
        lblNewLabel_1_1_2_2.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblNewLabel_1_1_2_2.setBounds(121, 164, 58, 14);
        panel_1_1.add(lblNewLabel_1_1_2_2);
        
        initialNaameTexBox = new JTextField();
        initialNaameTexBox.setColumns(10);
        initialNaameTexBox.setBounds(350, 151, 265, 25);
        panel_1_1.add(initialNaameTexBox);
        
        JLabel lblNewLabel_1_1_4_1 = new JLabel("Name with initials :");
        lblNewLabel_1_1_4_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1.setBounds(57, 186, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1);
        
        initialNameSinhalaexBox = new JTextField();
        initialNameSinhalaexBox.setColumns(10);
        initialNameSinhalaexBox.setBounds(205, 186, 410, 25);
        panel_1_1.add(initialNameSinhalaexBox);
        
        JLabel lblNewLabel_1_1_2_1_2 = new JLabel("(Sinhala) :");
        lblNewLabel_1_1_2_1_2.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblNewLabel_1_1_2_1_2.setBounds(120, 200, 58, 14);
        panel_1_1.add(lblNewLabel_1_1_2_1_2);
        
        JLabel lblNewLabel_1_1_4_1_1 = new JLabel("Name with initials :");
        lblNewLabel_1_1_4_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1.setBounds(57, 222, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1);
        
        initialNameTextBoxTamil = new JTextField();
        initialNameTextBoxTamil.setColumns(10);
        initialNameTextBoxTamil.setBounds(205, 222, 410, 25);
        panel_1_1.add(initialNameTextBoxTamil);
        
        JLabel lblNewLabel_1_1_2_1_1_1 = new JLabel("(Tamil) :");
        lblNewLabel_1_1_2_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 9));
        lblNewLabel_1_1_2_1_1_1.setBounds(128, 236, 58, 14);
        panel_1_1.add(lblNewLabel_1_1_2_1_1_1);
        
        initialsComboBox = new JComboBox();
        initialsComboBox.setModel(new DefaultComboBoxModel(new String[] {"<Select the Value>","Sir.", "Mam.", "Dr.", "Pro.", "Mis.", "Miss.", "Mr."}));
        initialsComboBox.setSelectedIndex(0);
        initialsComboBox.setToolTipText("<Select the Value>");
        initialsComboBox.setBounds(205, 152, 134, 25);
        panel_1_1.add(initialsComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1 = new JLabel("Date of Birth :");
        lblNewLabel_1_1_4_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1.setBounds(84, 263, 96, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1);
        
        dob = new JSpinner();
        dob.setModel(new SpinnerDateModel(new Date(1758047400000L), new Date(1758047400000L), null, Calendar.DAY_OF_YEAR));
        dob.setBounds(205, 258, 135, 25);
        panel_1_1.add(dob);
        
        JLabel lblNewLabel_1_1_4_1_1_1_1 = new JLabel("Country of birth:");
        lblNewLabel_1_1_4_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_1.setBounds(360, 264, 112, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_1);
        
        countryDOB = new JComboBox();
        countryDOB.setToolTipText("<Select the Value>");
        countryDOB.setModel(new DefaultComboBoxModel(new String[] {"<Select a value>", "Sri Lanka", "India", "Pakistan", "United State", "United Kindom", "Russia"}));
        countryDOB.setSelectedIndex(0);
        countryDOB.setBounds(469, 258, 146, 25);
        panel_1_1.add(countryDOB);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2 = new JLabel("Gender :");
        lblNewLabel_1_1_4_1_1_1_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2.setBounds(122, 298, 58, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2);
        
        genderComboBox = new JComboBox();
        genderComboBox.setToolTipText("<Select the Value>");
        genderComboBox.setModel(new DefaultComboBoxModel(new String[] {"<Select a Value>", "Male", "Female", "Other"}));
        genderComboBox.setSelectedIndex(0);
        genderComboBox.setBounds(205, 294, 134, 25);
        panel_1_1.add(genderComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_1 = new JLabel("Nationality: ");
        lblNewLabel_1_1_4_1_1_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_1.setBounds(393, 298, 80, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_1);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_1_1 = new JLabel("SRILANKAN");
        lblNewLabel_1_1_4_1_1_1_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
        lblNewLabel_1_1_4_1_1_1_2_1_1.setBounds(469, 299, 80, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_1_1);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2 = new JLabel("Professional language:");
        lblNewLabel_1_1_4_1_1_1_2_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2.setBounds(35, 336, 152, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2);
        
        languageComboBox = new JComboBox();
        languageComboBox.setToolTipText("<Select the Value>");
        languageComboBox.setModel(new DefaultComboBoxModel(new String[] {"<Select Value>", "Sinhala", "English", "Tamil"}));
        languageComboBox.setSelectedIndex(0);
        languageComboBox.setBounds(206, 330, 134, 25);
        panel_1_1.add(languageComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_1 = new JLabel("Perfect mode of ");
        lblNewLabel_1_1_4_1_1_1_2_2_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_1.setBounds(360, 332, 111, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_1);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_1_1 = new JLabel("Communication :");
        lblNewLabel_1_1_4_1_1_1_2_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_1_1.setBounds(361, 345, 111, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_1_1);
        
        communicationModeComboBox = new JComboBox();
        communicationModeComboBox.setToolTipText("<Select the Value>");
        communicationModeComboBox.setModel(new DefaultComboBoxModel(new String[] {"<Select the Value>", "Sinhala", "Tamil", "English"}));
        communicationModeComboBox.setSelectedIndex(0);
        communicationModeComboBox.setBounds(469, 333, 146, 25);
        panel_1_1.add(communicationModeComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2 = new JLabel("Website URL:");
        lblNewLabel_1_1_4_1_1_1_2_2_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2.setBounds(93, 372, 89, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2);
        
        urlTextBox = new JTextField();
        urlTextBox.setColumns(10);
        urlTextBox.setBounds(205, 366, 410, 25);
        panel_1_1.add(urlTextBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1 = new JLabel("Residential status:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1.setBounds(60, 407, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1);
        
        statusComboBox = new JComboBox();
        statusComboBox.setToolTipText("<Select the Value>");
        statusComboBox.setModel(new DefaultComboBoxModel(new String[] {"RESIDENTIAL", "Matara", "Galle", "Hambanthota"}));
        statusComboBox.setSelectedIndex(0);
        statusComboBox.setBounds(205, 402, 134, 25);
        panel_1_1.add(statusComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_1 = new JLabel("Citenzip : ");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_1.setBounds(443, 407, 71, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_1);
        
        citizenshipComboBox = new JComboBox();
        citizenshipComboBox.setToolTipText("<Select the Value>");
        citizenshipComboBox.setModel(new DefaultComboBoxModel(new String[] {"Citizen", "Uncitizen"}));
        citizenshipComboBox.setSelectedIndex(0);
        citizenshipComboBox.setBounds(515, 403, 146, 25);
        panel_1_1.add(citizenshipComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2 = new JLabel("Dual citizenship:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2.setBounds(74, 440, 112, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2);
        
        // Create button group for radio buttons
        ButtonGroup dualCitizenshipGroup = new ButtonGroup();
        
        yesRadioButton = new JRadioButton("Yes");
        yesRadioButton.setBounds(205, 437, 58, 23);
        panel_1_1.add(yesRadioButton);
        dualCitizenshipGroup.add(yesRadioButton);
        
        noRadioButton = new JRadioButton("No");
        noRadioButton.setBounds(282, 437, 58, 23);
        panel_1_1.add(noRadioButton);
        dualCitizenshipGroup.add(noRadioButton);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_1_1 = new JLabel("Dual citizenship country:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_1_1.setBounds(350, 440, 166, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_1_1);
        
        citizenshipCountryComboBox = new JComboBox();
        citizenshipCountryComboBox.setToolTipText("");
        citizenshipCountryComboBox.setModel(new DefaultComboBoxModel(new String[] {"<Select the Value>", "India", "United Kindom", "United State "}));
        citizenshipCountryComboBox.setSelectedIndex(0);
        citizenshipCountryComboBox.setBounds(515, 436, 146, 25);
        panel_1_1.add(citizenshipCountryComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1 = new JLabel("Source of income:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1.setBounds(63, 474, 112, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1);
        
        businessCheckBox = new JCheckBox("BUSINESS");
        businessCheckBox.setBounds(205, 471, 80, 23);
        panel_1_1.add(businessCheckBox);
        
        empCheckBox = new JCheckBox("EMPLOYMENT");
        empCheckBox.setBounds(313, 471, 96, 23);
        panel_1_1.add(empCheckBox);
        
        investmentCheckBox = new JCheckBox("INVESTMENT");
        investmentCheckBox.setBounds(443, 471, 96, 23);
        panel_1_1.add(investmentCheckBox);
        
        othersCheckBox = new JCheckBox("OTHERS");
        othersCheckBox.setBounds(581, 471, 80, 23);
        panel_1_1.add(othersCheckBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1 = new JLabel("If others, please specify:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1.setBounds(23, 508, 152, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1);
        
        otheSpecifyTextBox = new JTextField();
        otheSpecifyTextBox.setBackground(new Color(210, 210, 210));
        otheSpecifyTextBox.setColumns(10);
        otheSpecifyTextBox.setBounds(205, 504, 456, 25);
        panel_1_1.add(otheSpecifyTextBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1 = new JLabel("Profesional :");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1.setBounds(97, 547, 89, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1);
        
        profesionalComboBox = new JComboBox();
        profesionalComboBox.setToolTipText("");
        profesionalComboBox.setModel(new DefaultComboBoxModel(new String[] {"<Select the Value>"}));
        profesionalComboBox.setSelectedIndex(0);
        profesionalComboBox.setBounds(205, 540, 456, 25);
        panel_1_1.add(profesionalComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_2 = new JLabel("If others, please specify:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_2.setBounds(23, 579, 152, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_2);
        
        othePlaceSpecifyComboBox02 = new JTextField();
        othePlaceSpecifyComboBox02.setColumns(10);
        othePlaceSpecifyComboBox02.setBackground(new Color(210, 210, 210));
        othePlaceSpecifyComboBox02.setBounds(205, 575, 456, 25);
        panel_1_1.add(othePlaceSpecifyComboBox02);
        
        regionalOfficeComboBox = new JComboBox();
        regionalOfficeComboBox.setToolTipText("");
        regionalOfficeComboBox.setModel(new DefaultComboBoxModel(new String[] {"<极elect the value>"}));
        regionalOfficeComboBox.setSelectedIndex(0);
        regionalOfficeComboBox.setBounds(205, 611, 456, 25);
        panel_1_1.add(regionalOfficeComboBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1 = new JLabel("Nearest regional office:");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1.setBounds(33, 615, 151, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_1 = new JLabel("Permanent Address");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_1.setFont(new Font("Arial", Font.BOLD, 17));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_1.setBounds(23, 662, 156, 25);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_1);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2 = new JLabel("Permanent No. (English):");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2.setBounds(20, 689, 166, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2);
        
        permanetNoEnglishTextBox = new JTextField();
        permanetNoEnglishTextBox.setColumns(10);
        permanetNoEnglishTextBox.setBounds(205, 682, 154, 25);
        panel_1_1.add(permanetNoEnglishTextBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1 = new JLabel("Unit No. (English):");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1.setBounds(390, 689, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1);
        
        unitNoEnglishTextBox = new JTextField();
        unitNoEnglishTextBox.setColumns(10);
        unitNoEnglishTextBox.setBounds(515, 683, 146, 25);
        panel_1_1.add(unitNoEnglishTextBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2 = new JLabel("Address (English):");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2.setBounds(62, 724, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2);
        
        addressLine01TextBox = new JTextField();
        addressLine01TextBox.setColumns(10);
        addressLine01TextBox.setBounds(205, 718, 456, 25);
        panel_1_1.add(addressLine01TextBox);
        
        addressline02TextBox = new JTextField();
        addressline02TextBox.setColumns(10);
        addressline02TextBox.setBounds(205, 754, 456, 25);
        panel_1_1.add(addressline02TextBox);
        
        addressLine03TextBox = new JTextField();
        addressLine03TextBox.setColumns(10);
        addressLine03TextBox.setBounds(205, 790, 456, 25);
        panel_1_1.add(addressLine03TextBox);
        
        sinhalaAddressLine03TextBox = new JTextField();
        sinhalaAddressLine03TextBox.setColumns(10);
        sinhalaAddressLine03TextBox.setBounds(205, 934, 456, 25);
        panel_1_1.add(sinhalaAddressLine03TextBox);
        
        SinhalaAddressLine02TextBox = new JTextField();
        SinhalaAddressLine02TextBox.setColumns(10);
        SinhalaAddressLine02TextBox.setBounds(205, 898, 456, 25);
        panel_1_1.add(SinhalaAddressLine02TextBox);
        
        sinhalaAddressLine01TextBox = new JTextField();
        sinhalaAddressLine01TextBox.setColumns(10);
        sinhalaAddressLine01TextBox.setBounds(205, 862, 456, 25);
        panel_1_1.add(sinhalaAddressLine01TextBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1_1 = new JLabel("Unit No. (Sinhala)");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1_1.setBounds(390, 833, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_1_1);
        
        UnitNoSinhalaTextBox = new JTextField();
        UnitNoSinhalaTextBox.setColumns(10);
        UnitNoSinhalaTextBox.setBounds(515, 827, 146, 25);
        panel_1_1.add(UnitNoSinhalaTextBox);
        
        paymentNoSinhalaTextBox = new JTextField();
        paymentNoSinhalaTextBox.setColumns(10);
        paymentNoSinhalaTextBox.setBounds(205, 826, 154, 25);
        panel_1_1.add(paymentNoSinhalaTextBox);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2_1 = new JLabel("Address (Sinhala)");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2_1.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2_1.setBounds(62, 868, 124, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_2_1);
        
        JLabel lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_3 = new JLabel("Permanent No. (Sinhala) ");
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_3.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_3.setBounds(20, 833, 166, 14);
        panel_1_1.add(lblNewLabel_1_1_4_1_1_1_2_2_2_1_2_1_1_1_1_2_3);
        
        JPanel panel_1_2 = new JPanel();
        panel_1_2.setBounds(0, 970, 681, 50);
        panel_1_1.add(panel_1_2);
        panel_1_2.setLayout(null);
        panel_1_2.setBackground(new Color(239, 239, 239));
        
        //Registation Button Code
        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		// Collect all data from the form
        		StringBuilder data = new StringBuilder();
        		data.append("=== STUDENT REGISTRATION IS SUCCESS ===\n\n");
        		data.append("=== STUDENT REGISTRATION FORM DATA ===\n\n");
        		
        		// Registration Type
        		data.append("Registration Type: ").append(registationTypeComboBox.getSelectedItem()).append("\n");
        		
        		// Reference Information
        		data.append("Reference Type: ").append(ReferencesComboBox.getSelectedItem()).append("\n");
        		data.append("Reference No: ").append(referensesTexBox.getText()).append("\n");
        		
        		// Name Information
        		data.append("Full Name (English): ").append(nameEnglishTextBox.getText()).append("\n");
        		data.append("Full Name (Sinhala): ").append(nameTextBoxSinhala.getText()).append("\n");
        		data.append("Full Name (Tamil): ").append(nameTextBoxTamil.getText()).append("\n");
        		
        		// Name with Initials
        		data.append("Initials: ").append(initialsComboBox.getSelectedItem()).append("\n");
        		data.append("Name with Initials (English): ").append(initialNaameTexBox.getText()).append("\n");
        		data.append("Name with Initials (Sinhala): ").append(initialNameSinhalaexBox.getText()).append("\n");
        		data.append("Name with Initials (Tamil): ").append(initialNameTextBoxTamil.getText()).append("\n");
        		
        		// Personal Information
        		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        		data.append("Date of Birth: ").append(dateFormat.format(dob.getValue())).append("\n");
        		data.append("Country of Birth: ").append(countryDOB.getSelectedItem()).append("\n");
        		data.append("Gender: ").append(genderComboBox.getSelectedItem()).append("\n");
        		
        		// Language and Communication
        		data.append("Professional Language: ").append(languageComboBox.getSelectedItem()).append("\n");
        		data.append("Communication Mode: ").append(communicationModeComboBox.getSelectedItem()).append("\n");
        		data.append("Website URL: ").append(urlTextBox.getText()).append("\n");
        		
        		// Citizenship Information
        		data.append("Residential Status: ").append(statusComboBox.getSelectedItem()).append("\n");
        		data.append("Citizenship: ").append(citizenshipComboBox.getSelectedItem()).append("\n");
        		
        		// Dual Citizenship
        		String dualCitizenship = yesRadioButton.isSelected() ? "Yes" : (noRadioButton.isSelected() ? "No" : "Not Specified");
        		data.append("Dual Citizenship: ").append(dualCitizenship).append("\n");
        		data.append("Dual Citizenship Country: ").append(citizenshipCountryComboBox.getSelectedItem()).append("\n");
        		
        		// Income Source
        		data.append("Income Sources: ");
        		if (businessCheckBox.isSelected()) data.append("BUSINESS, ");
        		if (empCheckBox.isSelected()) data.append("EMPLOYMENT, ");
        		if (investmentCheckBox.isSelected()) data.append("INVESTMENT, ");
        		if (othersCheckBox.isSelected()) data.append("OTHERS, ");
        		data.append("\n");
        		
        		data.append("Other Income Specify: ").append(otheSpecifyTextBox.getText()).append("\n");
        		data.append("Professional: ").append(profesionalComboBox.getSelectedItem()).append("\n");
        		data.append("Other Professional Specify: ").append(othePlaceSpecifyComboBox02.getText()).append("\n");
        		data.append("Regional Office: ").append(regionalOfficeComboBox.getSelectedItem()).append("\n");
        		
        		// Address Information
        		data.append("\n=== PERMANENT ADDRESS ===\n");
        		data.append("Permanent No (English): ").append(permanetNoEnglishTextBox.getText()).append("\n");
        		data.append("Unit No (English): ").append(unitNoEnglishTextBox.getText()).append("\n");
        		data.append("Address Line 1 (English): ").append(addressLine01TextBox.getText()).append("\n");
        		data.append("Address Line 2 (English): ").append(addressline02TextBox.getText()).append("\n");
        		data.append("Address Line 3 (English): ").append(addressLine03TextBox.getText()).append("\n");
        		
        		data.append("Permanent No (Sinhala): ").append(paymentNoSinhalaTextBox.getText()).append("\n");
        		data.append("Unit No (Sinhala): ").append(UnitNoSinhalaTextBox.getText()).append("\n");
        		data.append("Address Line 1 (Sinhala): ").append(sinhalaAddressLine01TextBox.getText()).append("\n");
        		data.append("Address Line 2 (Sinhala): ").append(SinhalaAddressLine02TextBox.getText()).append("\n");
        		data.append("Address Line 3 (Sinhala): ").append(sinhalaAddressLine03TextBox.getText()).append("\n");
        		
        		// Create a scrollable text area for the message
        		JTextArea textArea = new JTextArea(data.toString());
        		textArea.setEditable(false);
        		textArea.setLineWrap(true);
        		textArea.setWrapStyleWord(true);
        		
        		JScrollPane scrollPane = new JScrollPane(textArea);
        		scrollPane.setPreferredSize(new Dimension(600, 400));
        		
        		// Show all data in a scrollable message box
        		JOptionPane.showMessageDialog(
        				null,
        				scrollPane,
        				"Registration Form Data",
        				JOptionPane.INFORMATION_MESSAGE
        		);
        	}
        });
        registerButton.setBounds(170, 16, 89, 23);
        panel_1_2.add(registerButton);
        
        JButton resetButton = new JButton("Re-set");
        resetButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		resetButton.addActionListener(new ActionListener() {
        		    public void actionPerformed(ActionEvent e) {
        		        // Clear all form fields
        		        registationTypeComboBox.setSelectedIndex(0);
        		        ReferencesComboBox.setSelectedIndex(0);
        		        referensesTexBox.setText("");
        		        nameEnglishTextBox.setText("");
        		        nameTextBoxSinhala.setText("");
        		        nameTextBoxTamil.setText("");
        		        initialsComboBox.setSelectedIndex(0);
        		        initialNaameTexBox.setText("");
        		        initialNameSinhalaexBox.setText("");
        		        initialNameTextBoxTamil.setText("");
        		        
        		        // Reset date of birth to default
        		        dob.setValue(new Date(1758047400000L));
        		        countryDOB.setSelectedIndex(0);
        		        genderComboBox.setSelectedIndex(0);
        		        languageComboBox.setSelectedIndex(0);
        		        communicationModeComboBox.setSelectedIndex(0);
        		        urlTextBox.setText("");
        		        statusComboBox.setSelectedIndex(0);
        		        citizenshipComboBox.setSelectedIndex(0);
        		        
        		        // Clear radio buttons
        		        ButtonGroup dualCitizenshipGroup = new ButtonGroup();
        		        dualCitizenshipGroup.clearSelection();
        		        
        		        citizenshipCountryComboBox.setSelectedIndex(0);
        		        
        		        // Clear checkboxes
        		        businessCheckBox.setSelected(false);
        		        empCheckBox.setSelected(false);
        		        investmentCheckBox.setSelected(false);
        		        othersCheckBox.setSelected(false);
        		        
        		        otheSpecifyTextBox.setText("");
        		        profesionalComboBox.setSelectedIndex(0);
        		        othePlaceSpecifyComboBox02.setText("");
        		        regionalOfficeComboBox.setSelectedIndex(0);
        		        
        		        // Clear address fields
        		        permanetNoEnglishTextBox.setText("");
        		        unitNoEnglishTextBox.setText("");
        		        addressLine01TextBox.setText("");
        		        addressline02TextBox.setText("");
        		        addressLine03TextBox.setText("");
        		        paymentNoSinhalaTextBox.setText("");
        		        UnitNoSinhalaTextBox.setText("");
        		        sinhalaAddressLine01TextBox.setText("");
        		        SinhalaAddressLine02TextBox.setText("");
        		        sinhalaAddressLine03TextBox.setText("");
        		        
        		        JOptionPane.showMessageDialog(
        		            null,
        		            "Form has been reset successfully!",
        		            "Reset Complete",
        		            JOptionPane.INFORMATION_MESSAGE
        		        );
        		    }
        		}
        		);
        	}
        });
        resetButton.setBounds(305, 16, 89, 23);
        panel_1_2.add(resetButton);
        
        JButton ExitButton = new JButton("Exit");
        ExitButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		// Show confirmation dialog before exiting
                int response = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to exit?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );
                
                // If user confirms, exit the application
                if (response == JOptionPane.YES_OPTION) {
                    System.exit(0); // Exit the application
                }
        	}
        });
        ExitButton.setBounds(430, 16, 89, 23);
        panel_1_2.add(ExitButton);
        
        // Set the preferred size of the container panel to accommodate all components
        containerPanel.setPreferredSize(new Dimension(700, 1200));
    }
}