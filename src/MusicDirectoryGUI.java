import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;

public class MusicDirectoryGUI extends JFrame {
    private Directory dir;
    private JTextArea textArea;
    private JPanel controlPanel;

    public MusicDirectoryGUI() {
        dir = new Directory();
        dir.load();
        initTestData();
        initUI();
    }

    private void initTestData() {
        if (dir.getAllSingers().isEmpty() && dir.getAllPoets().isEmpty() && dir.getAllComposers().isEmpty()) {
            Singer s1 = new Singer("Pavarotti", "Luciano", "12.10.1935", "M", "tenor");
            Singer s2 = new Singer("Callas", "Maria", "02.12.1923", "F", "soprano");
            Singer s3 = new Singer("Sinatra", "Frank", "12.12.1915", "M", "bariton");
            dir.addSinger(s1); dir.addSinger(s2); dir.addSinger(s3);

            Poet p1 = new Poet("Pushkin", "Aleksandr", "06.06.1799", "M");
            Poet p2 = new Poet("Lennon", "John", "09.10.1940", "M");
            dir.addPoet(p1); dir.addPoet(p2);

            Composer c1 = new Composer("Mozart", "Wolfgang", "27.01.1756", "M");
            Composer c2 = new Composer("McCartney", "Paul", "18.06.1942", "M");
            dir.addComposer(c1); dir.addComposer(c2);

            ClassicalWork w1 = new ClassicalWork("Magic Flute", "01.01.1791", "soprano + tenor");
            w1.addComposer(c1);
            dir.addWork(w1);

            PopularWork w2 = new PopularWork("Yesterday", "01.01.1965", "pop");
            w2.addPoet(p2); w2.addComposer(c2);
            dir.addWork(w2);

            PopularWork w3 = new PopularWork("My Way", "01.01.1969", "jazz");
            dir.addWork(w3);

            Recording r1 = new Recording(w1, "15.05.1990");
            r1.addPerformer(s1); r1.addPerformer(s2);
            dir.addRecording(r1);

            Recording r2 = new Recording(w2, "20.06.2000");
            r2.addPerformer(s1);
            dir.addRecording(r2);

            Recording r3 = new Recording(w3, "10.10.1970");
            r3.addPerformer(s3);
            dir.addRecording(r3);
        }
    }

    private void initUI() {
        setTitle("MUSIC DIRECTORY");
        setSize(1000, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // --- left menu ---
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnSingers = menuButton("1. Singers");
        JButton btnComposers = menuButton("2. Composers");
        JButton btnRecordings = menuButton("3. Recordings by genre");
        JButton btnWorks = menuButton("4. Popular/classical works");
        JButton btnAddPerson = menuButton("5. Add person");
        JButton btnAddWork = menuButton("6. Add work");
        JButton btnAddRec = menuButton("7. Add recording");
        JButton btnRemovePerson = menuButton("8. Remove person");
        JButton btnRemoveWork = menuButton("9. Remove work");
        JButton btnSave = menuButton("10. Save and exit");

        JButton[] buttons = { btnSingers, btnComposers, btnRecordings, btnWorks,
                btnAddPerson, btnAddWork, btnAddRec, btnRemovePerson, btnRemoveWork, btnSave };
        menuPanel.add(Box.createVerticalGlue());
        for (int i = 0; i < buttons.length; i++) {
            menuPanel.add(buttons[i]);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        }
        menuPanel.add(Box.createVerticalGlue());

        // --- center: control panel (top) + output (below) ---
        controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(controlPanel, BorderLayout.NORTH);
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        outputPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(outputPanel, BorderLayout.CENTER);

        mainPanel.add(menuPanel, BorderLayout.WEST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        add(mainPanel);

        btnSingers.addActionListener(e -> showSingersCard());
        btnComposers.addActionListener(e -> showComposersCard());
        btnRecordings.addActionListener(e -> showRecordingsCard());
        btnWorks.addActionListener(e -> showWorksCard());
        btnAddPerson.addActionListener(e -> showAddPersonCard());
        btnAddWork.addActionListener(e -> showAddWorkCard());
        btnAddRec.addActionListener(e -> showAddRecordingCard());
        btnRemovePerson.addActionListener(e -> showRemovePersonCard());
        btnRemoveWork.addActionListener(e -> showRemoveWorkCard());
        btnSave.addActionListener(e -> { dir.save(); System.exit(0); });

        showSingersCard();
    }

    private JButton menuButton(String text) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(280, 32));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        return b;
    }

    private void setControl(String title, JComponent body) {
        controlPanel.removeAll();
        JLabel header = new JLabel(title);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 15f));
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        controlPanel.add(header, BorderLayout.NORTH);
        controlPanel.add(body, BorderLayout.CENTER);
        controlPanel.revalidate();
        controlPanel.repaint();
    }

    private JPanel row(String label, JComponent field) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
        JLabel l = new JLabel(label);
        l.setPreferredSize(new Dimension(220, 25));
        p.add(l);
        p.add(field);
        return p;
    }

    private JButton actionButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> action.run());
        return b;
    }

    // ===== view cards =====

    // 1
    private void showSingersCard() {
        JPanel body = new JPanel(new FlowLayout(FlowLayout.LEFT));
        body.add(new JLabel("Sort by: "));
        body.add(actionButton("Last name", () -> runWithRedirect(() -> dir.showSingers("lastName"))));
        body.add(actionButton("Birth date", () -> runWithRedirect(() -> dir.showSingers("birthDate"))));
        body.add(actionButton("Gender", () -> runWithRedirect(() -> dir.showSingers("gender"))));
        body.add(actionButton("Voice", () -> runWithRedirect(() -> dir.showSingers("voice"))));
        body.add(actionButton("Work count", () -> runWithRedirect(() -> dir.showSingers("workCount"))));
        setControl("Singers", body);
        runWithRedirect(() -> dir.showSingers("lastName"));
    }

    // 2
    private void showComposersCard() {
        JPanel body = new JPanel(new FlowLayout(FlowLayout.LEFT));
        body.add(new JLabel("Sort by: "));
        body.add(actionButton("Last name", () -> runWithRedirect(() -> dir.showComposers("lastName"))));
        body.add(actionButton("Birth date", () -> runWithRedirect(() -> dir.showComposers("birthDate"))));
        body.add(actionButton("Gender", () -> runWithRedirect(() -> dir.showComposers("gender"))));
        body.add(actionButton("Genre of works", () -> runWithRedirect(() -> dir.showComposers("genreOfWorks"))));
        body.add(actionButton("Work name", () -> runWithRedirect(() -> dir.showComposers("workName"))));
        setControl("Composers", body);
        runWithRedirect(() -> dir.showComposers("lastName"));
    }

    // 3
    private void showRecordingsCard() {
        JComboBox<String> genreCombo = new JComboBox<>(new String[]{"jazz", "pop", "rock", "classical"});
        JComboBox<String> sortCombo = new JComboBox<>(new String[]{"title", "creationDate", "performanceDate"});
        JComboBox<String> filterCombo = new JComboBox<>(new String[]{"none", "singer", "poet", "composer"});
        JComboBox<String> nameCombo = new JComboBox<>();
        nameCombo.setEnabled(false);

        filterCombo.addActionListener(e -> {
            String f = (String) filterCombo.getSelectedItem();
            nameCombo.removeAllItems();
            if (f.equals("none")) { nameCombo.setEnabled(false); return; }
            nameCombo.setEnabled(true);
            if (f.equals("singer")) {
                for (int i = 0; i < dir.getAllSingers().size(); i++) nameCombo.addItem(dir.getAllSingers().get(i).getLastName());
            } else if (f.equals("poet")) {
                for (int i = 0; i < dir.getAllPoets().size(); i++) nameCombo.addItem(dir.getAllPoets().get(i).getLastName());
            } else {
                for (int i = 0; i < dir.getAllComposers().size(); i++) nameCombo.addItem(dir.getAllComposers().get(i).getLastName());
            }
        });

        Runnable doShow = () -> {
            String genre = (String) genreCombo.getSelectedItem();
            String sort = (String) sortCombo.getSelectedItem();
            String filter = (String) filterCombo.getSelectedItem();
            String name = filter.equals("none") ? "" :
                    (nameCombo.getSelectedItem() == null ? "" : (String) nameCombo.getSelectedItem());
            runWithRedirect(() -> dir.showRecordingsByGenre(genre, sort, filter, name));
        };
        genreCombo.addActionListener(e -> doShow.run());
        sortCombo.addActionListener(e -> doShow.run());
        JButton show = actionButton("Show", doShow);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(row("Genre:", genreCombo));
        body.add(row("Sort by:", sortCombo));
        body.add(row("Filter:", filterCombo));
        body.add(row("Last name:", nameCombo));
        body.add(row("", show));
        setControl("Recordings by genre", body);
        doShow.run();
    }

    // 4
    private void showWorksCard() {
        JRadioButton popularBtn = new JRadioButton("Popular", true);
        JRadioButton classicalBtn = new JRadioButton("Classical");
        ButtonGroup typeGroup = new ButtonGroup();
        typeGroup.add(popularBtn);
        typeGroup.add(classicalBtn);

        Runnable showCreation = () -> runWithRedirect(() ->
                dir.showWorksByType(popularBtn.isSelected() ? "popular" : "classical", "creationDate"));

        popularBtn.addActionListener(e -> showCreation.run());
        classicalBtn.addActionListener(e -> showCreation.run());

        JPanel typeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
        typeRow.add(new JLabel("Type: "));
        typeRow.add(popularBtn);
        typeRow.add(classicalBtn);

        JPanel sortRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
        sortRow.add(new JLabel("Sort by: "));
        sortRow.add(actionButton("Creation date", showCreation));
        sortRow.add(actionButton("Genre", () -> runWithRedirect(() ->
                dir.showWorksByType(popularBtn.isSelected() ? "popular" : "classical", "genre"))));

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(typeRow);
        body.add(sortRow);
        setControl("Popular / classical works", body);
        showCreation.run();
    }

    // ===== add cards =====

    // 5
    private void showAddPersonCard() {
        JComboBox<String> kindCombo = new JComboBox<>(new String[]{"singer", "poet", "composer"});
        JTextField lastName = new JTextField(15);
        JTextField firstName = new JTextField(15);
        JTextField birth = new JTextField(15);
        JComboBox<String> genderCombo = new JComboBox<>(new String[]{"M", "F"});
        JComboBox<String> voiceCombo = new JComboBox<>(new String[]{"bass", "bariton", "tenor", "soprano", "kontralto"});

        JPanel voiceRow = row("Voice:", voiceCombo);
        kindCombo.addActionListener(e -> voiceRow.setVisible(kindCombo.getSelectedItem().equals("singer")));

        JButton add = actionButton("Add", () -> {
            String ln = lastName.getText().trim();
            String fn = firstName.getText().trim();
            String bd = birth.getText().trim();
            if (ln.isEmpty() || fn.isEmpty() || bd.isEmpty()) {
                textArea.setText("Fill last name, first name and birth date!\n");
                return;
            }
            String kind = (String) kindCombo.getSelectedItem();
            String gender = (String) genderCombo.getSelectedItem();
            if (kind.equals("singer")) {
                String voice = (String) voiceCombo.getSelectedItem();
                runWithRedirect(() -> dir.addSinger(new Singer(ln, fn, bd, gender, voice)));
            } else if (kind.equals("poet")) {
                runWithRedirect(() -> dir.addPoet(new Poet(ln, fn, bd, gender)));
            } else {
                runWithRedirect(() -> dir.addComposer(new Composer(ln, fn, bd, gender)));
            }
        });

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(row("Kind:", kindCombo));
        body.add(row("Last name:", lastName));
        body.add(row("First name:", firstName));
        body.add(row("Birth date (DD.MM.YYYY):", birth));
        body.add(row("Gender:", genderCombo));
        body.add(voiceRow);
        body.add(row("", add));
        setControl("Add person", body);
    }

    // 6
    private void showAddWorkCard() {
        JComboBox<String> typeCombo = new JComboBox<>(new String[]{"popular", "classical"});
        JTextField title = new JTextField(15);
        JTextField date = new JTextField(15);
        JComboBox<String> genreCombo = new JComboBox<>(new String[]{"jazz", "pop", "rock"});
        JTextField voiceReq = new JTextField(15);

        JPanel genreRow = row("Genre:", genreCombo);
        JPanel voiceReqRow = row("Voice requirements:", voiceReq);
        voiceReqRow.setVisible(false);
        typeCombo.addActionListener(e -> {
            boolean classical = typeCombo.getSelectedItem().equals("classical");
            genreRow.setVisible(!classical);
            voiceReqRow.setVisible(classical);
        });

        JList<String> poetList = new JList<>(lastNames(dir.getAllPoets()));
        poetList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JList<String> composerList = new JList<>(lastNames(dir.getAllComposers()));
        composerList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JButton add = actionButton("Add", () -> {
            String t = title.getText().trim();
            String d = date.getText().trim();
            if (t.isEmpty() || d.isEmpty()) {
                textArea.setText("Fill title and creation date!\n");
                return;
            }
            Work w;
            if (typeCombo.getSelectedItem().equals("classical")) {
                w = new ClassicalWork(t, d, voiceReq.getText().trim());
            } else {
                w = new PopularWork(t, d, (String) genreCombo.getSelectedItem());
            }
            int[] pi = poetList.getSelectedIndices();
            for (int i = 0; i < pi.length; i++) w.addPoet(dir.getAllPoets().get(pi[i]));
            int[] ci = composerList.getSelectedIndices();
            for (int i = 0; i < ci.length; i++) w.addComposer(dir.getAllComposers().get(ci[i]));
            final Work fw = w;
            runWithRedirect(() -> dir.addWork(fw));
        });

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(row("Type:", typeCombo));
        body.add(row("Title:", title));
        body.add(row("Creation date (DD.MM.YYYY):", date));
        body.add(genreRow);
        body.add(voiceReqRow);
        body.add(row("Poets:", listScroll(poetList)));
        body.add(row("Composers:", listScroll(composerList)));
        body.add(row("", add));
        setControl("Add work", body);
    }

    // 7
    private void showAddRecordingCard() {
        JComboBox<String> workCombo = new JComboBox<>();
        for (int i = 0; i < dir.getAllWorks().size(); i++) workCombo.addItem(dir.getAllWorks().get(i).getTitle());
        JTextField date = new JTextField(15);
        JList<String> singerList = new JList<>(lastNames(dir.getAllSingers()));
        singerList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JButton add = actionButton("Add", () -> {
            if (workCombo.getSelectedIndex() < 0) { textArea.setText("No work selected!\n"); return; }
            String d = date.getText().trim();
            if (d.isEmpty()) { textArea.setText("Fill performance date!\n"); return; }
            Work w = dir.getAllWorks().get(workCombo.getSelectedIndex());
            Recording r = new Recording(w, d);
            int[] si = singerList.getSelectedIndices();
            for (int i = 0; i < si.length; i++) r.addPerformer(dir.getAllSingers().get(si[i]));
            runWithRedirect(() -> dir.addRecording(r));
        });

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(row("Work:", workCombo));
        body.add(row("Performance date (DD.MM.YYYY):", date));
        body.add(row("Singers:", listScroll(singerList)));
        body.add(row("", add));
        setControl("Add recording", body);
    }

    // 8
    private void showRemovePersonCard() {
        JComboBox<String> personCombo = new JComboBox<>();
        for (int i = 0; i < dir.getAllSingers().size(); i++) personCombo.addItem(dir.getAllSingers().get(i).getLastName() + " (singer)");
        for (int i = 0; i < dir.getAllPoets().size(); i++) personCombo.addItem(dir.getAllPoets().get(i).getLastName() + " (poet)");
        for (int i = 0; i < dir.getAllComposers().size(); i++) personCombo.addItem(dir.getAllComposers().get(i).getLastName() + " (composer)");

        JButton remove = actionButton("Remove", () -> {
            if (personCombo.getSelectedIndex() < 0) { textArea.setText("Nothing to remove!\n"); return; }
            String item = (String) personCombo.getSelectedItem();
            String lastName = item.substring(0, item.lastIndexOf(" ("));
            runWithRedirect(() -> dir.removePersonByLastName(lastName));
            showRemovePersonCard();
        });

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(row("Person:", personCombo));
        body.add(row("", remove));
        setControl("Remove person", body);
    }

    // 9
    private void showRemoveWorkCard() {
        JComboBox<String> workCombo = new JComboBox<>();
        for (int i = 0; i < dir.getAllWorks().size(); i++) workCombo.addItem(dir.getAllWorks().get(i).getTitle());

        JButton remove = actionButton("Remove", () -> {
            if (workCombo.getSelectedIndex() < 0) { textArea.setText("Nothing to remove!\n"); return; }
            String title = (String) workCombo.getSelectedItem();
            runWithRedirect(() -> dir.removeWorkByTitle(title));
            showRemoveWorkCard();
        });

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.add(row("Work:", workCombo));
        body.add(row("", remove));
        setControl("Remove work", body);
    }

    // ===== helpers =====

    private <T extends Person> String[] lastNames(java.util.List<T> people) {
        String[] arr = new String[people.size()];
        for (int i = 0; i < people.size(); i++) arr[i] = people.get(i).getLastName();
        return arr;
    }

    private JScrollPane listScroll(JList<String> list) {
        JScrollPane sp = new JScrollPane(list);
        sp.setPreferredSize(new Dimension(180, 60));
        return sp;
    }

    private void runWithRedirect(Runnable r) {
        textArea.setText("");
        PrintStream ps = new PrintStream(new TextAreaOutputStream(textArea));
        PrintStream old = System.out;
        System.setOut(ps);
        r.run();
        System.setOut(old);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MusicDirectoryGUI().setVisible(true));
    }
}
