import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class TaskManagerGUI extends JFrame {
    private final TaskManager manager;

    private final Color BACKGROUND = new Color(247, 247, 253);
    private final Color WHITE = Color.WHITE;
    private final Color PURPLE = new Color(112, 87, 230);
    private final Color DARK = new Color(42, 39, 66);
    private final Color MUTED = new Color(137, 135, 158);
    private final Color BORDER = new Color(235, 233, 245);
    private final Color GREEN = new Color(44, 166, 125);

    private JPanel taskListPanel;
    private JLabel totalValue;
    private JLabel pendingValue;
    private JLabel completedValue;
    private JProgressBar progressBar;
    private JLabel progressText;
    private JLabel pageTitle;
    private String currentFilter = "All Tasks";

    public TaskManagerGUI() {
        manager = new TaskManager();

        setTitle("DailyFlow - Daily Task Manager");
        setSize(1180, 760);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);
        add(createMainArea(), BorderLayout.CENTER);

        // A few sample tasks make the dashboard look alive on first launch.
        manager.addTask("Complete Java assignment", "High");
        manager.addTask("Review today's lecture notes", "Medium");
        manager.addTask("Practice coding for 30 minutes", "Low");

        refreshDashboard();
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(WHITE);
        sidebar.setPreferredSize(new Dimension(225, 0));
        sidebar.setBorder(new EmptyBorder(28, 20, 24, 20));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("✦  DailyFlow");
        logo.setFont(new Font("SansSerif", Font.BOLD, 23));
        logo.setForeground(PURPLE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);

        JLabel subtitle = new JLabel("YOUR PERSONAL PLANNER");
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 9));
        subtitle.setForeground(MUTED);
        subtitle.setBorder(new EmptyBorder(7, 3, 35, 0));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(subtitle);

        JLabel menuLabel = new JLabel("MENU");
        menuLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        menuLabel.setForeground(MUTED);
        menuLabel.setBorder(new EmptyBorder(0, 4, 12, 0));
        menuLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(menuLabel);

        addNavButton(sidebar, "▦", "All Tasks", true);
        addNavButton(sidebar, "◷", "Pending", false);
        addNavButton(sidebar, "✓", "Completed", false);

        sidebar.add(Box.createVerticalGlue());

        JPanel tip = new JPanel();
        tip.setBackground(new Color(246, 243, 255));
        tip.setBorder(new EmptyBorder(15, 13, 15, 13));
        tip.setLayout(new BoxLayout(tip, BoxLayout.Y_AXIS));
        tip.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tipIcon = new JLabel("✦  DAILY TIP");
        tipIcon.setFont(new Font("SansSerif", Font.BOLD, 10));
        tipIcon.setForeground(PURPLE);
        tip.add(tipIcon);

        JLabel tipText = new JLabel("<html>Small steps every day<br>lead to big results.</html>");
        tipText.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tipText.setForeground(DARK);
        tipText.setBorder(new EmptyBorder(9, 0, 0, 0));
        tip.add(tipText);
        sidebar.add(tip);

        JLabel version = new JLabel("DailyFlow  •  Java Swing");
        version.setFont(new Font("SansSerif", Font.PLAIN, 10));
        version.setForeground(MUTED);
        version.setBorder(new EmptyBorder(18, 0, 0, 0));
        version.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(version);

        return sidebar;
    }

    private void addNavButton(JPanel sidebar, String icon, String name, boolean selected) {
        JButton button = new JButton(icon + "    " + name);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setForeground(selected ? PURPLE : MUTED);
        button.setBackground(selected ? new Color(245, 242, 255) : WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(13, 13, 13, 10));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(e -> {
            currentFilter = name;
            pageTitle.setText(name);
            refreshTaskList();
            updateNavigationSelection(sidebar, name);
        });
        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(7));
    }

    private void updateNavigationSelection(JPanel sidebar, String selectedName) {
        for (Component component : sidebar.getComponents()) {
            if (component instanceof JButton) {
                JButton button = (JButton) component;
                boolean selected = button.getText().endsWith(selectedName);
                button.setForeground(selected ? PURPLE : MUTED);
                button.setBackground(selected ? new Color(245, 242, 255) : WHITE);
            }
        }
    }

    private JPanel createMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setOpaque(false);
        main.setBorder(new EmptyBorder(28, 32, 25, 32));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel greeting = new JLabel("GOOD DAY  ✨");
        greeting.setFont(new Font("SansSerif", Font.BOLD, 10));
        greeting.setForeground(PURPLE);

        pageTitle = new JLabel("All Tasks");
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 29));
        pageTitle.setForeground(DARK);
        pageTitle.setBorder(new EmptyBorder(5, 0, 3, 0));

        JLabel date = new JLabel(LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy")));
        date.setFont(new Font("SansSerif", Font.PLAIN, 12));
        date.setForeground(MUTED);

        heading.add(greeting);
        heading.add(pageTitle);
        heading.add(date);
        header.add(heading, BorderLayout.WEST);

        JButton addButton = new JButton("+  Add New Task");
        stylePrimaryButton(addButton);
        addButton.addActionListener(e -> showAddTaskDialog());
        header.add(addButton, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(27, 0, 0, 0));

        JPanel stats = new JPanel(new GridLayout(1, 3, 15, 0));
        stats.setOpaque(false);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 105));

        totalValue = new JLabel("0");
        pendingValue = new JLabel("0");
        completedValue = new JLabel("0");

        stats.add(createStatCard("TOTAL TASKS", totalValue, "▦", new Color(112, 87, 230)));
        stats.add(createStatCard("IN PROGRESS", pendingValue, "◷", new Color(232, 156, 65)));
        stats.add(createStatCard("COMPLETED", completedValue, "✓", GREEN));
        content.add(stats);

        JPanel progressCard = createWhiteCard();
        progressCard.setLayout(new BorderLayout(10, 8));
        progressCard.setBorder(new EmptyBorder(17, 20, 17, 20));
        progressCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 88));

        JPanel progressTop = new JPanel(new BorderLayout());
        progressTop.setOpaque(false);
        JLabel progressTitle = new JLabel("Your daily progress");
        progressTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
        progressTitle.setForeground(DARK);
        progressText = new JLabel("0% completed");
        progressText.setFont(new Font("SansSerif", Font.BOLD, 11));
        progressText.setForeground(PURPLE);
        progressTop.add(progressTitle, BorderLayout.WEST);
        progressTop.add(progressText, BorderLayout.EAST);

        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(0);
        progressBar.setStringPainted(false);
        progressBar.setForeground(PURPLE);
        progressBar.setBackground(new Color(239, 237, 247));
        progressBar.setBorderPainted(false);
        progressBar.setPreferredSize(new Dimension(100, 9));

        progressCard.add(progressTop, BorderLayout.NORTH);
        progressCard.add(progressBar, BorderLayout.CENTER);
        content.add(Box.createVerticalStrut(18));
        content.add(progressCard);

        JPanel taskHeader = new JPanel(new BorderLayout());
        taskHeader.setOpaque(false);
        taskHeader.setBorder(new EmptyBorder(24, 0, 12, 0));
        JLabel taskHeading = new JLabel("Your Tasks");
        taskHeading.setFont(new Font("SansSerif", Font.BOLD, 18));
        taskHeading.setForeground(DARK);
        JLabel taskHint = new JLabel("Stay focused. One task at a time.");
        taskHint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        taskHint.setForeground(MUTED);
        taskHeader.add(taskHeading, BorderLayout.WEST);
        taskHeader.add(taskHint, BorderLayout.EAST);
        content.add(taskHeader);

        taskListPanel = new JPanel();
        taskListPanel.setOpaque(false);
        taskListPanel.setLayout(new BoxLayout(taskListPanel, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(taskListPanel);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        content.add(scrollPane);

        main.add(content, BorderLayout.CENTER);
        return main;
    }

    private JPanel createStatCard(String title, JLabel value, String icon, Color accent) {
        JPanel card = createWhiteCard();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(15, 17, 13, 17));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 9));
        titleLabel.setForeground(MUTED);

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("SansSerif", Font.BOLD, 17));
        iconLabel.setForeground(accent);
        top.add(titleLabel, BorderLayout.WEST);
        top.add(iconLabel, BorderLayout.EAST);

        value.setFont(new Font("SansSerif", Font.BOLD, 27));
        value.setForeground(DARK);

        card.add(top, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        return card;
    }

    private JPanel createWhiteCard() {
        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                new EmptyBorder(10, 10, 10, 10)));
        return panel;
    }

    private void stylePrimaryButton(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(PURPLE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 18, 12, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void showAddTaskDialog() {
        JTextField taskField = new JTextField();
        taskField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        taskField.setPreferredSize(new Dimension(300, 38));

        JComboBox<String> priorityBox = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        priorityBox.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel form = new JPanel();
        form.setBackground(WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(new EmptyBorder(12, 8, 5, 8));

        JLabel taskLabel = new JLabel("Task name");
        taskLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        taskLabel.setForeground(DARK);
        JLabel priorityLabel = new JLabel("Priority");
        priorityLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        priorityLabel.setForeground(DARK);

        form.add(taskLabel);
        form.add(Box.createVerticalStrut(7));
        form.add(taskField);
        form.add(Box.createVerticalStrut(15));
        form.add(priorityLabel);
        form.add(Box.createVerticalStrut(7));
        form.add(priorityBox);

        int result = JOptionPane.showConfirmDialog(
                this, form, "Create a new task",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String title = taskField.getText().trim();
            String priority = (String) priorityBox.getSelectedItem();

            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a task name.",
                        "Missing task", JOptionPane.WARNING_MESSAGE);
            } else {
                manager.addTask(title, priority);
                currentFilter = "All Tasks";
                pageTitle.setText("All Tasks");
                refreshDashboard();
            }
        }
    }

    private void refreshDashboard() {
        totalValue.setText(String.valueOf(manager.getTotalTasks()));
        pendingValue.setText(String.valueOf(manager.getPendingTasks()));
        completedValue.setText(String.valueOf(manager.getCompletedTasks()));

        int total = manager.getTotalTasks();
        int completed = manager.getCompletedTasks();
        int percent = total == 0 ? 0 : (completed * 100 / total);

        progressBar.setValue(percent);
        progressText.setText(percent + "% completed");
        refreshTaskList();
    }

    private void refreshTaskList() {
        taskListPanel.removeAll();
        ArrayList<Task> tasks = manager.getAllTasks();
        int shown = 0;

        for (Task task : tasks) {
            boolean shouldShow =
                    currentFilter.equals("All Tasks")
                    || (currentFilter.equals("Pending") && !task.isCompleted())
                    || (currentFilter.equals("Completed") && task.isCompleted());

            if (shouldShow) {
                taskListPanel.add(createTaskRow(task));
                taskListPanel.add(Box.createVerticalStrut(10));
                shown++;
            }
        }

        if (shown == 0) {
            JLabel empty = new JLabel("No tasks here. Click + Add New Task to get started.");
            empty.setFont(new Font("SansSerif", Font.PLAIN, 13));
            empty.setForeground(MUTED);
            empty.setBorder(new EmptyBorder(25, 10, 25, 10));
            taskListPanel.add(empty);
        }

        taskListPanel.revalidate();
        taskListPanel.repaint();
    }

    private JPanel createTaskRow(Task task) {
        JPanel row = createWhiteCard();
        row.setLayout(new BorderLayout(12, 0));
        row.setBorder(new EmptyBorder(13, 15, 13, 13));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 68));

        JCheckBox doneBox = new JCheckBox();
        doneBox.setSelected(task.isCompleted());
        doneBox.setBackground(WHITE);
        doneBox.setFocusPainted(false);
        doneBox.addActionListener(e -> {
            manager.markTaskCompleted(task.getId(), doneBox.isSelected());
            refreshDashboard();
        });

        JLabel title = new JLabel(task.getTitle());
        title.setFont(new Font("SansSerif", Font.BOLD, 13));
        title.setForeground(task.isCompleted() ? MUTED : DARK);

        JLabel priority = new JLabel(task.getPriority().toUpperCase());
        priority.setFont(new Font("SansSerif", Font.BOLD, 9));
        priority.setOpaque(true);
        priority.setBorder(new EmptyBorder(5, 9, 5, 9));

        if (task.getPriority().equals("High")) {
            priority.setForeground(new Color(190, 75, 89));
            priority.setBackground(new Color(255, 237, 239));
        } else if (task.getPriority().equals("Medium")) {
            priority.setForeground(new Color(181, 125, 35));
            priority.setBackground(new Color(255, 247, 226));
        } else {
            priority.setForeground(new Color(42, 145, 111));
            priority.setBackground(new Color(231, 248, 241));
        }

        JButton deleteButton = new JButton("Delete");
        deleteButton.setFont(new Font("SansSerif", Font.BOLD, 10));
        deleteButton.setForeground(new Color(190, 75, 89));
        deleteButton.setBackground(WHITE);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorder(new EmptyBorder(7, 9, 7, 9));
        deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete this task?", "Confirm delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                manager.deleteTask(task.getId());
                refreshDashboard();
            }
        });

        JPanel left = new JPanel(new BorderLayout(10, 0));
        left.setOpaque(false);
        left.add(doneBox, BorderLayout.WEST);
        left.add(title, BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);
        right.add(priority);
        right.add(deleteButton);

        row.add(left, BorderLayout.CENTER);
        row.add(right, BorderLayout.EAST);
        return row;
    }
}
