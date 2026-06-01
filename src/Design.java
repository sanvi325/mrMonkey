import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.*;
import java.io.File;

public class Design implements ActionListener {
    private JButton playButton;
    private JButton customButton;
    private JButton homeButton;
    private JFrame frame;
    private JButton [] questionButtons;
    private JButton questionText;
    private JTextField answerField;
    private JButton submitButton;
    private JButton backButton;
    private JButton nextButton;
    private JLabel pointsLabel;
    private String userinput;
    private int choice;
    private Color pink;
    private Color yellow;
    private Font grandstander;
    private ImageIcon [] monkeys;
    private ImageIcon [] objects;
    private JButton [] objectButtons;
    private JLabel monkeyLabel;
    private ImageIcon monkeyImage;
    private boolean[] ownedMonkeys = new boolean[8];
    int currentMonkey = 8;

    public Design() {
        initializeUIelements();

    }
    public void initializeUIelements() {
        frame = new JFrame();
        //create font
        try {
            grandstander = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new File("Grandstander/static/Grandstander-Regular.ttf")
            ).deriveFont(22f);
        } catch (Exception e) {
            e.printStackTrace();
        }

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.white);

        ImageIcon welcomeImage = new ImageIcon("welcomePage.jpeg");
        JLabel welcomeLabel = new JLabel(welcomeImage);

        //buttons 383*87
        Font buttonFont = new Font("Serif", Font.BOLD, 22);
        pink = new Color(0xF3798C);

        playButton = new RoundedButton("Learn", 30);
        playButton.setBounds(288, 236, 384, 87);
        playButton.setBackground(pink);
        playButton.setFont(grandstander);
        playButton.addActionListener(this);

        customButton = new RoundedButton("Customize", 30);
        customButton.setBounds(288, 335, 384, 87);
        customButton.setBackground(pink);
        customButton.setFont(grandstander);
        customButton.addActionListener(this);

        welcomeLabel.setLayout(null);
        welcomeLabel.add(playButton);
        welcomeLabel.add(customButton);
        mainPanel.add(welcomeLabel, BorderLayout.CENTER);


        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(960, 540);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    public void learnSetup(){
        JPanel learnPanel = new JPanel();
        learnPanel.setLayout(null);

        ImageIcon learnImage = new ImageIcon("learnSetup1.jpeg");
        JLabel learn = new JLabel(learnImage);
        learn.setLayout(null);
        learn.setBounds(0, 0, 960, 540);

        homeButton = new RoundedButton("Home", 30);
        homeButton.setBounds(10, 10, 200, 40);
        homeButton.addActionListener(this);
        homeButton.setFont(grandstander.deriveFont(22f));

        yellow = new Color(0xFFEC88);
        homeButton.setBackground(Color.pink);

        //questionButtons
        questionButtons = new JButton[5];

        questionButtons[0] = new RoundedButton("Addition", 30);
        questionButtons[0].setBounds(183, 225, 280, 66);

        questionButtons[1] = new RoundedButton("Subtraction", 30);
        questionButtons[1].setBounds(498, 225, 280, 66);

        questionButtons[2] = new RoundedButton("Multiplication", 30);
        questionButtons[2].setBounds(183, 312, 280, 66);

        questionButtons[3] = new RoundedButton("Division", 30);
        questionButtons[3].setBounds(498, 312, 280, 66);

        questionButtons[4] = new RoundedButton("Random", 30);
        questionButtons[4].setBounds(336, 410, 280, 66);

        for (int i = 0; i < questionButtons.length; i++) {
            questionButtons[i].setBackground(pink);
            questionButtons[i].setFont(grandstander.deriveFont(22f));
            questionButtons[i].addActionListener(this);
            learn.add(questionButtons[i]);
        }

        learn.add(homeButton);
        learnPanel.add(learn);
        frame.setContentPane(learnPanel);

        frame.revalidate();
        frame.repaint();
    }
    public void learnSetup2(){
        JPanel learnPanel = new JPanel();
        ImageIcon learnSetup2 = new ImageIcon("questionBackground.jpeg");
        learnPanel.setLayout(null);

        JLabel learn = new JLabel(learnSetup2);

        learn.setLayout(null);
        learn.setBounds(0, 0, 960, 540);

        homeButton = new RoundedButton("Home", 30);
        homeButton.setBounds(10, 10, 200, 40);
        homeButton.setBackground(Color.pink);
        homeButton.addActionListener(this);
        homeButton.setFont(grandstander.deriveFont(22f));

        questionText = new RoundedButton("Question Text",30);
        questionText.setBackground(yellow);
        questionText.setFont(grandstander.deriveFont(50f));
        questionText.setText("");
        questionText.setBounds(182, 62, 600, 154);

        Color green = new Color(0x55AC38);
        Color lightYellow = new Color(0xFFF0B0);

        answerField = new JTextField();
        answerField.setBackground(lightYellow);
        answerField.setFont(grandstander.deriveFont(22f));
        answerField.setBounds(250, 228, 460, 70);

        submitButton = new RoundedButton("Submit", 30);
        submitButton.setBounds(250, 310, 460, 70);
        submitButton.setFont(grandstander.deriveFont(22f));
        submitButton.addActionListener(this);
        submitButton.setBackground(green);

        backButton = new RoundedButton("Back", 30);
        backButton.setBounds(220, 10, 200, 40);
        backButton.addActionListener(this);
        backButton.setFont(grandstander.deriveFont(22f));
        backButton.setBackground(Color.pink);

        nextButton = new RoundedButton("Next", 30);
        nextButton.setBounds(250, 310, 460, 70);
        nextButton.addActionListener(this);
        nextButton.setBackground(green);
        nextButton.setVisible(false);
        nextButton.setFont(grandstander.deriveFont(22f));

        pointsLabel = new JLabel("Points:" + Setup.getPoints());
        pointsLabel.setFont(grandstander.deriveFont(22f));
        pointsLabel.setBounds(720, 10, 200, 40);

        learn.add(questionText);
        learn.add(homeButton);
        learn.add(answerField);
        learn.add(submitButton);
        learn.add(backButton);
        learn.add(nextButton);
        learn.add(pointsLabel);

        learnPanel.add(learn);

        frame.setContentPane(learnPanel);
        frame.revalidate();
        frame.repaint();

    }

    public void createMonkeyImageIcons(){
        monkeys = new ImageIcon[9];
        //monkeys[0] = new ImageIcon("regularMonkey.png");
        monkeys[0] = new ImageIcon("bananaMonkey.png");
        monkeys[1] = new ImageIcon("scarfMonkey.png");
        monkeys[2] = new ImageIcon("monacleMonkey.png");
        monkeys[3] = new ImageIcon("hatMonkey.png");
        monkeys[4] = new ImageIcon("wandMonkey.png");
        monkeys[5] = new ImageIcon("flowerCrownMonkey.png");
        monkeys[6] = new ImageIcon("silverCrownMonkey.png");
        monkeys[7] = new ImageIcon("goldCrownMonkey.png");
        monkeys[8] = new ImageIcon("regularMonkey.png");
    }

    public void createObjectIcons(){
        objects = new ImageIcon[8];
        objects[0] =  new ImageIcon("banana.png");
        objects[1] = new ImageIcon("scarf.png");
        objects[2] =  new ImageIcon("monacle.png");
        objects[3] =  new ImageIcon("hat.png");
        objects[4] =  new ImageIcon("wand.png");
        objects[5] =  new ImageIcon("flowerCrown.png");
        objects[6] =  new ImageIcon("silverCrown.png");
        objects[7] =  new ImageIcon("goldCrown.png");
    }

    public void customSetup(){
        JPanel customPanel = new JPanel();
        customPanel.setLayout(null);

        ImageIcon customSetup = new ImageIcon("customBackground.jpeg");
        JLabel custom = new JLabel(customSetup);
        custom.setLayout(null);
        custom.setBounds(0, 0, 960, 540);

        createMonkeyImageIcons();
        createObjectIcons();

        monkeyImage = monkeys[currentMonkey];

        Image scaled = monkeyImage.getImage().getScaledInstance(342, 410, Image.SCALE_SMOOTH);
        monkeyLabel = new JLabel();

        monkeyLabel.setBounds(25, 101, 342, 410);
        monkeyLabel.setIcon(new ImageIcon(scaled));

        pointsLabel = new JLabel("Points:" + Setup.getPoints());
        pointsLabel.setFont(grandstander.deriveFont(22f));
        pointsLabel.setBounds(720, 10, 200, 40);

        JPanel objectPanel = new JPanel();
        objectPanel.setOpaque(false);
        objectPanel.setLayout(new GridLayout(2,4,7,7));
        objectButtons = new JButton[objects.length];

        for(int i = 0; i < objects.length; i++){
            objectButtons[i] = new JButton();
            if (ownedMonkeys[i]==true) {
                objectButtons[i].setEnabled(false);
            }
            Image img = objects[i].getImage();
            Image scaled1 = img.getScaledInstance(122, 216, Image.SCALE_SMOOTH);
            objectButtons[i].setIcon(new ImageIcon(scaled1));

            //make button transparent
            objectButtons[i].setOpaque(false);
            objectButtons[i].setContentAreaFilled(false);
            objectButtons[i].setBorderPainted(false);
            objectButtons[i].setFocusPainted(false);

            objectButtons[i].addActionListener(this);

            objectPanel.add(objectButtons[i]);
        }

        homeButton = new RoundedButton("Home", 30);
        homeButton.setBounds(10, 5, 200, 40);
        homeButton.setBackground(Color.pink);
        homeButton.addActionListener(this);
        homeButton.setFont(grandstander.deriveFont(22f));

        objectPanel.setBounds(396, 43, 529, 466);
        custom.add(objectPanel);
        custom.add(homeButton);
        custom.add(monkeyLabel);
        custom.add(pointsLabel);

        customPanel.add(custom);
        frame.setContentPane(customPanel);
        frame.revalidate();
        frame.repaint();
    }

    public void objectButtonChecker(int monkeyIndex, String fileName){
        if(Setup.getPoints() >= Setup.monkeyGetPrice(monkeyIndex)){
            Setup.powerUp(monkeyIndex);
            Setup.spend(Setup.monkeyGetPrice(monkeyIndex));
            JOptionPane.showMessageDialog(frame, "You will now earn 2 times the points per question before");
            monkeyImage = new ImageIcon(fileName);
            Image scaled = monkeyImage.getImage().getScaledInstance(342, 410, Image.SCALE_SMOOTH);
            monkeyLabel.setIcon(new ImageIcon(scaled));
            objectButtons[monkeyIndex].setEnabled(false);
            ownedMonkeys[monkeyIndex] = true;
            currentMonkey = monkeyIndex;

            objectButtons[monkeyIndex].revalidate();
            objectButtons[monkeyIndex].repaint();
            monkeyLabel.revalidate();
            monkeyLabel.repaint();
        }
        else{
            JOptionPane.showMessageDialog(frame, "This costs " + Setup.monkeyGetPrice(monkeyIndex) +
                    " points\nYou do not have enough money. Keep playing!");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == playButton) {
            learnSetup();
            System.out.println("Learn button clicked");
        }

        if (e.getSource() == customButton) {
            System.out.println("Customize button clicked");
            customSetup();
        }
        if (objectButtons != null && objectButtons[0] != null && e.getSource() == objectButtons[0]) {
            objectButtonChecker(0, "bananaMonkey.png");
        }
        if (objectButtons != null && objectButtons[1] != null && e.getSource() == objectButtons[1]) {
            objectButtonChecker(1, "scarfMonkey.png");
        }
        if(objectButtons != null && objectButtons[2] != null && e.getSource() == objectButtons[2]){
            objectButtonChecker(2, "monacleMonkey.png");
        }
        if(objectButtons!=null && objectButtons[3] != null && e.getSource() == objectButtons[3]){
            objectButtonChecker(3, "hatMonkey.png");
        }
        if(objectButtons != null && objectButtons[4] != null && e.getSource() == objectButtons[4]){
            objectButtonChecker(4, "wandMonkey.png");
        }
        if(objectButtons != null && objectButtons[5] != null && e.getSource() == objectButtons[5]){
            objectButtonChecker(5, "flowerCrownMonkey.png");
        }
        if(objectButtons != null && objectButtons[6] != null && e.getSource() == objectButtons[6]){
            objectButtonChecker(6, "silverCrownMonkey.png");
        }
        if(objectButtons != null && objectButtons[7] != null && e.getSource() == objectButtons[7]){
            objectButtonChecker(7, "goldCrownMonkey.png");
        }
        if (e.getSource() == homeButton) {
            frame.getContentPane().removeAll();
            initializeUIelements();
            System.out.println("Home button clicked");
        }
        if (questionButtons != null && e.getSource() == questionButtons[0]) {
            choice = 0;
            String question = Setup.questionGenerator(choice);
            learnSetup2();
            questionText.setText(question);
        }
        if (questionButtons != null && e.getSource() == questionButtons[1]) {
            choice = 1;
            String question = Setup.questionGenerator(choice);
            learnSetup2();
            questionText.setText(question);
        }
        if (questionButtons != null && e.getSource() == questionButtons[2]) {
            choice = 2;
            String question = Setup.questionGenerator(choice);
            learnSetup2();
            questionText.setText(question);
        }
        if (questionButtons != null && e.getSource() == questionButtons[3]) {
            choice = 3;
            String question = Setup.questionGenerator(choice);
            learnSetup2();
            questionText.setText(question);
        }
        if (questionButtons != null && e.getSource() == questionButtons[4]) {
            choice = 4;
            String question = Setup.questionGenerator(choice);
            learnSetup2();
            questionText.setText(question);
        }
        if (e.getSource() == submitButton) {
            userinput = answerField.getText();
            boolean answer = Setup.checkAnswer(Double.parseDouble(userinput));
            if (answer) {
                JOptionPane.showMessageDialog(frame,"Correct");
                Setup.addPoints();
                submitButton.setVisible(false);
                nextButton.setVisible(true);
            }
            else {
                JOptionPane.showMessageDialog(frame, "Incorrect");
            }
            pointsLabel.setText("Points: " + Setup.getPoints());

        }
        if (e.getSource() == backButton) {
            learnSetup();
        }
        if (e.getSource() == nextButton) {
            String question =  Setup.questionGenerator(choice);
            questionText.setText(question);

            answerField.setText("");
            answerField.requestFocus();

            nextButton.setVisible(false);
            submitButton.setVisible(true);
        }
    }
}
