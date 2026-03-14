import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HabitTrackerUI extends JFrame {

    HabitTracker tracker = new HabitTracker();

    DefaultListModel<JCheckBox> model = new DefaultListModel<>();
    JList<JCheckBox> habitList = new JList<>(model);

    JTextField habitInput = new JTextField(18);

    JProgressBar progressBar = new JProgressBar(0,100);

    JLabel percentLabel = new JLabel("Completion: 0%");
    JLabel statsLabel = new JLabel("Completed: 0 | Pending: 0");
    JLabel totalLabel = new JLabel("Total Habits: 0");

    JLabel statusLabel = new JLabel("Status: Ready");

    JLabel timeLabel = new JLabel();

    Color dustyPink = new Color(226,185,192);

    public HabitTrackerUI(){

        setTitle("Daily Habit Tracker");
        setSize(900,520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(dustyPink);
        setLayout(new BorderLayout());

        buildTopPanel();
        buildCenterPanel();
        buildRightPanel();
        buildBottomPanel();

        startClock();

        setVisible(true);
    }

    private void buildTopPanel(){

        JPanel top = new JPanel();
        top.setBackground(dustyPink);

        JLabel label = new JLabel("Enter Habit:");
        label.setForeground(Color.BLACK);
        label.setFont(new Font("Arial",Font.BOLD,16));

        JButton addButton = new JButton("Add Habit");

        styleButton(addButton);

        addButton.addActionListener(e -> addHabit());

        timeLabel.setForeground(Color.BLACK);
        timeLabel.setFont(new Font("Arial",Font.BOLD,14));

        top.add(label);
        top.add(habitInput);
        top.add(addButton);
        top.add(Box.createHorizontalStrut(40));
        top.add(timeLabel);

        add(top,BorderLayout.NORTH);
    }

    private void buildCenterPanel(){

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(dustyPink);
        center.setBorder(BorderFactory.createTitledBorder("Habit List"));

        habitList.setCellRenderer(new CheckBoxRenderer());
        habitList.setBackground(new Color(245,225,228));

        JScrollPane scroll = new JScrollPane(habitList);

        center.add(scroll,BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        buttons.setBackground(dustyPink);

        JButton complete = new JButton("Complete");
        JButton remove = new JButton("Remove");
        JButton clear = new JButton("Clear All");

        styleButton(complete);
        styleButton(remove);
        styleButton(clear);

        complete.addActionListener(e -> completeHabit());
        remove.addActionListener(e -> removeHabit());
        clear.addActionListener(e -> clearHabits());

        buttons.add(complete);
        buttons.add(remove);
        buttons.add(clear);

        center.add(buttons,BorderLayout.SOUTH);

        add(center,BorderLayout.CENTER);
    }

    private void buildRightPanel(){

        JPanel right = new JPanel();
        right.setBackground(dustyPink);
        right.setPreferredSize(new Dimension(260,0));

        right.setLayout(new BoxLayout(right,BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Progress Dashboard");
        title.setFont(new Font("Arial",Font.BOLD,18));
        title.setForeground(Color.BLACK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        progressBar.setStringPainted(true);

        percentLabel.setForeground(Color.BLACK);
        statsLabel.setForeground(Color.BLACK);
        totalLabel.setForeground(Color.BLACK);

        percentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        right.add(Box.createVerticalStrut(20));
        right.add(title);
        right.add(Box.createVerticalStrut(20));
        right.add(progressBar);
        right.add(Box.createVerticalStrut(20));
        right.add(percentLabel);
        right.add(Box.createVerticalStrut(10));
        right.add(statsLabel);
        right.add(Box.createVerticalStrut(10));
        right.add(totalLabel);

        add(right,BorderLayout.EAST);
    }

    private void buildBottomPanel(){

        JPanel bottom = new JPanel();
        bottom.setBackground(dustyPink);

        statusLabel.setForeground(Color.BLACK);

        bottom.add(statusLabel);

        add(bottom,BorderLayout.SOUTH);
    }

    private void styleButton(JButton b){

        b.setBackground(Color.WHITE);
        b.setForeground(Color.BLACK);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial",Font.BOLD,13));
    }

    private void addHabit(){

        String text = habitInput.getText();

        if(!text.isEmpty()){

            JCheckBox box = new JCheckBox(text);
            box.setBackground(new Color(245,225,228));
            box.setForeground(Color.BLACK);

            box.addActionListener(e -> updateProgress());

            model.addElement(box);

            habitInput.setText("");

            statusLabel.setText("Status: Habit added");

            updateProgress();
        }
    }

    private void completeHabit(){

        int index = habitList.getSelectedIndex();

        if(index!=-1){

            JCheckBox box = model.get(index);
            box.setSelected(true);

            updateProgress();

            statusLabel.setText("Status: Habit completed");
        }
    }

    private void removeHabit(){

        int index = habitList.getSelectedIndex();

        if(index!=-1){

            model.remove(index);

            updateProgress();

            statusLabel.setText("Status: Habit removed");
        }
    }

    private void clearHabits(){

        model.clear();

        updateProgress();

        statusLabel.setText("Status: All habits cleared");
    }

    private void updateProgress(){

        int total = model.size();
        int completed = 0;

        for(int i=0;i<model.size();i++){

            if(model.get(i).isSelected())
                completed++;
        }

        int pending = total - completed;

        int percent = 0;

        if(total>0)
            percent = (completed*100)/total;

        progressBar.setValue(percent);

        percentLabel.setText("Completion: "+percent+"%");
        statsLabel.setText("Completed: "+completed+" | Pending: "+pending);
        totalLabel.setText("Total Habits: "+total);
    }

    private void startClock(){

        Timer timer = new Timer(1000, e -> {

            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd MMM yyyy  HH:mm:ss");
            timeLabel.setText(LocalDateTime.now().format(format));

        });

        timer.start();
    }

    class CheckBoxRenderer implements ListCellRenderer<JCheckBox>{

        public Component getListCellRendererComponent(JList<? extends JCheckBox> list,
                                                      JCheckBox value,
                                                      int index,
                                                      boolean isSelected,
                                                      boolean cellHasFocus){

            value.setBackground(new Color(245,225,228));
            value.setForeground(Color.BLACK);
            return value;
        }
    }
}
