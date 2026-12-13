import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.PrintWriter;

public class StudentDashboard extends JFrame {

    StudentLinkedList list = new StudentLinkedList();

    DefaultTableModel model;
    JTable table;
    JTextField searchField;

    JLabel totalValue, averageValue, highestValue;
    JLabel gradeAPlus, gradeA, gradeB, gradeC, gradeD, gradeFail;
    JLabel dashGradeAPlus, dashGradeA, dashGradeB, dashGradeC, dashGradeD, dashGradeFail;

    JPanel mainPanel;
    CardLayout cardLayout;

    PerformanceChart chart;

    Color navy = new Color(20, 27, 55);
    Color sidebarColor = new Color(17, 24, 48);
    Color blue = new Color(65, 105, 225);
    Color purple = new Color(125, 85, 220);
    Color background = new Color(243, 245, 251);
    Color white = Color.WHITE;
    Color muted = new Color(115, 125, 150);

    Font headingFont = new Font("Arial", Font.BOLD, 25);
    Font normalFont = new Font("Arial", Font.PLAIN, 14);

    public StudentDashboard() {

        StudentFileHandler.loadStudents(list);

        setTitle("SMS | Student Management System");
        setSize(1350, 850);
        setMinimumSize(new Dimension(1050, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(background);
        setLayout(new BorderLayout());

        createSidebar();
        createMainArea();

        refreshAll();

        setVisible(true);
    }

    // SIDEBAR
    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(235, 0));
        sidebar.setBackground(sidebarColor);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(25, 17, 20, 17)
        );

        JLabel logo = new JLabel("SMS.");
        logo.setForeground(white);
        logo.setFont(new Font("Arial", Font.BOLD, 38));

        JLabel subtitle = new JLabel("STUDENT MANAGEMENT");
        subtitle.setForeground(new Color(160, 170, 200));
        subtitle.setFont(new Font("Arial", Font.BOLD, 10));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(45));

        addNavButton(sidebar, "▣   Dashboard", "DASHBOARD");
        addNavButton(sidebar, "＋   Add Student", "ADD");
        addNavButton(sidebar, "▤   Students", "STUDENTS");
        addNavButton(sidebar, "▥   Performance", "PERFORMANCE");

        sidebar.add(Box.createVerticalStrut(25));

        JLabel tools = new JLabel("TOOLS");
        tools.setForeground(new Color(130, 145, 180));
        tools.setFont(new Font("Arial", Font.BOLD, 11));

        sidebar.add(tools);
        sidebar.add(Box.createVerticalStrut(12));

        addNavButton(sidebar, "↻   Refresh Data", "REFRESH");
        addNavButton(sidebar, "↓   Export CSV", "EXPORT");
        addNavButton(sidebar, "●   Student Count", "COUNT");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("MCA MINI PROJECT");
        footer.setForeground(new Color(140, 150, 180));
        footer.setFont(new Font("Arial", Font.PLAIN, 12));

        sidebar.add(footer);

        add(sidebar, BorderLayout.WEST);
    }

    private void addNavButton(
        JPanel sidebar, String title, String action
    ) {

        JButton button = new JButton(title);

        button.setMaximumSize(new Dimension(205, 47));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setBackground(sidebarColor);
        button.setForeground(white);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBorder(
            BorderFactory.createEmptyBorder(10, 13, 10, 5)
        );
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {

            switch (action) {

                case "DASHBOARD":
                    refreshAll();
                    showPage("DASHBOARD");
                    break;

                case "ADD":
                    addStudent();
                    break;

                case "STUDENTS":
                    searchField.setText("");
                    refreshTable();
                    showPage("STUDENTS");
                    break;

                case "PERFORMANCE":
                    refreshAll();
                    showPage("PERFORMANCE");
                    break;

                case "REFRESH":
                    refreshAll();
                    break;

                case "EXPORT":
                    exportCSV();
                    break;

                case "COUNT":
                    showCount();
                    break;
            }
        });

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(blue);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(sidebarColor);
            }
        });

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(7));
    }

    // MAIN AREA
    private void createMainArea() {

        JPanel area = new JPanel(new BorderLayout());
        area.setBackground(background);

        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(white);
        topbar.setBorder(
            BorderFactory.createEmptyBorder(17, 25, 17, 25)
        );

        JLabel brand = new JLabel("STUDENT MANAGEMENT SYSTEM");
        brand.setFont(new Font("Arial", Font.BOLD, 15));
        brand.setForeground(navy);

        JLabel status = new JLabel("●  SYSTEM ACTIVE");
        status.setForeground(new Color(30, 160, 105));
        status.setFont(new Font("Arial", Font.BOLD, 12));

        topbar.add(brand, BorderLayout.WEST);
        topbar.add(status, BorderLayout.EAST);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(background);

        mainPanel.add(createDashboardPage(), "DASHBOARD");
        mainPanel.add(createStudentsPage(), "STUDENTS");
        mainPanel.add(createPerformancePage(), "PERFORMANCE");

        area.add(topbar, BorderLayout.NORTH);
        area.add(mainPanel, BorderLayout.CENTER);

        add(area, BorderLayout.CENTER);
    }

    private void showPage(String page) {
        cardLayout.show(mainPanel, page);
    }

    // DASHBOARD PAGE
    private JPanel createDashboardPage() {

        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(background);
        page.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(headingFont);
        title.setForeground(navy);

        JLabel sub = new JLabel(
            "Welcome! Here is your academic summary."
        );
        sub.setFont(normalFont);
        sub.setForeground(muted);

        JPanel labels = new JPanel(new GridLayout(2, 1, 0, 5));
        labels.setOpaque(false);
        labels.add(title);
        labels.add(sub);

        JButton add = createButton("+ Add Student", purple);
        add.addActionListener(e -> addStudent());

        heading.add(labels, BorderLayout.WEST);
        heading.add(add, BorderLayout.EAST);

        page.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(18, 18));
        center.setOpaque(false);

        JPanel stats = new JPanel(new GridLayout(1, 3, 15, 0));
        stats.setOpaque(false);

        totalValue = new JLabel("0");
        averageValue = new JLabel("0.00");
        highestValue = new JLabel("0");

        stats.add(createStatCard(
            "TOTAL STUDENTS", totalValue, blue
        ));

        stats.add(createStatCard(
            "AVERAGE MARKS", averageValue, purple
        ));

        stats.add(createStatCard(
            "HIGHEST MARKS", highestValue,
            new Color(20, 160, 125)
        ));

        center.add(stats, BorderLayout.NORTH);

        JPanel chartCard = createPanel();

        JLabel chartTitle = new JLabel("Student Performance");
        chartTitle.setFont(new Font("Arial", Font.BOLD, 18));
        chartTitle.setForeground(navy);

        chart = new PerformanceChart();

        chartCard.add(chartTitle, BorderLayout.NORTH);
        chartCard.add(chart, BorderLayout.CENTER);

        JPanel dashboardContent = new JPanel(new BorderLayout(15, 0));
        dashboardContent.setOpaque(false);

        dashboardContent.add(chartCard, BorderLayout.CENTER);
        dashboardContent.add(createDashboardGradeCard(), BorderLayout.EAST);

        center.add(dashboardContent, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setOpaque(false);

        JButton view = createButton("View All Students", navy);
        JButton export = createButton("Export Records", blue);

        view.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
            showPage("STUDENTS");
        });

        export.addActionListener(e -> exportCSV());

        bottom.add(view);
        bottom.add(export);

        center.add(bottom, BorderLayout.SOUTH);

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    // DASHBOARD GRADE DISTRIBUTION
    private JPanel createDashboardGradeCard() {

        JPanel panel = createPanel();
        panel.setPreferredSize(new Dimension(225, 0));
        panel.setLayout(new GridLayout(7, 1, 5, 8));

        JLabel title = new JLabel("Grade Distribution");
        title.setFont(new Font("Arial", Font.BOLD, 17));
        title.setForeground(navy);

        dashGradeAPlus = createGradeLabel("A+ : 0", new Color(20, 150, 105));
        dashGradeA = createGradeLabel("A : 0", blue);
        dashGradeB = createGradeLabel("B : 0", purple);
        dashGradeC = createGradeLabel("C : 0", new Color(190, 135, 35));
        dashGradeD = createGradeLabel("D : 0", new Color(210, 105, 45));
        dashGradeFail = createGradeLabel("Fail : 0", new Color(200, 65, 80));

        panel.add(title);
        panel.add(dashGradeAPlus);
        panel.add(dashGradeA);
        panel.add(dashGradeB);
        panel.add(dashGradeC);
        panel.add(dashGradeD);
        panel.add(dashGradeFail);

        return panel;
    }

    private JLabel createGradeLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        label.setForeground(color);
        return label;
    }

    // STAT CARD
    private JPanel createStatCard(
        String title, JLabel value, Color accent
    ) {

        JPanel card = new JPanel(new BorderLayout(5, 12));
        card.setBackground(white);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 228, 238)
                ),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            )
        );

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Arial", Font.BOLD, 12));
        heading.setForeground(muted);

        value.setFont(new Font("Arial", Font.BOLD, 32));
        value.setForeground(accent);

        card.add(heading, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    // STUDENTS PAGE
    private JPanel createStudentsPage() {

        JPanel page = new JPanel(new BorderLayout(15, 15));
        page.setBackground(background);
        page.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("Student Records");
        title.setFont(headingFont);
        title.setForeground(navy);

        JLabel sub = new JLabel(
            "Manage, search, update and delete student records."
        );
        sub.setForeground(muted);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(sub);

        page.add(heading, BorderLayout.NORTH);

        JPanel records = createPanel();

        JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT));
        search.setOpaque(false);

        searchField = new JTextField(22);
        searchField.setPreferredSize(new Dimension(230, 36));

        JButton searchButton = createButton("Search", blue);
        JButton clearButton = createButton("Clear", navy);

        search.add(new JLabel("Search:"));
        search.add(searchField);
        search.add(searchButton);
        search.add(clearButton);

        String[] columns = {
            "Roll No", "Student Name", "Course", "Marks", "Grade"
        };

        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(36);
        table.setFont(normalFont);
        table.setSelectionBackground(new Color(220, 230, 255));
        table.setSelectionForeground(navy);
        table.setGridColor(new Color(225, 230, 240));
        table.setShowVerticalLines(false);

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setBackground(
            new Color(230, 236, 250)
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 8)
        );
        buttons.setOpaque(false);

        JButton add = createButton("+ Add Student", purple);
        JButton update = createButton("Update", blue);
        JButton delete = createButton("Delete", new Color(205, 65, 80));
        JButton sort = createButton("Sort by Marks", navy);
        JButton export = createButton("Export CSV", new Color(20, 150, 115));

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(sort);
        buttons.add(export);

        records.add(search, BorderLayout.NORTH);
        records.add(scroll, BorderLayout.CENTER);
        records.add(buttons, BorderLayout.SOUTH);

        page.add(records, BorderLayout.CENTER);

        searchButton.addActionListener(e -> searchStudents());

        searchField.addActionListener(e -> searchStudents());

        clearButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        add.addActionListener(e -> addStudent());
        update.addActionListener(e -> updateStudent());
        delete.addActionListener(e -> deleteStudent());
        sort.addActionListener(e -> sortStudents());
        export.addActionListener(e -> exportCSV());

        return page;
    }

    // PERFORMANCE PAGE
    private JPanel createPerformancePage() {

        JPanel page = new JPanel(new BorderLayout(18, 18));
        page.setBackground(background);
        page.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("Academic Performance");
        title.setFont(headingFont);
        title.setForeground(navy);

        JLabel sub = new JLabel(
            "Grade distribution and marks analysis."
        );
        sub.setForeground(muted);

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(sub);

        page.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setOpaque(false);

        JPanel chartCard = createPanel();

        JLabel chartTitle = new JLabel("Marks Comparison");
        chartTitle.setFont(new Font("Arial", Font.BOLD, 18));
        chartTitle.setForeground(navy);

        chartCard.add(chartTitle, BorderLayout.NORTH);
        chartCard.add(new PerformanceChart(), BorderLayout.CENTER);

        center.add(chartCard, BorderLayout.CENTER);

        JPanel gradePanel = createPanel();
        gradePanel.setPreferredSize(new Dimension(220, 0));
        gradePanel.setLayout(new GridLayout(7, 1, 5, 8));

        JLabel gradeTitle = new JLabel("Grade Distribution");
        gradeTitle.setFont(new Font("Arial", Font.BOLD, 16));
        gradeTitle.setForeground(navy);

        gradeAPlus = createGradeLabel("A+ : 0", new Color(20, 150, 105));
        gradeA = createGradeLabel("A : 0", blue);
        gradeB = createGradeLabel("B : 0", purple);
        gradeC = createGradeLabel("C : 0", new Color(190, 135, 35));
        gradeD = createGradeLabel("D : 0", new Color(210, 105, 45));
        gradeFail = createGradeLabel("Fail : 0", new Color(200, 65, 80));

        gradePanel.add(gradeTitle);
        gradePanel.add(gradeAPlus);
        gradePanel.add(gradeA);
        gradePanel.add(gradeB);
        gradePanel.add(gradeC);
        gradePanel.add(gradeD);
        gradePanel.add(gradeFail);

        center.add(gradePanel, BorderLayout.EAST);

        page.add(center, BorderLayout.CENTER);

        return page;
    }

    private JPanel createPanel() {

        JPanel panel = new JPanel(new BorderLayout(12, 15));
        panel.setBackground(white);
        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 228, 238)
                ),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
            )
        );

        return panel;
    }

    // BUTTON STYLE
    private JButton createButton(String name, Color color) {

        JButton button = new JButton(name);

        button.setBackground(color);
        button.setForeground(white);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(11, 17, 11, 17)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // ADD STUDENT
    private void addStudent() {

        JTextField roll = new JTextField();
        JTextField name = new JTextField();
        JTextField course = new JTextField();
        JTextField marks = new JTextField();

        Object[] fields = {
            "Roll Number:", roll,
            "Student Name:", name,
            "Course:", course,
            "Marks (0-100):", marks
        };

        int result = JOptionPane.showConfirmDialog(
            this, fields, "Add New Student",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        try {

            int r = Integer.parseInt(roll.getText().trim());
            String n = name.getText().trim();
            String c = course.getText().trim();
            double m = Double.parseDouble(marks.getText().trim());

            if (r <= 0 || n.isEmpty() || c.isEmpty()
                    || m < 0 || m > 100) {
                showError("Please enter valid student details.");
                return;
            }

            Node temp = list.head;

            while (temp != null) {
                if (temp.data.rollNo == r) {
                    showError("Roll Number already exists!");
                    return;
                }
                temp = temp.next;
            }

            list.addStudent(new Student(r, n, c, m));

            StudentFileHandler.saveStudents(list);
            refreshAll();

            showSuccess("Student added successfully!");

        } catch (NumberFormatException ex) {
            showError("Roll Number and Marks must be numeric.");
        }
    }

    // UPDATE STUDENT
    private void updateStudent() {

        int roll = getSelectedRoll();
        if (roll == -1) return;

        Node temp = list.head;

        while (temp != null) {

            if (temp.data.rollNo == roll) {

                JTextField name = new JTextField(temp.data.name);
                JTextField course = new JTextField(temp.data.course);
                JTextField marks = new JTextField(
                    String.valueOf(temp.data.marks)
                );

                Object[] fields = {
                    "Student Name:", name,
                    "Course:", course,
                    "Marks:", marks
                };

                int result = JOptionPane.showConfirmDialog(
                    this, fields, "Update Student",
                    JOptionPane.OK_CANCEL_OPTION
                );

                if (result != JOptionPane.OK_OPTION) return;

                try {

                    String n = name.getText().trim();
                    String c = course.getText().trim();
                    double m = Double.parseDouble(marks.getText().trim());

                    if (n.isEmpty() || c.isEmpty() || m < 0 || m > 100) {
                        showError("Invalid student details!");
                        return;
                    }

                    temp.data.name = n;
                    temp.data.course = c;
                    temp.data.marks = m;

                    StudentFileHandler.saveStudents(list);
                    refreshAll();

                    showSuccess("Student updated successfully!");
                } catch (NumberFormatException ex) {
                    showError("Enter valid marks!");
                }

                return;
            }

            temp = temp.next;
        }
    }

    // DELETE STUDENT
    private void deleteStudent() {

        int roll = getSelectedRoll();
        if (roll == -1) return;

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete Roll No " + roll + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            list.deleteStudent(roll);
            StudentFileHandler.saveStudents(list);
            refreshAll();

            showSuccess("Student deleted successfully!");
        }
    }

    private int getSelectedRoll() {

        int row = table.getSelectedRow();

        if (row == -1) {
            showError("Please select a student from the table.");
            return -1;
        }

        row = table.convertRowIndexToModel(row);

        return (int) model.getValueAt(row, 0);
    }

    // SEARCH
    private void searchStudents() {

        String key = searchField.getText().trim().toLowerCase();

        model.setRowCount(0);

        Node temp = list.head;

        while (temp != null) {

            Student s = temp.data;

            if (key.isEmpty()
                    || s.name.toLowerCase().contains(key)
                    || s.course.toLowerCase().contains(key)
                    || String.valueOf(s.rollNo).contains(key)) {

                addRow(s);
            }

            temp = temp.next;
        }
    }

    // SORT
    private void sortStudents() {

        list.sortStudentsByMarks();

        StudentFileHandler.saveStudents(list);
        refreshAll();

        showSuccess("Students sorted by highest marks!");
    }

    // REFRESH ALL
    private void refreshAll() {

        refreshTable();
        updateStatistics();
    }

    private void refreshTable() {

        if (model == null) return;

        model.setRowCount(0);

        Node temp = list.head;

        while (temp != null) {
            addRow(temp.data);
            temp = temp.next;
        }
    }

    private void addRow(Student s) {

        model.addRow(new Object[]{
            s.rollNo,
            s.name,
            s.course,
            s.marks,
            s.getGrade()
        });
    }

    // STATISTICS
    private void updateStatistics() {

        int count = 0;
        int aPlus = 0, a = 0, b = 0, c = 0, d = 0, fail = 0;

        double total = 0;
        double highest = 0;

        Node temp = list.head;

        while (temp != null) {

            Student s = temp.data;

            count++;
            total += s.marks;
            highest = Math.max(highest, s.marks);

            String grade = s.getGrade();

            if (grade.equals("A+")) aPlus++;
            else if (grade.equals("A")) a++;
            else if (grade.equals("B")) b++;
            else if (grade.equals("C")) c++;
            else if (grade.equals("D")) d++;
            else fail++;

            temp = temp.next;
        }

        if (totalValue != null) {
            totalValue.setText(String.valueOf(count));
            averageValue.setText(
                count == 0 ? "0.00" : String.format("%.2f", total / count)
            );
            highestValue.setText(String.valueOf(highest));
        }

        if (gradeAPlus != null) gradeAPlus.setText("A+ : " + aPlus);
        if (gradeA != null) gradeA.setText("A : " + a);
        if (gradeB != null) gradeB.setText("B : " + b);
        if (gradeC != null) gradeC.setText("C : " + c);
        if (gradeD != null) gradeD.setText("D : " + d);
        if (gradeFail != null) gradeFail.setText("Fail : " + fail);

        if (dashGradeAPlus != null) dashGradeAPlus.setText("A+ : " + aPlus);
        if (dashGradeA != null) dashGradeA.setText("A : " + a);
        if (dashGradeB != null) dashGradeB.setText("B : " + b);
        if (dashGradeC != null) dashGradeC.setText("C : " + c);
        if (dashGradeD != null) dashGradeD.setText("D : " + d);
        if (dashGradeFail != null) dashGradeFail.setText("Fail : " + fail);

        if (chart != null) chart.repaint();
    }

    // COUNT
    private void showCount() {

        JOptionPane.showMessageDialog(
            this,
            "Total Registered Students: " + getCount(),
            "Student Count",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private int getCount() {

        int count = 0;
        Node temp = list.head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    // EXPORT CSV
    private void exportCSV() {

        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File("StudentRecords.csv"));

        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();

        try (PrintWriter writer = new PrintWriter(file)) {

            writer.println("Roll No,Name,Course,Marks,Grade");

            Node temp = list.head;

            while (temp != null) {

                Student s = temp.data;

                writer.println(
                    s.rollNo + ",\"" +
                    s.name.replace("\"", "\"\"") + "\",\"" +
                    s.course.replace("\"", "\"\"") + "\"," +
                    s.marks + "," + s.getGrade()
                );

                temp = temp.next;
            }

            showSuccess("CSV exported successfully!");

        } catch (Exception ex) {
            showError("Could not export CSV: " + ex.getMessage());
        }
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Success",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    // PERFORMANCE BAR CHART
    class PerformanceChart extends JPanel {

        PerformanceChart() {
            setBackground(white);
            setPreferredSize(new Dimension(500, 300));
        }

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int width = getWidth();
            int height = getHeight();

            int left = 45;
            int bottom = height - 40;
            int top = 20;
            int chartHeight = bottom - top;

            // GRID LINES
            g2.setFont(new Font("Arial", Font.PLAIN, 11));

            for (int i = 0; i <= 5; i++) {

                int y = bottom - (i * chartHeight / 5);

                g2.setColor(new Color(230, 233, 242));
                g2.drawLine(left, y, width - 15, y);

                g2.setColor(muted);
                g2.drawString(String.valueOf(i * 20), 10, y + 4);
            }

            Node temp = list.head;

            int count = getCount();

            if (count == 0) {
                g2.setColor(muted);
                g2.drawString("No student records available.", 80, 100);
                g2.dispose();
                return;
            }

            int available = Math.max(1, width - left - 30);
            int slot = Math.max(1, available / count);
            int barWidth = Math.max(12, Math.min(48, slot - 12));

            int index = 0;

            while (temp != null) {

                Student s = temp.data;

                int barHeight = (int)(
                    s.marks / 100.0 * chartHeight
                );

                int x = left + index * slot + (slot - barWidth) / 2;
                int y = bottom - barHeight;

                g2.setColor(index % 2 == 0 ? blue : purple);

                g2.fillRoundRect(
                    x, y, barWidth, barHeight, 12, 12
                );

                g2.setColor(navy);
                g2.drawString(
                    String.format("%.0f", s.marks),
                    x,
                    Math.max(12, y - 6)
                );

                g2.setColor(muted);

                String name = s.name.length() > 8
                    ? s.name.substring(0, 8)
                    : s.name;

                g2.drawString(name, x - 5, bottom + 18);

                temp = temp.next;
                index++;
            }

            g2.dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
            () -> new StudentDashboard()
        );
    }
}
