/**
 * The GymGUI class represents the main graphical user interface for the Gym Management System.
 * It handles screen navigation using CardLayout, allowing users to switch between home screen,
 * regular member management, and premium member management interfaces. The class manages
 * member data storage, input validation, and file I/O operations. It provides functionality
 * for adding members, marking attendance, upgrading plans, processing payments, and system
 * maintenance tasks like data clearing and file operations.
 * 
 * Key features include:
 * - Interactive forms for member registration
 * - Attendance tracking and membership status management
 * - Plan upgrades for regular members
 * - Payment processing for premium members
 * - Data persistence through file storage/retrieval
 * 
 * @author Sukrish Shrestha
 * @version 14 May, 2025
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;


public class GymGUI  {
    private JFrame mainFrame;
    private JPanel contentPanel;
    private CardLayout screenNavigation;
    private ArrayList<GymMember> allMembers = new ArrayList<>();
    /**
     * Constructs the main GUI window for the Gym Management System.
     * Initializes the frame, sets up the CardLayout for screen navigation,
     * creates the home screen, regular/premium member screens, and adds them
     * to the content panel. Configures window properties and visibility.
    */ 
   
    public GymGUI() {
        mainFrame = new JFrame("Gym Management System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(900, 1000);
        
        screenNavigation = new CardLayout();
        contentPanel = new JPanel(screenNavigation);
        
        createHomeScreen();
        createRegularMemberScreen();
        createPremiumMemberScreen();
        
        mainFrame.add(contentPanel);
        mainFrame.setVisible(true);
    }
    /**  
     * Creates the home screen panel with a title and navigation buttons.  
     * Includes buttons to switch to the Regular Member or Premium Member screens.  
     * Configures layout, padding, and button action listeners for navigation.  
     */   
    private void createHomeScreen() {
        JPanel homeScreen = new JPanel(new BorderLayout());
        homeScreen.setBorder(BorderFactory.createEmptyBorder(100, 200, 100, 200));

        JLabel title = new JLabel("Gym Management System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        homeScreen.add(title, BorderLayout.NORTH);
        
        mainFrame.setSize(800, 500);
        
        JPanel buttonArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 40));
        
        JButton regularMemberBtn = new JButton("Regular Member");
        JButton premiumMemberBtn = new JButton("Premium Member");
        
        regularMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                screenNavigation.show(contentPanel, "Regular");
            }
        });
        
        premiumMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                screenNavigation.show(contentPanel, "Premium");
            }
        });

        buttonArea.add(regularMemberBtn);
        buttonArea.add(premiumMemberBtn);
        homeScreen.add(buttonArea, BorderLayout.CENTER);
        
        contentPanel.add(homeScreen, "Home");
    }
    /**  
     * Creates the Regular Member screen with sections for adding members,  
     * performing actions (attendance, activation), managing plans, and system tools.  
     * Adds input forms, buttons, and a back-to-home navigation button.  
     */ 
    private void createRegularMemberScreen() {
        JPanel regularScreen = new JPanel();
        regularScreen.setLayout(new BoxLayout(regularScreen, BoxLayout.Y_AXIS));
        regularScreen.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainFrame.setSize(900, 1000);

        JPanel addMemberSection = createRegularMemberForm();
        regularScreen.add(addMemberSection);
        regularScreen.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel memberActionsSection = createMemberActionsForm();
        regularScreen.add(memberActionsSection);
        regularScreen.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel plansSection = createPlansForm();
        regularScreen.add(plansSection);
        regularScreen.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel systemSection = createSystemToolsForm();
        regularScreen.add(systemSection);
        
        JButton backBtn = new JButton("Back to Home");
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                screenNavigation.show(contentPanel, "Home");
            }
        });
        regularScreen.add(Box.createRigidArea(new Dimension(0, 20)));
        regularScreen.add(backBtn);
        
        contentPanel.add(regularScreen, "Regular");
    }
    /**
     * Builds the form panel for adding a Regular Member.  
     * Includes input fields for ID, name, contact details, gender, dates,  
     * referral source, and a non-editable price display. Validates input,  
     * checks for duplicate IDs, and adds the member to the list on confirmation.  
     * @return JPanel containing the form components and submission button.  
     */ 
    private JPanel createRegularMemberForm() {
        JPanel formPanel = new JPanel();
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Regular Member"));
        formPanel.setLayout(new GridLayout(0, 2, 10, 10));
        formPanel.setMaximumSize(new Dimension(800, 300));

        JTextField memberIdInput = new JTextField();
        JTextField fullNameInput = new JTextField();
        JTextField addressInput = new JTextField();
        JTextField phoneNumberInput = new JTextField();
        JTextField emailAddressInput = new JTextField();

        JRadioButton maleOption = new JRadioButton("Male");
        JRadioButton femaleOption = new JRadioButton("Female");
        ButtonGroup genderOptions = new ButtonGroup();
        genderOptions.add(maleOption);
        genderOptions.add(femaleOption);
        JPanel genderSelection = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderSelection.add(maleOption);
        genderSelection.add(femaleOption);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) days[i] = String.valueOf(i+1);
        
        JComboBox<String> birthDaySelect = new JComboBox<>(days);
        JComboBox<String> startDaySelect = new JComboBox<>(days);
        
        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        JComboBox<String> birthMonthSelect = new JComboBox<>(months);
        JComboBox<String> startMonthSelect = new JComboBox<>(months);
        
        String[] years = new String[60];
        for (int i = 0; i < 60; i++) years[i] = String.valueOf(2025-i);
        JComboBox<String> birthYearSelect = new JComboBox<>(years);
        JComboBox<String> startYearSelect = new JComboBox<>(years);

        JPanel birthDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        birthDatePanel.add(birthDaySelect);
        birthDatePanel.add(birthMonthSelect);
        birthDatePanel.add(birthYearSelect);

        JPanel startDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        startDatePanel.add(startDaySelect);
        startDatePanel.add(startMonthSelect);
        startDatePanel.add(startYearSelect);

        JTextField referralSourceInput = new JTextField();
        JTextField priceDisplay = new JTextField("6500");
        priceDisplay.setEditable(false);

        formPanel.add(new JLabel("Member ID:"));
        formPanel.add(memberIdInput);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(fullNameInput);
        formPanel.add(new JLabel("Location:"));
        formPanel.add(addressInput);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneNumberInput);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailAddressInput);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderSelection);
        formPanel.add(new JLabel("Date of Birth:"));
        formPanel.add(birthDatePanel);
        formPanel.add(new JLabel("Membership Start:"));
        formPanel.add(startDatePanel);
        formPanel.add(new JLabel("Referral Source:"));
        formPanel.add(referralSourceInput);
        formPanel.add(new JLabel("Plan Price:"));
        formPanel.add(priceDisplay);
        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));

        JButton addRegularMemberBtn = new JButton("Add Regular Member");
        addRegularMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(memberIdInput.getText());
                    String name = fullNameInput.getText();
                    String location = addressInput.getText();
                    String phone = phoneNumberInput.getText();
                    String email = emailAddressInput.getText();
                    String gender = maleOption.isSelected() ? "Male" : "Female";
                    String dob = birthDaySelect.getSelectedItem() + " " + birthMonthSelect.getSelectedItem() + " " + birthYearSelect.getSelectedItem();
                    String startDate = startDaySelect.getSelectedItem() + " " + startMonthSelect.getSelectedItem() + " " + startYearSelect.getSelectedItem();
                    String referral = referralSourceInput.getText();

                    boolean idExists = false;
                    for (GymMember member : allMembers) {
                        if (member.getId() == id) {
                            idExists = true;
                            break;
                        }
                    }
                    
                    if (idExists) {
                        JOptionPane.showMessageDialog(mainFrame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        RegularMember newMember = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referral);
                        allMembers.add(newMember);
                        JOptionPane.showMessageDialog(mainFrame, "Regular member added successfully!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        formPanel.add(addRegularMemberBtn);

        return formPanel;
    }
    /**
     * Creates the Member Actions panel for Regular Members.  
     * Provides input for member ID and buttons to mark attendance,  
     * activate/deactivate membership, or revert membership status.  
     * Validates ID existence and handles errors for invalid inputs.  
     * @return JPanel containing action components.  
     */
    private JPanel createMemberActionsForm() {
        JPanel actionPanel = new JPanel();
        actionPanel.setBorder(BorderFactory.createTitledBorder("Member Actions"));
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setMaximumSize(new Dimension(800, 150));

        JPanel idInputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idInputPanel.add(new JLabel("Member ID:"));
        JTextField actionIdInput = new JTextField(10);
        idInputPanel.add(actionIdInput);
        
        JPanel reasonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        reasonPanel.add(new JLabel("Removal Reason:"));
        JTextField reasonInput = new JTextField(20);
        reasonPanel.add(reasonInput);
        
        JButton markAttendanceBtn = new JButton("Mark Attendance");
        idInputPanel.add(markAttendanceBtn);
        
        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton activateMembershipBtn = new JButton("Activate Membership");
        JButton deactivateMembershipBtn = new JButton("Deactivate Membership");
        JButton revertMembershipBtn = new JButton("Revert Membership");
        actionButtons.add(activateMembershipBtn);
        actionButtons.add(deactivateMembershipBtn);
        actionButtons.add(revertMembershipBtn);

        markAttendanceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member.getId() == searchId) {
                            if (member.isActiveStatus()) {
                                member.markAttendance();
                                JOptionPane.showMessageDialog(mainFrame, "Attendance marked for member: " + searchId);
                            } else {
                                JOptionPane.showMessageDialog(mainFrame, "Member is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        activateMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member.getId() == searchId) {
                            member.activateMembership();
                            JOptionPane.showMessageDialog(mainFrame, "Membership activated for: " + searchId);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        deactivateMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member.getId() == searchId) {
                            member.deactivateMembership();
                            JOptionPane.showMessageDialog(mainFrame, "Membership deactivated for: " + searchId);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        revertMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    String reason = reasonInput.getText();
                    for (GymMember member : allMembers) {
                        if (member instanceof RegularMember && member.getId() == searchId) {
                            ((RegularMember)member).revertRegularMember(reason);
                            JOptionPane.showMessageDialog(mainFrame, "Regular member reverted: " + searchId);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Regular member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        actionPanel.add(idInputPanel);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        actionPanel.add(reasonPanel);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        actionPanel.add(actionButtons);

        return actionPanel;
    }
    /** 
     * Builds the Plan Management panel for Regular Members.  
     * Allows selecting a plan (Basic/Standard/Deluxe), displays the price,  
     * and upgrades the member's plan if eligible (active status and attendance limit met).  
     * @return JPanel containing plan selection and upgrade functionality.  
     */
    private JPanel createPlansForm() {
        JPanel planPanel = new JPanel();
        planPanel.setBorder(BorderFactory.createTitledBorder("Member Plans"));
        planPanel.setLayout(new BoxLayout(planPanel, BoxLayout.Y_AXIS));
        planPanel.setMaximumSize(new Dimension(800, 120));

        JPanel planContent = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        planContent.add(new JLabel("Member ID:"));
        JTextField planIdInput = new JTextField(10);
        planContent.add(planIdInput);
        
        planContent.add(new JLabel("Select Plan:"));
        JComboBox<String> planOptions = new JComboBox<>(new String[]{"Basic","Standard","Deluxe"});
        planContent.add(planOptions);
        
        JTextField priceDisplay = new JTextField(10);
        priceDisplay.setEditable(false);
        planContent.add(new JLabel("Price:"));
        planContent.add(priceDisplay);
        
        JButton upgradePlanBtn = new JButton("Upgrade Plan");
        planContent.add(upgradePlanBtn);

        planOptions.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = (String) planOptions.getSelectedItem();
                switch (selectedPlan.toLowerCase()) {
                    case "basic":
                        priceDisplay.setText("6500");
                        break;
                    case "standard":
                        priceDisplay.setText("12500");
                        break;
                    case "deluxe":
                        priceDisplay.setText("18500");
                        break;
                }
            }
        });

        upgradePlanBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(planIdInput.getText());
                    String newPlan = (String) planOptions.getSelectedItem();
                    for (GymMember member : allMembers) {
                        if (member instanceof RegularMember && member.getId() == searchId) {
                            if (member.isActiveStatus()) {
                                String result = ((RegularMember)member).upgradePlan(newPlan.toLowerCase());
                                JOptionPane.showMessageDialog(mainFrame, result);
                            } else {
                                JOptionPane.showMessageDialog(mainFrame, "Member is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Regular member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        planPanel.add(planContent);
        return planPanel;
    }
    /**  
     * Creates the System Tools panel with buttons for data management.  
     * Includes options to display all members, clear data, save to a file,  
     * or read from a saved file. Handles file I/O operations and error reporting.  
     * @return JPanel containing system action buttons.  
     */  
    private JPanel createSystemToolsForm() {
        JPanel toolsPanel = new JPanel();
        toolsPanel.setBorder(BorderFactory.createTitledBorder("System Actions"));
        toolsPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        toolsPanel.setMaximumSize(new Dimension(800, 80));

        JButton displayBtn = new JButton("Display");
        JButton clearBtn = new JButton("Clear");
        JButton saveBtn = new JButton("Save to File");
        JButton readBtn = new JButton("Read from File");

        displayBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (allMembers.isEmpty()) {
                    JOptionPane.showMessageDialog(mainFrame, "No members to display!", "Information", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                
                StringBuilder memberInfo = new StringBuilder();
                for (GymMember member : allMembers) {
                    memberInfo.append("ID: ").append(member.getId()).append("\n");
                    memberInfo.append("Name: ").append(member.getName()).append("\n");
                    if (member instanceof RegularMember) {
                        memberInfo.append("Type: Regular\n");
                        memberInfo.append("Plan: ").append(((RegularMember)member).getPlan()).append("\n");
                    } else if (member instanceof PremiumMember) {
                        memberInfo.append("Type: Premium\n");
                        memberInfo.append("Trainer: ").append(((PremiumMember)member).getPersonalTrainer()).append("\n");
                    }
                    memberInfo.append("Status: ").append(member.isActiveStatus() ? "Active" : "Inactive").append("\n\n");
                }
                
                JTextArea displayArea = new JTextArea(memberInfo.toString());
                displayArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(displayArea);
                scrollPane.setPreferredSize(new Dimension(400, 300));
                JOptionPane.showMessageDialog(mainFrame, scrollPane, "Member List", JOptionPane.PLAIN_MESSAGE);
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                allMembers.clear();
                                JOptionPane.showMessageDialog(mainFrame, "All data cleared!", "Information", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        saveBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    File file = new File("MemberDetails.txt");
                    BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            
                    writer.write(String.format("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n",
                            "ID", "Name", "Location", "Phone", "Email", "Membership Start Date",
                            "Plan", "Price", "Attendance", "Loyalty Points", "Active Status",
                            "Full Payment", "Discount Amount", "Net Amount Paid"));
            
                    for (GymMember member : allMembers) {
                        if (member instanceof RegularMember) {
                            RegularMember regMember = (RegularMember) member;
                            writer.write(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10s %-15s %-15s %-15s\n",
                                    regMember.getId(), regMember.getName(), regMember.getLocation(),
                                    regMember.getPhone(), regMember.getEmail(), regMember.getMembershipStartDate(),
                                    regMember.getPlan(), regMember.getPrice(), regMember.getAttendance(),
                                    regMember.getLoyaltyPoints(), regMember.isActiveStatus(), "N/A", "N/A", "N/A"));
                        } else if (member instanceof PremiumMember) {
                            PremiumMember premMember = (PremiumMember) member;
                            writer.write(String.format("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10s %-15s %-15.2f %-15.2f\n",
                                    premMember.getId(), premMember.getName(), premMember.getLocation(),
                                    premMember.getPhone(), premMember.getEmail(), premMember.getMembershipStartDate(),
                                    "Premium", premMember.getPremiumCharge(), premMember.getAttendance(),
                                    premMember.getLoyaltyPoints(), premMember.isActiveStatus(),
                                    premMember.isFullPayment(), premMember.getDiscountAmount(), premMember.getPaidAmount()));
                        }
                    }
            
                    writer.close();
                    JOptionPane.showMessageDialog(mainFrame, "Data saved to MemberDetails.txt successfully!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error saving data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        readBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    File file = new File("MemberDetails.txt");
                    if (!file.exists()) {
                        JOptionPane.showMessageDialog(mainFrame, "No saved data file found!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
            
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    StringBuilder content = new StringBuilder();
            
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                    reader.close();
            
                    JFrame displayFrame = new JFrame("Member Details");
                    displayFrame.setSize(900, 600);
                    JTextArea textArea = new JTextArea(content.toString());
                    textArea.setEditable(false);
                    JScrollPane scrollPane = new JScrollPane(textArea);
                    displayFrame.add(scrollPane);
                    displayFrame.setVisible(true);
            
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error reading data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        toolsPanel.add(displayBtn);
        toolsPanel.add(clearBtn);
        toolsPanel.add(saveBtn);
        toolsPanel.add(readBtn);

        return toolsPanel;
    }
    /** 
     * Creates the Premium Member screen with sections for member registration,  
     * actions (attendance, activation), payment processing, and system tools.  
     * Adds input forms, payment fields, and a back-to-home navigation button.  
     */  
    private void createPremiumMemberScreen() {
        JPanel premiumScreen = new JPanel();
        premiumScreen.setLayout(new BoxLayout(premiumScreen, BoxLayout.Y_AXIS));
        premiumScreen.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainFrame.setSize(900, 1000);

        JPanel addMemberSection = createPremiumMemberForm();
        premiumScreen.add(addMemberSection);
        premiumScreen.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel memberActionsSection = createPremiumActionsForm();
        premiumScreen.add(memberActionsSection);
        premiumScreen.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel paymentSection = createPaymentForm();
        premiumScreen.add(paymentSection);
        premiumScreen.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel systemSection = createSystemToolsForm();
        premiumScreen.add(systemSection);
        
        JButton backBtn = new JButton("Back to Home");
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                screenNavigation.show(contentPanel, "Home");
            }
        });
        premiumScreen.add(Box.createRigidArea(new Dimension(0, 20)));
        premiumScreen.add(backBtn);
        
        contentPanel.add(premiumScreen, "Premium");
    }
    /**  
     * Builds the form panel for adding a Premium Member.  
     * Includes input fields for ID, name, contact details, gender, dates,  
     * personal trainer, and a non-editable premium charge display.  
     * Validates input and adds the member to the list on confirmation.  
     * @return JPanel containing the form components and submission button.  
     */ 
    private JPanel createPremiumMemberForm() {
        JPanel formPanel = new JPanel();
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Premium Member"));
        formPanel.setLayout(new GridLayout(0, 2, 10, 10));
        formPanel.setMaximumSize(new Dimension(800, 300));

        JTextField memberIdInput = new JTextField();
        JTextField fullNameInput = new JTextField();
        JTextField addressInput = new JTextField();
        JTextField phoneNumberInput = new JTextField();
        JTextField emailAddressInput = new JTextField();

        JRadioButton maleOption = new JRadioButton("Male");
        JRadioButton femaleOption = new JRadioButton("Female");
        ButtonGroup genderOptions = new ButtonGroup();
        genderOptions.add(maleOption);
        genderOptions.add(femaleOption);
        JPanel genderSelection = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderSelection.add(maleOption);
        genderSelection.add(femaleOption);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) days[i] = String.valueOf(i+1);
        
        JComboBox<String> birthDaySelect = new JComboBox<>(days);
        JComboBox<String> startDaySelect = new JComboBox<>(days);
        
        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        JComboBox<String> birthMonthSelect = new JComboBox<>(months);
        JComboBox<String> startMonthSelect = new JComboBox<>(months);
        
        String[] years = new String[60];
        for (int i = 0; i < 60; i++) years[i] = String.valueOf(2025-i);
        JComboBox<String> birthYearSelect = new JComboBox<>(years);
        JComboBox<String> startYearSelect = new JComboBox<>(years);

        JPanel birthDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        birthDatePanel.add(birthDaySelect);
        birthDatePanel.add(birthMonthSelect);
        birthDatePanel.add(birthYearSelect);

        JPanel startDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        startDatePanel.add(startDaySelect);
        startDatePanel.add(startMonthSelect);
        startDatePanel.add(startYearSelect);

        JTextField trainerNameInput = new JTextField();
        JTextField chargeDisplay = new JTextField("50000");
        chargeDisplay.setEditable(false);

        formPanel.add(new JLabel("Member ID:"));
        formPanel.add(memberIdInput);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(fullNameInput);
        formPanel.add(new JLabel("Location:"));
        formPanel.add(addressInput);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneNumberInput);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailAddressInput);
        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderSelection);
        formPanel.add(new JLabel("Date of Birth:"));
        formPanel.add(birthDatePanel);
        formPanel.add(new JLabel("Membership Start:"));
        formPanel.add(startDatePanel);
        formPanel.add(new JLabel("Personal Trainer:"));
        formPanel.add(trainerNameInput);
        formPanel.add(new JLabel("Premium Charge:"));
        formPanel.add(chargeDisplay);
        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));

        JButton addPremiumMemberBtn = new JButton("Add Premium Member");
        addPremiumMemberBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(memberIdInput.getText());
                    String name = fullNameInput.getText();
                    String location = addressInput.getText();
                    String phone = phoneNumberInput.getText();
                    String email = emailAddressInput.getText();
                    String gender = maleOption.isSelected() ? "Male" : "Female";
                    String dob = birthDaySelect.getSelectedItem() + " " + birthMonthSelect.getSelectedItem() + " " + birthYearSelect.getSelectedItem();
                    String startDate = startDaySelect.getSelectedItem() + " " + startMonthSelect.getSelectedItem() + " " + startYearSelect.getSelectedItem();
                    String trainer = trainerNameInput.getText();

                    boolean idExists = false;
                    for (GymMember member : allMembers) {
                        if (member.getId() == id) {
                            idExists = true;
                            break;
                        }
                    }
                    
                    if (idExists) {
                        JOptionPane.showMessageDialog(mainFrame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        PremiumMember newMember = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, trainer);
                        allMembers.add(newMember);
                        JOptionPane.showMessageDialog(mainFrame, "Premium member added successfully!");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        formPanel.add(addPremiumMemberBtn);

        return formPanel;
    }
    /**
     * Creates the Member Actions panel for Premium Members.  
     * Provides input for member ID and buttons to mark attendance,  
     * activate/deactivate membership, or revert membership status.  
     * Validates ID existence and handles errors for invalid inputs.  
     * @return JPanel containing action components.  
     */ 
    private JPanel createPremiumActionsForm() {
        JPanel actionPanel = new JPanel();
        actionPanel.setBorder(BorderFactory.createTitledBorder("Member Actions"));
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setMaximumSize(new Dimension(800, 100));

        JPanel idInputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idInputPanel.add(new JLabel("Member ID:"));
        JTextField actionIdInput = new JTextField(10);
        idInputPanel.add(actionIdInput);
        
        JButton markAttendanceBtn = new JButton("Mark Attendance");
        idInputPanel.add(markAttendanceBtn);
        
        JPanel actionButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton activateMembershipBtn = new JButton("Activate Membership");
        JButton deactivateMembershipBtn = new JButton("Deactivate Membership");
        JButton revertMembershipBtn = new JButton("Revert Membership");
        actionButtons.add(activateMembershipBtn);
        actionButtons.add(deactivateMembershipBtn);
        actionButtons.add(revertMembershipBtn);

        markAttendanceBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member instanceof PremiumMember && member.getId() == searchId) {
                            if (member.isActiveStatus()) {
                                member.markAttendance();
                                JOptionPane.showMessageDialog(mainFrame, "Attendance marked for member: " + searchId);
                            } else {
                                JOptionPane.showMessageDialog(mainFrame, "Member is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        activateMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member.getId() == searchId) {
                            member.activateMembership();
                            JOptionPane.showMessageDialog(mainFrame, "Membership activated for: " + searchId);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        deactivateMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member.getId() == searchId) {
                            member.deactivateMembership();
                            JOptionPane.showMessageDialog(mainFrame, "Membership deactivated for: " + searchId);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        revertMembershipBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(actionIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member instanceof PremiumMember && member.getId() == searchId) {
                            ((PremiumMember)member).revertPremiumMember();
                            JOptionPane.showMessageDialog(mainFrame, "Premium member reverted: " + searchId);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        actionPanel.add(idInputPanel);
        actionPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        actionPanel.add(actionButtons);

        return actionPanel;
    }
    /** 
     * Builds the Payment panel for Premium Members.  
     * Allows calculating discounts based on full payment status and  
     * processing partial/full payments. Displays premium charge, discount,  
     * and remaining amount. Validates payment amounts and member existence.  
     * @return JPanel containing payment input fields and action buttons.  
     */  
    private JPanel createPaymentForm() {
        JPanel paymentPanel = new JPanel();
        paymentPanel.setBorder(BorderFactory.createTitledBorder("Financial Actions"));
        paymentPanel.setLayout(new BoxLayout(paymentPanel, BoxLayout.Y_AXIS));
        paymentPanel.setMaximumSize(new Dimension(800, 150));

        JPanel idInputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idInputPanel.add(new JLabel("Member ID:"));
        JTextField memberIdInput = new JTextField(10);
        idInputPanel.add(memberIdInput);
        
        JTextField chargeDisplay = new JTextField("50000");
        chargeDisplay.setEditable(false);
        idInputPanel.add(new JLabel("Premium Charge:"));
        idInputPanel.add(chargeDisplay);
        
        JTextField discountDisplay = new JTextField("0");
        discountDisplay.setEditable(false);
        idInputPanel.add(new JLabel("Discount:"));
        idInputPanel.add(discountDisplay);
        
        JButton calculateDiscountBtn = new JButton("Calculate Discount");
        idInputPanel.add(calculateDiscountBtn);
        
        JPanel amountPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        amountPanel.add(new JLabel("Amount:"));
        JTextField amountInput = new JTextField(10);
        amountPanel.add(amountInput);
        
        JButton payDueAmountBtn = new JButton("Pay Due Amount");
        amountPanel.add(payDueAmountBtn);

        calculateDiscountBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(memberIdInput.getText());
                    for (GymMember member : allMembers) {
                        if (member instanceof PremiumMember && member.getId() == searchId) {
                            ((PremiumMember)member).calculateDiscount();
                            discountDisplay.setText(String.valueOf(((PremiumMember)member).getDiscountAmount()));
                            if (((PremiumMember)member).getDiscountAmount() > 0) {
                                JOptionPane.showMessageDialog(mainFrame, "Discount available: " + ((PremiumMember)member).getDiscountAmount());
                            } else {
                                JOptionPane.showMessageDialog(mainFrame, "No discount available. Complete payment first.");
                            }
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(mainFrame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Invalid Member ID!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        payDueAmountBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int searchId = Integer.parseInt(memberIdInput.getText());
                    double amount = Double.parseDouble(amountInput.getText());
                    for (GymMember member : allMembers) {
                        if (member instanceof PremiumMember && member.getId() == searchId) {
                            String result = ((PremiumMember)member).payDueAmount(amount);
                            JOptionPane.showMessageDialog(mainFrame, result);
                            discountDisplay.setText(String.valueOf(((PremiumMember)member).getDiscountAmount()));
                            return;
                        }
                   JOptionPane.showMessageDialog(mainFrame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    } 
                }
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Please enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        paymentPanel.add(idInputPanel);
        paymentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        paymentPanel.add(amountPanel);

        return paymentPanel;
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new GymGUI();
            }
        });
    }
}





