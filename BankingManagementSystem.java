package com.mycompany.bankingapp;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;

/**
 * ╔══════════════════════════════════════════╗
 *  SAFEGUARD BANK — Banking Management System
 *  Single-file Java Swing Application
 *  Compatible with NetBeans IDE (Maven project)
 * ╚══════════════════════════════════════════╝
 */
public class BankingManagementSystem extends JFrame {

    // ── Palette ────────────────────────────────────────────────────────────────
    static final Color BG_MAIN      = new Color(0xF0F4F8);
    static final Color BG_WHITE     = Color.WHITE;
    static final Color SIDEBAR_BG   = new Color(0x1A2E4A);
    static final Color SIDEBAR_SEL  = new Color(0x243D5C);
    static final Color ACCENT_BLUE  = new Color(0x1565C0);
    static final Color ACCENT_GREEN = new Color(0x2E7D32);
    static final Color TEXT_DARK    = new Color(0x1A1A2E);
    static final Color TEXT_GRAY    = new Color(0x6B7280);
    static final Color TEXT_LIGHT   = new Color(0xF0F4F8);
    static final Color BORDER_CLR   = new Color(0xE2E8F0);
    static final Color RED_CLR      = new Color(0xC62828);
    static final Color GREEN_CLR    = new Color(0x2E7D32);
    static final Color CARD_SHADOW  = new Color(0x00, 0x00, 0x00, 18);

    // ── State ──────────────────────────────────────────────────────────────────
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private JPanel   contentArea;
    private JLabel   headerTitle;
    private JButton  activeSidebarBtn = null;

    // ── Entry Point ────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new BankingManagementSystem().setVisible(true));
    }

    public BankingManagementSystem() {
        seedData();
        setTitle("NEXUS BANKING SYSTEM- DASHBOARD");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1280, 800);
        setMinimumSize(new Dimension(1024, 660));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        buildFrame();
    }

    // ── Seed Data ──────────────────────────────────────────────────────────────
    private void seedData() {
        Account a1 = new Account("ACC3456", "Alexander Pierce", "Checking", "alexander@safeguard.com", 112010.50);
        Account a2 = new Account("ACC7890", "Alexander Pierce", "Savings",  "alexander@safeguard.com", 136549.62);
        Account a3 = new Account("ACC1122", "Sara Ahmed",       "Checking", "sara@safeguard.com",      45200.00);
        Account a4 = new Account("ACC5566", "Usman Tariq",      "Savings",  "usman@safeguard.com",     89300.75);

        a1.addTxDirect("Amazon.com",       "Shopping",     -125.40, "Jan 15");
        a1.addTxDirect("Salary Deposit",   "Income",       5200.00, "Jan 14");
        a1.addTxDirect("Shell Gas Station","Transport",      -68.75, "Jan 12");
        a1.addTxDirect("Amazon.com",       "Shopping",     -125.40, "Jan 12");
        a1.addTxDirect("Shell Gas Station","Transport",      -68.75, "Jan 12");
        a1.addTxDirect("Netflix",          "Entertainment",  -15.99, "Jan 10");
        a1.addTxDirect("Grocery Store",    "Food",          -230.00, "Jan 09");

        a2.addTxDirect("Interest Credit",  "Income",        312.50, "Jan 14");
        a2.addTxDirect("Transfer In",      "Transfer",     5000.00, "Jan 01");

        a3.addTxDirect("Rent Payment",     "Housing",     -1200.00, "Jan 05");
        a3.addTxDirect("Freelance Income", "Income",       3500.00, "Jan 03");

        a4.addTxDirect("Car Insurance",    "Transport",    -450.00, "Jan 08");
        a4.addTxDirect("Salary Deposit",   "Income",       7500.00, "Jan 01");

        accounts.put(a1.id, a1);
        accounts.put(a2.id, a2);
        accounts.put(a3.id, a3);
        accounts.put(a4.id, a4);
    }

    // ── Frame Layout ───────────────────────────────────────────────────────────
    private void buildFrame() {
        add(buildSidebar(), BorderLayout.WEST);
        add(buildMainArea(), BorderLayout.CENTER);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  SIDEBAR
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(SIDEBAR_BG);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        sidebar.setOpaque(false);
        sidebar.setPreferredSize(new Dimension(240, 0));

        // Profile header
        JPanel profile = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 20)) {
            @Override protected void paintComponent(Graphics g) {
                g.setColor(new Color(0x12213A)); g.fillRect(0,0,getWidth(),getHeight());
            }
        };
        profile.setOpaque(false);
        profile.setPreferredSize(new Dimension(0, 88));

        JLabel avatar = new JLabel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACCENT_BLUE); g2.fillOval(0,0,48,48);
                g2.setColor(Color.WHITE); g2.setFont(new Font("SansSerif",Font.BOLD,16));
                FontMetrics fm=g2.getFontMetrics();
                g2.drawString("MR",(48-fm.stringWidth("MR"))/2,(48+fm.getAscent()-fm.getDescent())/2);
            }
        };
        avatar.setPreferredSize(new Dimension(48, 48));

        JPanel names = new JPanel(new GridLayout(2,1,0,2)); names.setOpaque(false);
        JLabel nm = new JLabel("Muhammad Rehan"); nm.setFont(new Font("SansSerif",Font.BOLD,13)); nm.setForeground(Color.WHITE);
        JLabel rl = new JLabel("Premium Member");   rl.setFont(new Font("SansSerif",Font.PLAIN,11)); rl.setForeground(new Color(0x94A3B8));
        names.add(nm); names.add(rl);
        profile.add(avatar); profile.add(names);

        // Nav
        JPanel nav = new JPanel();
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setOpaque(false);
        nav.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

        String[][] items = {
            {"⊞", "DASHBOARD"},
            {"⊟", "ACCOUNTS"},
            {"⇄", "TRANSACTIONS"},
            {"💳", "PAYMENTS"},
            {"📈", "INVESTMENTS"},
            {"🔒", "SECURITY"},
            {"⚙", "SETTINGS"},
        };
        List<JButton> navBtns = new ArrayList<>();
        for (String[] item : items) {
            JButton btn = makeSidebarBtn(item[0], item[1], navBtns);
            navBtns.add(btn);
            nav.add(btn);
        }
        // Select dashboard by default
        if (!navBtns.isEmpty()) {
            activeSidebarBtn = navBtns.get(0);
            navBtns.get(0).putClientProperty("selected", true);
        }

        nav.add(Box.createVerticalGlue());

        // Logout button
        JButton logout = new JButton("  ⎋  LOGOUT") {
            boolean h=false;
            {addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){h=true;repaint();}
                public void mouseExited(MouseEvent e){h=false;repaint();}
            });}
            @Override protected void paintComponent(Graphics g){
                g.setColor(h?new Color(0xB91C1C):new Color(0x7F1D1D));
                g.fillRect(0,0,getWidth(),getHeight());
                g.setColor(Color.WHITE); g.setFont(getFont());
                FontMetrics fm=g.getFontMetrics();
                g.drawString(getText(),20,(getHeight()+fm.getAscent()-fm.getDescent())/2);
            }
        };
        logout.setFont(new Font("SansSerif",Font.BOLD,12));
        logout.setMaximumSize(new Dimension(240,48));
        logout.setPreferredSize(new Dimension(240,48));
        logout.setBorderPainted(false); logout.setFocusPainted(false); logout.setContentAreaFilled(false);
        logout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logout.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this,"Exit the application?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) System.exit(0);
        });
        nav.add(logout);

        sidebar.add(profile, BorderLayout.NORTH);
        sidebar.add(nav, BorderLayout.CENTER);
        return sidebar;
    }

    private JButton makeSidebarBtn(String icon, String label, List<JButton> allBtns) {
        JButton btn = new JButton() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g;
                Boolean sel = (Boolean) getClientProperty("selected");
                boolean hov = (Boolean) getClientProperty("hovered");
                if (Boolean.TRUE.equals(sel)) {
                    g2.setColor(SIDEBAR_SEL); g2.fillRect(0,0,getWidth(),getHeight());
                    g2.setColor(ACCENT_BLUE); g2.fillRect(0,0,4,getHeight());
                    g2.setColor(Color.WHITE);
                } else if (hov) {
                    g2.setColor(new Color(255,255,255,20)); g2.fillRect(0,0,getWidth(),getHeight());
                    g2.setColor(new Color(0xCBD5E1));
                } else {
                    g2.setColor(new Color(0xCBD5E1));
                }
                g2.setFont(new Font("SansSerif",Font.PLAIN,12));
                g2.drawString(icon + "   " + label, 20, getHeight()/2+5);
            }
        };
        btn.putClientProperty("selected", false);
        btn.putClientProperty("hovered",  false);
        btn.setMaximumSize(new Dimension(240, 48));
        btn.setPreferredSize(new Dimension(240, 48));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setBorderPainted(false); btn.setFocusPainted(false); btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter(){
            public void mouseEntered(MouseEvent e){ btn.putClientProperty("hovered",true); btn.repaint(); }
            public void mouseExited(MouseEvent e) { btn.putClientProperty("hovered",false); btn.repaint(); }
        });
        btn.addActionListener(e -> {
            if (activeSidebarBtn != null) {
                activeSidebarBtn.putClientProperty("selected", false);
                activeSidebarBtn.repaint();
            }
            btn.putClientProperty("selected", true); btn.repaint();
            activeSidebarBtn = btn;
            handleNav(label);
        });
        return btn;
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  MAIN AREA
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel buildMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG_MAIN);

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g){
                g.setColor(BG_WHITE); g.fillRect(0,0,getWidth(),getHeight());
                g.setColor(BORDER_CLR); g.drawLine(0,getHeight()-1,getWidth(),getHeight()-1);
            }
        };
        topBar.setOpaque(false);
        topBar.setPreferredSize(new Dimension(0, 64));
        topBar.setBorder(BorderFactory.createEmptyBorder(0, 28, 0, 28));

        headerTitle = new JLabel("DASHBOARD");
        headerTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        headerTitle.setForeground(TEXT_DARK);

        JPanel rBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 0));
        rBar.setOpaque(false);
        JLabel bellLbl = new JLabel("🔔 1");
        bellLbl.setFont(new Font("SansSerif", Font.PLAIN, 14));
        bellLbl.setForeground(RED_CLR);
        JLabel timeLbl = new JLabel();
        timeLbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        timeLbl.setForeground(TEXT_GRAY);
        javax.swing.Timer clk = new javax.swing.Timer(1000, e ->
            timeLbl.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("EEE, dd MMM yyyy  HH:mm"))));
        clk.start(); clk.getActionListeners()[0].actionPerformed(null);
        rBar.add(timeLbl); rBar.add(bellLbl);

        topBar.add(headerTitle, BorderLayout.WEST);
        topBar.add(rBar, BorderLayout.EAST);

        contentArea = new JPanel(new BorderLayout());
        contentArea.setBackground(BG_MAIN);

        main.add(topBar, BorderLayout.NORTH);
        main.add(contentArea, BorderLayout.CENTER);

        showDashboard();
        return main;
    }

    private void handleNav(String label) {
        headerTitle.setText(label);
        switch (label) {
            case "DASHBOARD":    showDashboard();    break;
            case "ACCOUNTS":     showAccounts();     break;
            case "TRANSACTIONS": showTransactions(); break;
            case "PAYMENTS":     showPayments();     break;
            case "INVESTMENTS":  showInvestments();  break;
            case "SECURITY":     showSecurity();     break;
            case "SETTINGS":     showSettings();     break;
        }
    }

    private void setContent(JComponent c) {
        contentArea.removeAll();
        contentArea.add(c, BorderLayout.CENTER);
        contentArea.revalidate(); contentArea.repaint();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  DASHBOARD
    // ══════════════════════════════════════════════════════════════════════════
    private void showDashboard() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // ── Top 3 cards ──────────────────────────────────────────────────────
        JPanel topRow = new JPanel(new GridLayout(1, 3, 20, 0));
        topRow.setOpaque(false);
        topRow.setPreferredSize(new Dimension(0, 210));

        // Card 1 — Total Balance + bar chart
        double total = accounts.values().stream().mapToDouble(a -> a.balance).sum();
        JPanel balCard = card();
        balCard.setLayout(new BorderLayout(0, 6));
        balCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 16, 22));
        JLabel balTitle = label("Total Balance", 12, TEXT_GRAY);
        JLabel balAmt   = label("$" + fmt(total), 28, ACCENT_GREEN);
        JPanel balTop = new JPanel(new BorderLayout()); balTop.setOpaque(false);
        balTop.add(balTitle, BorderLayout.NORTH);
        balTop.add(balAmt, BorderLayout.CENTER);
        balCard.add(balTop, BorderLayout.NORTH);
        balCard.add(new BarChartPanel(), BorderLayout.CENTER);

        // Card 2 — Active Accounts
        JPanel accCard = card();
        accCard.setLayout(new BoxLayout(accCard, BoxLayout.Y_AXIS));
        accCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        accCard.add(label("Active Accounts", 12, TEXT_GRAY));
        accCard.add(Box.createVerticalStrut(14));
        for (Account acc : accounts.values()) {
            JPanel row = new JPanel(new BorderLayout()); row.setOpaque(false);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
            JLabel nl = label(".." + acc.id.substring(3) + "  [" + acc.type + "]", 12, TEXT_DARK);
            JLabel bl = label("$" + fmt(acc.balance), 12, ACCENT_BLUE);
            bl.setHorizontalAlignment(SwingConstants.RIGHT);
            row.add(nl, BorderLayout.WEST); row.add(bl, BorderLayout.EAST);
            accCard.add(row); accCard.add(Box.createVerticalStrut(4));
            JSeparator sep = new JSeparator(); sep.setForeground(BORDER_CLR);
            sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
            accCard.add(sep); accCard.add(Box.createVerticalStrut(4));
        }

        // Card 3 — Quick Actions
        JPanel qaCard = card();
        qaCard.setLayout(new BoxLayout(qaCard, BoxLayout.Y_AXIS));
        qaCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        qaCard.add(label("Quick Actions", 12, TEXT_GRAY));
        qaCard.add(Box.createVerticalStrut(16));
        qaCard.add(qButton("TRANSFER FUNDS",  ACCENT_BLUE,           () -> { headerTitle.setText("TRANSACTIONS"); showTransfer(); }));
        qaCard.add(Box.createVerticalStrut(10));
        qaCard.add(qButton("PAY BILL / DEPOSIT", ACCENT_GREEN,       () -> { headerTitle.setText("TRANSACTIONS"); showDeposit(); }));
        qaCard.add(Box.createVerticalStrut(10));
        qaCard.add(qButton("OPEN NEW ACCOUNT",   new Color(0x6B21A8), this::showNewAccountDialog));

        topRow.add(balCard); topRow.add(accCard); topRow.add(qaCard);

        // ── Bottom row ───────────────────────────────────────────────────────
        JPanel botRow = new JPanel(new BorderLayout(20, 0));
        botRow.setOpaque(false);

        // Recent Transactions table
        JPanel txCard = card();
        txCard.setLayout(new BorderLayout(0, 10));
        txCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        txCard.add(label("Recent Transactions", 14, TEXT_DARK), BorderLayout.NORTH);

        String[] cols = {"Date","Description","Category","Amount"};
        DefaultTableModel model = new DefaultTableModel(cols, 0){
            public boolean isCellEditable(int r,int c){return false;}
        };
        Account first = accounts.values().iterator().next();
        for (Transaction tx : first.transactions)
            model.addRow(new Object[]{tx.date, tx.desc, tx.category,
                (tx.amount>=0?"+":"")+("$"+fmt(Math.abs(tx.amount)))});

        JTable tbl = makeTable(model);
        tbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                setBackground(s?new Color(0xDBEAFE):(r%2==0?BG_WHITE:new Color(0xF8FAFC)));
                String val=String.valueOf(v);
                setForeground(c==3?(val.startsWith("+")?GREEN_CLR:RED_CLR):TEXT_DARK);
                setFont(new Font("SansSerif",c==1?Font.BOLD:Font.PLAIN,12));
                setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
                return this;
            }
        });
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_CLR));
        sp.getViewport().setBackground(BG_WHITE);
        txCard.add(sp, BorderLayout.CENTER);

        // Donut chart
        JPanel donutCard = card();
        donutCard.setLayout(new BorderLayout(0, 6));
        donutCard.setPreferredSize(new Dimension(210, 0));
        donutCard.setBorder(BorderFactory.createEmptyBorder(20, 16, 20, 16));
        donutCard.add(label("Monthly Spending\nCategories", 12, TEXT_GRAY), BorderLayout.NORTH);
        donutCard.add(new DonutChartPanel(), BorderLayout.CENTER);

        botRow.add(txCard,    BorderLayout.CENTER);
        botRow.add(donutCard, BorderLayout.EAST);

        JPanel center = new JPanel(new BorderLayout(0, 20)); center.setOpaque(false);
        center.add(topRow, BorderLayout.NORTH);
        center.add(botRow, BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);
        setContent(root);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  ACCOUNTS SCREEN
    // ══════════════════════════════════════════════════════════════════════════
    private void showAccounts() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Account summary cards
        JPanel cardRow = new JPanel(new GridLayout(1, accounts.size(), 16, 0));
        cardRow.setOpaque(false); cardRow.setPreferredSize(new Dimension(0, 130));
        Color[] palette = {ACCENT_BLUE, ACCENT_GREEN, new Color(0x6B21A8), new Color(0xB45309)};
        int ci = 0;
        for (Account acc : accounts.values()) {
            Color col = palette[ci++ % palette.length];
            JPanel c = card();
            c.setBorder(BorderFactory.createEmptyBorder(16,18,16,18));
            c.setLayout(new BorderLayout(0,6));
            JLabel top = label(acc.type + " ••••" + acc.id.substring(3), 11, TEXT_GRAY);
            JLabel nm2 = label(acc.name, 12, TEXT_DARK);
            JLabel bl2 = label("$" + fmt(acc.balance), 20, col);
            bl2.setFont(new Font("SansSerif",Font.BOLD,20));
            JPanel nth = new JPanel(new BorderLayout()); nth.setOpaque(false);
            nth.add(top,BorderLayout.WEST);
            c.add(nth,BorderLayout.NORTH); c.add(bl2,BorderLayout.CENTER); c.add(nm2,BorderLayout.SOUTH);
            cardRow.add(c);
        }

        // Table card
        JPanel tableCard = card();
        tableCard.setLayout(new BorderLayout(0,12));
        tableCard.setBorder(BorderFactory.createEmptyBorder(20,22,20,22));
        JPanel th = new JPanel(new BorderLayout()); th.setOpaque(false);
        th.add(label("All Accounts",14,TEXT_DARK),BorderLayout.WEST);
        JButton newBtn = solidButton("+ New Account", ACCENT_BLUE);
        newBtn.addActionListener(e -> showNewAccountDialog());
        th.add(newBtn, BorderLayout.EAST);
        tableCard.add(th, BorderLayout.NORTH);

        String[] cols={"Account ID","Holder Name","Type","Email","Balance ($)","Transactions"};
        DefaultTableModel model=new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
        for (Account acc : accounts.values())
            model.addRow(new Object[]{acc.id, acc.name, acc.type, acc.email, fmt(acc.balance), acc.transactions.size()});
        JTable tbl = makeTable(model);
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_CLR));
        sp.getViewport().setBackground(BG_WHITE);
        tableCard.add(sp, BorderLayout.CENTER);

        root.add(cardRow,   BorderLayout.NORTH);
        root.add(tableCard, BorderLayout.CENTER);
        setContent(root);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  TRANSACTIONS SCREEN
    // ══════════════════════════════════════════════════════════════════════════
    private void showTransactions() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JPanel topBar2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        topBar2.setOpaque(false);
        JButton dep = solidButton("⊕ Deposit",  ACCENT_GREEN);
        JButton wd  = solidButton("⊖ Withdraw", RED_CLR);
        JButton tr  = solidButton("⇄ Transfer", ACCENT_BLUE);
        dep.addActionListener(e -> showDeposit());
        wd.addActionListener(e  -> showWithdraw());
        tr.addActionListener(e  -> showTransfer());
        topBar2.add(dep); topBar2.add(wd); topBar2.add(tr);
        topBar2.add(Box.createHorizontalStrut(16));
        JLabel fl = new JLabel("Account:"); fl.setForeground(TEXT_GRAY); fl.setFont(new Font("SansSerif",Font.PLAIN,12));
        JComboBox<String> combo = new JComboBox<>(accounts.keySet().toArray(new String[0]));
        combo.setFont(new Font("SansSerif",Font.PLAIN,12));
        combo.setPreferredSize(new Dimension(160,34));
        topBar2.add(fl); topBar2.add(combo);

        JPanel tableCard = card();
        tableCard.setLayout(new BorderLayout(0,10));
        tableCard.setBorder(BorderFactory.createEmptyBorder(20,22,20,22));
        tableCard.add(label("Transaction History",14,TEXT_DARK),BorderLayout.NORTH);

        String[] cols={"Date","Description","Category","Amount ($)","Balance After ($)"};
        DefaultTableModel model=new DefaultTableModel(cols,0){public boolean isCellEditable(int r,int c){return false;}};
        JTable tbl = makeTable(model);
        tbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                setBackground(s?new Color(0xDBEAFE):(r%2==0?BG_WHITE:new Color(0xF8FAFC)));
                String val=String.valueOf(v);
                setForeground(c==3?(val.startsWith("-")?RED_CLR:GREEN_CLR):TEXT_DARK);
                setFont(new Font("SansSerif",c==1?Font.BOLD:Font.PLAIN,12));
                setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
                return this;
            }
        });

        Runnable load = () -> {
            model.setRowCount(0);
            Account acc = accounts.get(combo.getSelectedItem());
            if (acc==null) return;
            for (Transaction tx : acc.transactions)
                model.addRow(new Object[]{tx.date,tx.desc,tx.category,
                    (tx.amount>=0?"+":"")+fmt(tx.amount), fmt(tx.balAfter)});
        };
        load.run();
        combo.addActionListener(e -> load.run());

        JScrollPane sp=new JScrollPane(tbl);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_CLR));
        sp.getViewport().setBackground(BG_WHITE);
        tableCard.add(sp,BorderLayout.CENTER);

        root.add(topBar2, BorderLayout.NORTH);
        root.add(tableCard, BorderLayout.CENTER);
        setContent(root);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  DIALOGS
    // ══════════════════════════════════════════════════════════════════════════
    private void showDeposit() {
        JPanel f = dialogPanel();
        JComboBox<String> acc = new JComboBox<>(accounts.keySet().toArray(new String[0]));
        acc.setFont(new Font("SansSerif",Font.PLAIN,12));
        JTextField amt = dField("Enter amount");
        f.add(dRow("Account:", acc)); f.add(dRow("Amount ($):", amt));
        f.setPreferredSize(new Dimension(460, 110));
        if (JOptionPane.showConfirmDialog(this,f,"Deposit Funds",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)==JOptionPane.OK_OPTION) {
            try {
                double a=Double.parseDouble(amt.getText().trim());
                Account ac=accounts.get(acc.getSelectedItem()); ac.deposit(a);
                JOptionPane.showMessageDialog(this,"✔ Deposited $"+fmt(a)+" to "+ac.id,"Success",JOptionPane.INFORMATION_MESSAGE);
                showTransactions();
            } catch(Exception ex){ JOptionPane.showMessageDialog(this,"Invalid amount!","Error",JOptionPane.ERROR_MESSAGE); }
        }
    }
    private void showWithdraw() {
        JPanel f=dialogPanel();
        JComboBox<String> acc=new JComboBox<>(accounts.keySet().toArray(new String[0]));
        acc.setFont(new Font("SansSerif",Font.PLAIN,12));
        JTextField amt=dField("Enter amount");
        f.add(dRow("Account:",acc)); f.add(dRow("Amount ($):",amt));
        f.setPreferredSize(new Dimension(460, 110));
        if (JOptionPane.showConfirmDialog(this,f,"Withdraw Funds",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)==JOptionPane.OK_OPTION) {
            try {
                double a=Double.parseDouble(amt.getText().trim());
                Account ac=accounts.get(acc.getSelectedItem());
                if(a>ac.balance){JOptionPane.showMessageDialog(this,"Insufficient balance!","Error",JOptionPane.ERROR_MESSAGE);return;}
                ac.withdraw(a);
                JOptionPane.showMessageDialog(this,"✔ Withdrew $"+fmt(a)+" from "+ac.id,"Success",JOptionPane.INFORMATION_MESSAGE);
                showTransactions();
            } catch(Exception ex){JOptionPane.showMessageDialog(this,"Invalid amount!","Error",JOptionPane.ERROR_MESSAGE);}
        }
    }
    private void showTransfer() {
        JPanel f=dialogPanel();
        String[] ids=accounts.keySet().toArray(new String[0]);
        JComboBox<String> from=new JComboBox<>(ids), to=new JComboBox<>(ids);
        from.setFont(new Font("SansSerif",Font.PLAIN,12));
        to.setFont(new Font("SansSerif",Font.PLAIN,12));
        if(ids.length>1) to.setSelectedIndex(1);
        JTextField amt=dField("Enter amount");
        f.add(dRow("From:",from)); f.add(dRow("To:",to)); f.add(dRow("Amount ($):",amt));
        f.setPreferredSize(new Dimension(460, 155));
        if (JOptionPane.showConfirmDialog(this,f,"Transfer Funds",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)==JOptionPane.OK_OPTION) {
            try {
                if(from.getSelectedItem().equals(to.getSelectedItem())){JOptionPane.showMessageDialog(this,"Cannot transfer to same account!","Error",JOptionPane.ERROR_MESSAGE);return;}
                double a=Double.parseDouble(amt.getText().trim());
                Account fr=accounts.get(from.getSelectedItem()), t2=accounts.get(to.getSelectedItem());
                if(a>fr.balance){JOptionPane.showMessageDialog(this,"Insufficient balance!","Error",JOptionPane.ERROR_MESSAGE);return;}
                fr.withdraw(a); t2.deposit(a);
                JOptionPane.showMessageDialog(this,"✔ Transferred $"+fmt(a)+" to "+t2.id,"Success",JOptionPane.INFORMATION_MESSAGE);
                showTransactions();
            } catch(Exception ex){JOptionPane.showMessageDialog(this,"Invalid amount!","Error",JOptionPane.ERROR_MESSAGE);}
        }
    }
    private void showNewAccountDialog() {
        JPanel f=dialogPanel();
        JTextField nm=dField("Full name"), em=dField("Email"), bl=dField("Opening balance");
        JComboBox<String> tp=new JComboBox<>(new String[]{"Checking","Savings","Business"});
        tp.setFont(new Font("SansSerif",Font.PLAIN,12));
        f.add(dRow("Full Name:",nm)); f.add(dRow("Account Type:",tp));
        f.add(dRow("Email:",em)); f.add(dRow("Opening Balance ($):",bl));
        f.setPreferredSize(new Dimension(460, 200));
        if (JOptionPane.showConfirmDialog(this,f,"Open New Account",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)==JOptionPane.OK_OPTION) {
            try {
                String id="ACC"+String.format("%04d",(int)(Math.random()*8000)+1000);
                Account ac=new Account(id,nm.getText().trim(),(String)tp.getSelectedItem(),em.getText().trim(),Double.parseDouble(bl.getText().trim()));
                accounts.put(id,ac);
                JOptionPane.showMessageDialog(this,"✔ Account "+id+" created!","Success",JOptionPane.INFORMATION_MESSAGE);
                showAccounts();
            } catch(Exception ex){JOptionPane.showMessageDialog(this,"Please fill all fields correctly.","Error",JOptionPane.ERROR_MESSAGE);}
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  PAYMENTS SCREEN
    // ══════════════════════════════════════════════════════════════════════════
    private void showPayments() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Summary cards
        JPanel topRow = new JPanel(new GridLayout(1, 3, 20, 0));
        topRow.setOpaque(false); topRow.setPreferredSize(new Dimension(0, 110));
        topRow.add(summaryCard("Total Paid (Jan)", "$2,840.00", ACCENT_BLUE,   "↑ 12% from last month"));
        topRow.add(summaryCard("Pending Bills",    "3 Bills",   new Color(0xF59E0B), "Due within 7 days"));
        topRow.add(summaryCard("Scheduled",        "2 Transfers", ACCENT_GREEN, "Next: Jan 20"));

        // Bill payment form + history side by side
        JPanel midRow = new JPanel(new GridLayout(1, 2, 20, 0));
        midRow.setOpaque(false);

        // Pay bill form
        JPanel formCard = card();
        formCard.setLayout(new BoxLayout(formCard, BoxLayout.Y_AXIS));
        formCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        formCard.add(label("Pay a Bill", 14, TEXT_DARK));
        formCard.add(Box.createVerticalStrut(16));
        String[] billTypes = {"Electricity", "Water", "Gas", "Internet", "Phone", "Credit Card", "Insurance"};
        JComboBox<String> billType = new JComboBox<>(billTypes);
        billType.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JTextField billAmt   = dField("Enter amount");
        JTextField billRef   = dField("Reference / Account #");
        JComboBox<String> payFrom = new JComboBox<>(accounts.keySet().toArray(new String[0]));
        payFrom.setFont(new Font("SansSerif", Font.PLAIN, 12));
        formCard.add(dRow("Bill Type:",   billType));
        formCard.add(dRow("Amount ($):",  billAmt));
        formCard.add(dRow("Reference #:", billRef));
        formCard.add(dRow("Pay From:",    payFrom));
        formCard.add(Box.createVerticalStrut(12));
        JButton payBtn = solidButton("PAY NOW", ACCENT_BLUE);
        payBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        payBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(billAmt.getText().trim());
                Account ac = accounts.get(payFrom.getSelectedItem());
                if (amt > ac.balance) { JOptionPane.showMessageDialog(this,"Insufficient balance!","Error",JOptionPane.ERROR_MESSAGE); return; }
                ac.withdraw(amt);
                JOptionPane.showMessageDialog(this,
                    "✔ " + billType.getSelectedItem() + " bill of $" + fmt(amt) + " paid successfully!",
                    "Payment Successful", JOptionPane.INFORMATION_MESSAGE);
                billAmt.setText(""); billRef.setText("");
            } catch(Exception ex) { JOptionPane.showMessageDialog(this,"Enter a valid amount!","Error",JOptionPane.ERROR_MESSAGE); }
        });
        formCard.add(payBtn);

        // Payment history table
        JPanel histCard = card();
        histCard.setLayout(new BorderLayout(0, 10));
        histCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        histCard.add(label("Payment History", 14, TEXT_DARK), BorderLayout.NORTH);
        String[] cols = {"Date","Bill Type","Reference","Amount ($)","Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r,int c){return false;}
        };
        Object[][] hist = {
            {"Jan 15","Electricity","REF-001","$120.00","✔ Paid"},
            {"Jan 14","Internet",   "REF-002","$59.99", "✔ Paid"},
            {"Jan 12","Water",      "REF-003","$45.00", "✔ Paid"},
            {"Jan 10","Phone",      "REF-004","$85.00", "✔ Paid"},
            {"Jan 08","Gas",        "REF-005","$200.00","✔ Paid"},
            {"Jan 20","Credit Card","REF-006","$500.00","⏳ Pending"},
            {"Jan 22","Insurance",  "REF-007","$350.00","⏳ Pending"},
        };
        for (Object[] row : hist) model.addRow(row);
        JTable tbl = makeTable(model);
        tbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                setBackground(s?new Color(0xDBEAFE):(r%2==0?BG_WHITE:new Color(0xF8FAFC)));
                String val=String.valueOf(v);
                if(c==4) setForeground(val.startsWith("✔")?GREEN_CLR:new Color(0xF59E0B));
                else setForeground(TEXT_DARK);
                setFont(new Font("SansSerif",Font.PLAIN,12));
                setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
                return this;
            }
        });
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_CLR));
        sp.getViewport().setBackground(BG_WHITE);
        histCard.add(sp, BorderLayout.CENTER);

        midRow.add(formCard); midRow.add(histCard);

        root.add(topRow, BorderLayout.NORTH);
        root.add(midRow, BorderLayout.CENTER);
        setContent(root);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  INVESTMENTS SCREEN
    // ══════════════════════════════════════════════════════════════════════════
    private void showInvestments() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Summary cards
        JPanel topRow = new JPanel(new GridLayout(1, 4, 16, 0));
        topRow.setOpaque(false); topRow.setPreferredSize(new Dimension(0, 110));
        topRow.add(summaryCard("Portfolio Value",  "$48,320.00", ACCENT_BLUE,   "↑ 8.4% all time"));
        topRow.add(summaryCard("Today's Gain",     "+$320.50",   ACCENT_GREEN,  "↑ 0.67% today"));
        topRow.add(summaryCard("Dividends (YTD)",  "$1,240.00",  new Color(0x6B21A8), "4 stocks"));
        topRow.add(summaryCard("Invested Capital", "$41,500.00", new Color(0xB45309), "Across 6 assets"));

        // Portfolio table + mini line chart
        JPanel midRow = new JPanel(new GridLayout(1, 2, 20, 0));
        midRow.setOpaque(false);

        // Holdings table
        JPanel holdCard = card();
        holdCard.setLayout(new BorderLayout(0, 10));
        holdCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        holdCard.add(label("My Holdings", 14, TEXT_DARK), BorderLayout.NORTH);
        String[] cols = {"Symbol","Name","Shares","Buy Price","Current","Gain/Loss","Value"};
        DefaultTableModel model = new DefaultTableModel(cols, 0){
            public boolean isCellEditable(int r,int c){return false;}
        };
        Object[][] holdings = {
            {"AAPL","Apple Inc.",       "20",  "$145.00","$189.50","+$890.00","$3,790"},
            {"MSFT","Microsoft",        "15",  "$280.00","$415.20","+$2,028","$6,228"},
            {"GOOGL","Alphabet Inc.",   "5",   "$2,800","$3,050","+$1,250","$15,250"},
            {"AMZN","Amazon",           "8",   "$3,200","$3,480","+$2,240","$27,840"},
            {"TSLA","Tesla Inc.",       "25",  "$220.00","$185.00","-$875","$4,625"},
            {"BTC", "Bitcoin (Crypto)", "0.5", "$42,000","$51,200","+$4,600","$25,600"},
        };
        for (Object[] row : holdings) model.addRow(row);
        JTable tbl = makeTable(model);
        tbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                setBackground(s?new Color(0xDBEAFE):(r%2==0?BG_WHITE:new Color(0xF8FAFC)));
                String val=String.valueOf(v);
                if(c==5) setForeground(val.startsWith("+")?GREEN_CLR:RED_CLR);
                else if(c==0) { setForeground(ACCENT_BLUE); setFont(new Font("SansSerif",Font.BOLD,12)); }
                else setForeground(TEXT_DARK);
                if(c!=0) setFont(new Font("SansSerif",Font.PLAIN,12));
                setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
                return this;
            }
        });
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBorder(BorderFactory.createLineBorder(BORDER_CLR));
        sp.getViewport().setBackground(BG_WHITE);
        holdCard.add(sp, BorderLayout.CENTER);

        // Performance chart + buy/sell form
        JPanel rightCol = new JPanel(new BorderLayout(0, 16));
        rightCol.setOpaque(false);

        JPanel chartCard = card();
        chartCard.setLayout(new BorderLayout(0, 8));
        chartCard.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        chartCard.add(label("Portfolio Performance (12M)", 13, TEXT_DARK), BorderLayout.NORTH);
        chartCard.add(new LineChartPanel(), BorderLayout.CENTER);

        JPanel tradeCard = card();
        tradeCard.setLayout(new BoxLayout(tradeCard, BoxLayout.Y_AXIS));
        tradeCard.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        tradeCard.add(label("Quick Trade", 13, TEXT_DARK));
        tradeCard.add(Box.createVerticalStrut(12));
        String[] symbols={"AAPL","MSFT","GOOGL","AMZN","TSLA","BTC"};
        JComboBox<String> sym = new JComboBox<>(symbols);
        sym.setFont(new Font("SansSerif",Font.PLAIN,12));
        JTextField qty = dField("Quantity");
        JPanel btnRow2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); btnRow2.setOpaque(false);
        JButton buyBtn  = solidButton("BUY",  ACCENT_GREEN); buyBtn.setPreferredSize(new Dimension(90,34));
        JButton sellBtn = solidButton("SELL", RED_CLR);      sellBtn.setPreferredSize(new Dimension(90,34));
        buyBtn.addActionListener(e  -> JOptionPane.showMessageDialog(this,"✔ Buy order placed for "+qty.getText()+" "+sym.getSelectedItem(),"Order Placed",JOptionPane.INFORMATION_MESSAGE));
        sellBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,"✔ Sell order placed for "+qty.getText()+" "+sym.getSelectedItem(),"Order Placed",JOptionPane.INFORMATION_MESSAGE));
        btnRow2.add(buyBtn); btnRow2.add(sellBtn);
        tradeCard.add(dRow("Symbol:", sym));
        tradeCard.add(dRow("Quantity:", qty));
        tradeCard.add(btnRow2);

        rightCol.add(chartCard, BorderLayout.CENTER);
        rightCol.add(tradeCard, BorderLayout.SOUTH);

        midRow.add(holdCard); midRow.add(rightCol);
        root.add(topRow, BorderLayout.NORTH);
        root.add(midRow, BorderLayout.CENTER);
        setContent(root);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  SECURITY SCREEN
    // ══════════════════════════════════════════════════════════════════════════
    private void showSecurity() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        // Status cards
        JPanel topRow = new JPanel(new GridLayout(1, 3, 20, 0));
        topRow.setOpaque(false); topRow.setPreferredSize(new Dimension(0, 100));
        topRow.add(summaryCard("Security Score", "85/100",     ACCENT_GREEN,  "Good — Improve to Excellent"));
        topRow.add(summaryCard("2FA Status",     "✔ Enabled",  ACCENT_BLUE,   "SMS Authentication active"));
        topRow.add(summaryCard("Last Login",     "Today 11:39",new Color(0x6B21A8),"Multan, PK — Chrome"));

        JPanel midRow = new JPanel(new GridLayout(1, 2, 20, 0));
        midRow.setOpaque(false);

        // Change password card
        JPanel pwCard = card();
        pwCard.setLayout(new BoxLayout(pwCard, BoxLayout.Y_AXIS));
        pwCard.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        pwCard.add(label("Change Password", 14, TEXT_DARK));
        pwCard.add(Box.createVerticalStrut(16));
        JPasswordField curPw  = new JPasswordField(); curPw.setPreferredSize(new Dimension(200,34));
        JPasswordField newPw  = new JPasswordField(); newPw.setPreferredSize(new Dimension(200,34));
        JPasswordField confPw = new JPasswordField(); confPw.setPreferredSize(new Dimension(200,34));
        stylePwField(curPw); stylePwField(newPw); stylePwField(confPw);
        pwCard.add(dRow("Current Password:", curPw));
        pwCard.add(dRow("New Password:",     newPw));
        pwCard.add(dRow("Confirm Password:", confPw));
        pwCard.add(Box.createVerticalStrut(8));

        // Password strength indicator
        JPanel strengthBar = new JPanel(new BorderLayout(0,4)); strengthBar.setOpaque(false);
        strengthBar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        strengthBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel strengthLbl = label("Password Strength: —", 11, TEXT_GRAY);
        JPanel bar = new JPanel() {
            @Override protected void paintComponent(Graphics g){
                g.setColor(BORDER_CLR); g.fillRoundRect(0,0,getWidth(),8,4,4);
                String pw=new String(newPw.getPassword());
                int score=0;
                if(pw.length()>=8)score++;if(pw.length()>=12)score++;
                if(pw.matches(".*[A-Z].*"))score++;if(pw.matches(".*[0-9].*"))score++;
                if(pw.matches(".*[^a-zA-Z0-9].*"))score++;
                Color c=score<=1?RED_CLR:score<=3?new Color(0xF59E0B):GREEN_CLR;
                g.setColor(c); g.fillRoundRect(0,0,(int)(getWidth()*(score/5.0)),8,4,4);
            }
        };
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 8));
        bar.setAlignmentX(Component.LEFT_ALIGNMENT); bar.setOpaque(false);
        newPw.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
            void upd(){
                String pw=new String(newPw.getPassword());
                int score=0;
                if(pw.length()>=8)score++;if(pw.length()>=12)score++;
                if(pw.matches(".*[A-Z].*"))score++;if(pw.matches(".*[0-9].*"))score++;
                if(pw.matches(".*[^a-zA-Z0-9].*"))score++;
                String[] lvls={"","Weak","Weak","Fair","Strong","Very Strong"};
                strengthLbl.setText("Password Strength: "+lvls[score]);
                bar.repaint();
            }
            public void insertUpdate(javax.swing.event.DocumentEvent e){upd();}
            public void removeUpdate(javax.swing.event.DocumentEvent e){upd();}
            public void changedUpdate(javax.swing.event.DocumentEvent e){upd();}
        });
        strengthBar.add(strengthLbl, BorderLayout.NORTH);
        strengthBar.add(bar, BorderLayout.CENTER);
        pwCard.add(strengthBar);
        pwCard.add(Box.createVerticalStrut(14));
        JButton changePwBtn = solidButton("UPDATE PASSWORD", ACCENT_BLUE);
        changePwBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        changePwBtn.addActionListener(e -> {
            String np=new String(newPw.getPassword()), cp=new String(confPw.getPassword());
            if(np.isEmpty()||curPw.getPassword().length==0){JOptionPane.showMessageDialog(this,"All fields required!","Error",JOptionPane.ERROR_MESSAGE);return;}
            if(!np.equals(cp)){JOptionPane.showMessageDialog(this,"Passwords do not match!","Error",JOptionPane.ERROR_MESSAGE);return;}
            if(np.length()<8){JOptionPane.showMessageDialog(this,"Password must be at least 8 characters!","Error",JOptionPane.ERROR_MESSAGE);return;}
            JOptionPane.showMessageDialog(this,"✔ Password updated successfully!","Success",JOptionPane.INFORMATION_MESSAGE);
            curPw.setText(""); newPw.setText(""); confPw.setText("");
        });
        pwCard.add(changePwBtn);

        // Login history + 2FA
        JPanel rightSec = new JPanel(new BorderLayout(0, 16));
        rightSec.setOpaque(false);

        // 2FA card
        JPanel tfaCard = card();
        tfaCard.setLayout(new BoxLayout(tfaCard, BoxLayout.Y_AXIS));
        tfaCard.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        tfaCard.add(label("Two-Factor Authentication", 14, TEXT_DARK));
        tfaCard.add(Box.createVerticalStrut(10));
        tfaCard.add(label("Protect your account with an extra layer of security.", 12, TEXT_GRAY));
        tfaCard.add(Box.createVerticalStrut(10));
        JPanel tfa2Row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); tfa2Row.setOpaque(false);
        JToggleButton smsBtn = new JToggleButton("SMS  ✔ Active"); smsBtn.setSelected(true);
        JToggleButton appBtn = new JToggleButton("Authenticator App");
        styleToggle(smsBtn, true); styleToggle(appBtn, false);
        smsBtn.addActionListener(e -> { styleToggle(smsBtn, smsBtn.isSelected()); });
        appBtn.addActionListener(e -> { styleToggle(appBtn, appBtn.isSelected()); });
        tfa2Row.add(smsBtn); tfa2Row.add(appBtn);
        tfaCard.add(tfa2Row);
        tfaCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        // Login history
        JPanel logCard = card();
        logCard.setLayout(new BorderLayout(0, 10));
        logCard.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        logCard.add(label("Login History", 14, TEXT_DARK), BorderLayout.NORTH);
        String[] lCols = {"Date & Time","Location","Device","Status"};
        DefaultTableModel lModel = new DefaultTableModel(lCols, 0){public boolean isCellEditable(int r,int c){return false;}};
        Object[][] logs = {
            {"Today 11:39","Multan, PK","Chrome / Windows","✔ Success"},
            {"Yesterday 09:12","Multan, PK","Mobile App / Android","✔ Success"},
            {"Jan 11 22:45","Lahore, PK","Firefox / Windows","✔ Success"},
            {"Jan 10 14:20","Karachi, PK","Chrome / Mac","⚠ New Location"},
            {"Jan 09 08:55","Multan, PK","Chrome / Windows","✔ Success"},
        };
        for (Object[] row : logs) lModel.addRow(row);
        JTable lTbl = makeTable(lModel);
        lTbl.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            public Component getTableCellRendererComponent(JTable t,Object v,boolean s,boolean f,int r,int c){
                super.getTableCellRendererComponent(t,v,s,f,r,c);
                setBackground(s?new Color(0xDBEAFE):(r%2==0?BG_WHITE:new Color(0xF8FAFC)));
                String val=String.valueOf(v);
                if(c==3) setForeground(val.startsWith("✔")?GREEN_CLR:new Color(0xF59E0B));
                else setForeground(TEXT_DARK);
                setFont(new Font("SansSerif",Font.PLAIN,12));
                setBorder(BorderFactory.createEmptyBorder(8,12,8,12));
                return this;
            }
        });
        JScrollPane lSp = new JScrollPane(lTbl);
        lSp.setBorder(BorderFactory.createLineBorder(BORDER_CLR));
        lSp.getViewport().setBackground(BG_WHITE);
        logCard.add(lSp, BorderLayout.CENTER);

        rightSec.add(tfaCard, BorderLayout.NORTH);
        rightSec.add(logCard, BorderLayout.CENTER);

        midRow.add(pwCard); midRow.add(rightSec);
        root.add(topRow, BorderLayout.NORTH);
        root.add(midRow, BorderLayout.CENTER);
        setContent(root);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  SETTINGS SCREEN
    // ══════════════════════════════════════════════════════════════════════════
    private void showSettings() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG_MAIN);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));

        JPanel midRow = new JPanel(new GridLayout(1, 2, 20, 0));
        midRow.setOpaque(false);

        // Profile settings
        JPanel profCard = card();
        profCard.setLayout(new BoxLayout(profCard, BoxLayout.Y_AXIS));
        profCard.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));

        // Avatar display
        JLabel bigAvatar = new JLabel() {
            @Override protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACCENT_BLUE); g2.fillOval(0,0,72,72);
                g2.setColor(Color.WHITE); g2.setFont(new Font("SansSerif",Font.BOLD,26));
                FontMetrics fm=g2.getFontMetrics();
                g2.drawString("AP",(72-fm.stringWidth("AP"))/2,(72+fm.getAscent()-fm.getDescent())/2);
            }
        };
        bigAvatar.setPreferredSize(new Dimension(72,72));
        bigAvatar.setMaximumSize(new Dimension(72,72));
        bigAvatar.setAlignmentX(Component.LEFT_ALIGNMENT);

        profCard.add(label("Profile Information", 14, TEXT_DARK));
        profCard.add(Box.createVerticalStrut(12));
        profCard.add(bigAvatar);
        profCard.add(Box.createVerticalStrut(14));

        JTextField fnField = dField(""); fnField.setText("Alexander Pierce");
        JTextField emField = dField(""); emField.setText("alexander@safeguard.com");
        JTextField phField = dField(""); phField.setText("+92 300 1234567");
        JTextField adField = dField(""); adField.setText("Multan, Punjab, Pakistan");
        JComboBox<String> currField = new JComboBox<>(new String[]{"PKR - Pakistani Rupee","USD - US Dollar","EUR - Euro","GBP - British Pound"});
        currField.setFont(new Font("SansSerif",Font.PLAIN,12));
        JComboBox<String> langField = new JComboBox<>(new String[]{"English","Urdu","Arabic","French"});
        langField.setFont(new Font("SansSerif",Font.PLAIN,12));

        profCard.add(dRow("Full Name:",  fnField));
        profCard.add(dRow("Email:",      emField));
        profCard.add(dRow("Phone:",      phField));
        profCard.add(dRow("Address:",    adField));
        profCard.add(dRow("Currency:",   currField));
        profCard.add(dRow("Language:",   langField));
        profCard.add(Box.createVerticalStrut(12));
        JButton saveBtn = solidButton("SAVE CHANGES", ACCENT_BLUE);
        saveBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        saveBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,"✔ Profile updated successfully!","Saved",JOptionPane.INFORMATION_MESSAGE));
        profCard.add(saveBtn);

        // Preferences / notifications
        JPanel prefCard = card();
        prefCard.setLayout(new BoxLayout(prefCard, BoxLayout.Y_AXIS));
        prefCard.setBorder(BorderFactory.createEmptyBorder(22, 24, 22, 24));
        prefCard.add(label("Notification Preferences", 14, TEXT_DARK));
        prefCard.add(Box.createVerticalStrut(14));

        String[][] prefs = {
            {"Email Notifications",     "Receive account alerts via email"},
            {"SMS Notifications",       "Receive alerts via text message"},
            {"Login Alerts",            "Alert on every new login"},
            {"Transaction Alerts",      "Alert on every transaction"},
            {"Low Balance Warning",     "Alert when balance < $1,000"},
            {"Monthly Statements",      "Receive monthly PDF statement"},
            {"Promotional Offers",      "Receive offers & promotions"},
        };
        boolean[] defaults = {true, true, true, true, false, true, false};
        for (int i = 0; i < prefs.length; i++) {
            JPanel row = new JPanel(new BorderLayout(8, 0)); row.setOpaque(false);
            row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
            row.setAlignmentX(Component.LEFT_ALIGNMENT);
            JPanel textCol = new JPanel(new GridLayout(2,1,0,2)); textCol.setOpaque(false);
            textCol.add(label(prefs[i][0], 12, TEXT_DARK));
            textCol.add(label(prefs[i][1], 10, TEXT_GRAY));
            JToggleButton tog = new JToggleButton(defaults[i]?"ON":"OFF"); tog.setSelected(defaults[i]);
            styleToggle(tog, defaults[i]);
            tog.addActionListener(e2 -> { tog.setText(tog.isSelected()?"ON":"OFF"); styleToggle(tog, tog.isSelected()); });
            tog.setPreferredSize(new Dimension(52,26));
            row.add(textCol, BorderLayout.CENTER); row.add(tog, BorderLayout.EAST);
            prefCard.add(row);
            JSeparator sep = new JSeparator(); sep.setForeground(BORDER_CLR);
            sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1)); sep.setAlignmentX(Component.LEFT_ALIGNMENT);
            prefCard.add(Box.createVerticalStrut(6)); prefCard.add(sep); prefCard.add(Box.createVerticalStrut(6));
        }
        JButton savePrefs = solidButton("SAVE PREFERENCES", ACCENT_GREEN);
        savePrefs.setAlignmentX(Component.LEFT_ALIGNMENT);
        savePrefs.addActionListener(e -> JOptionPane.showMessageDialog(this,"✔ Preferences saved!","Saved",JOptionPane.INFORMATION_MESSAGE));
        prefCard.add(Box.createVerticalStrut(10)); prefCard.add(savePrefs);

        midRow.add(profCard); midRow.add(prefCard);
        root.add(midRow, BorderLayout.CENTER);
        setContent(root);
    }

    // ── Shared helper for summary stat cards ───────────────────────────────────
    private JPanel summaryCard(String title, String value, Color accent, String sub) {
        JPanel c = card();
        c.setLayout(new BorderLayout(0, 4));
        c.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        JLabel t = label(title, 11, TEXT_GRAY);
        JLabel v = label(value, 20, accent); v.setFont(new Font("SansSerif",Font.BOLD,18));
        JLabel s = label(sub,   10, TEXT_GRAY);
        JPanel top2 = new JPanel(new BorderLayout()); top2.setOpaque(false);
        top2.add(t, BorderLayout.NORTH); top2.add(v, BorderLayout.CENTER);
        c.add(top2, BorderLayout.CENTER); c.add(s, BorderLayout.SOUTH);
        return c;
    }

    private void stylePwField(JPasswordField f) {
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_CLR,1,true),
            BorderFactory.createEmptyBorder(4,8,4,8)));
    }

    private void styleToggle(JToggleButton btn, boolean on) {
        btn.setFont(new Font("SansSerif",Font.BOLD,10));
        btn.setBackground(on ? ACCENT_BLUE : new Color(0xD1D5DB));
        btn.setForeground(Color.WHITE);
        btn.setBorderPainted(false); btn.setFocusPainted(false);
        btn.setOpaque(true);
    }

    // ── Line chart for investments ─────────────────────────────────────────────
    static class LineChartPanel extends JPanel {
        final int[] vals = {310,325,308,340,355,330,370,365,390,380,420,483};
        LineChartPanel(){ setOpaque(false); setPreferredSize(new Dimension(0,140)); }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2=(Graphics2D)g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int w=getWidth()-20, h=getHeight()-20, n=vals.length;
            int min=300, max=500;
            // Grid lines
            g2.setColor(new Color(0xE2E8F0)); g2.setStroke(new BasicStroke(1));
            for(int i=0;i<=4;i++){
                int y=10+(int)(h*i/4.0);
                g2.drawLine(10,y,w+10,y);
            }
            // Fill
            int[] px=new int[n], py=new int[n];
            for(int i=0;i<n;i++){
                px[i]=10+(int)(w*i/(n-1.0));
                py[i]=10+(int)(h*(1-(vals[i]-min)/(double)(max-min)));
            }
            int[] fx=new int[n+2], fy=new int[n+2];
            System.arraycopy(px,0,fx,0,n); System.arraycopy(py,0,fy,0,n);
            fx[n]=px[n-1]; fy[n]=h+10; fx[n+1]=px[0]; fy[n+1]=h+10;
            g2.setColor(new Color(0x1565C0,true)); g2.setColor(new Color(21,101,192,30));
            g2.fillPolygon(fx,fy,n+2);
            // Line
            g2.setColor(ACCENT_BLUE); g2.setStroke(new BasicStroke(2.5f));
            for(int i=0;i<n-1;i++) g2.drawLine(px[i],py[i],px[i+1],py[i+1]);
            // Dots
            g2.setColor(ACCENT_BLUE);
            for(int i=0;i<n;i++) g2.fillOval(px[i]-3,py[i]-3,6,6);
            // Labels
            g2.setFont(new Font("SansSerif",Font.PLAIN,9));
            g2.setColor(TEXT_GRAY);
            String[] months={"F","M","A","M","J","J","A","S","O","N","D","J"};
            for(int i=0;i<n;i++) g2.drawString(months[i],px[i]-3,h+20);
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  CHART PANELS (inner classes)
    // ══════════════════════════════════════════════════════════════════════════
    static class BarChartPanel extends JPanel {
        final int[]   vals   = {45,62,38,70,55,80,48,65,72,58,85,90};
        final Color[] colors = {new Color(0x1565C0), new Color(0x2E7D32)};
        BarChartPanel(){ setOpaque(false); }
        @Override protected void paintComponent(Graphics g){
            Graphics2D g2=(Graphics2D)g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int w=getWidth(),h=getHeight(),n=vals.length;
            int bw=Math.max(4,(w-(n-1)*3)/n);
            for(int i=0,x=0;i<n;i++,x+=bw+3){
                int bh=(int)(vals[i]/100.0*h);
                g2.setColor(colors[i%2]);
                g2.fillRoundRect(x,h-bh,bw,bh,3,3);
            }
        }
    }

    static class DonutChartPanel extends JPanel {
        final String[] lbls  = {"Shopping","Transport","Food","Other"};
        final double[] vals  = {35,25,25,15};
        final Color[]  cols  = {new Color(0x1565C0),new Color(0x2E7D32),new Color(0xF59E0B),new Color(0x9333EA)};
        DonutChartPanel(){ setOpaque(false); }
        @Override protected void paintComponent(Graphics g){
            Graphics2D g2=(Graphics2D)g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            int w=getWidth(),h=getHeight();
            int size=Math.min(w,h-60);
            int x=(w-size)/2,y=10;
            double start=-90;
            for(int i=0;i<vals.length;i++){
                double sw=vals[i]/100.0*360;
                g2.setColor(cols[i]);
                g2.fill(new Arc2D.Double(x,y,size,size,start,sw,Arc2D.PIE));
                start+=sw;
            }
            g2.setColor(BG_WHITE);
            int hole=size/3;
            g2.fillOval(x+(size-hole)/2,y+(size-hole)/2,hole,hole);
            // legend
            g2.setFont(new Font("SansSerif",Font.PLAIN,10));
            int ly=y+size+10;
            for(int i=0;i<lbls.length;i++){
                int lx=x+(i%2)*(size/2);
                int row2=(i/2);
                g2.setColor(cols[i]); g2.fillRect(lx,ly+row2*16,8,8);
                g2.setColor(TEXT_DARK); g2.drawString(lbls[i],lx+11,ly+row2*16+8);
            }
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  UI HELPERS
    // ══════════════════════════════════════════════════════════════════════════
    private JPanel card(){
        JPanel p=new JPanel(){
            @Override protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(CARD_SHADOW); g2.fillRoundRect(3,3,getWidth()-2,getHeight()-2,14,14);
                g2.setColor(BG_WHITE);   g2.fillRoundRect(0,0,getWidth()-4,getHeight()-4,14,14);
                g2.setColor(BORDER_CLR); g2.drawRoundRect(0,0,getWidth()-5,getHeight()-5,14,14);
            }
        };
        p.setOpaque(false); return p;
    }

    private JLabel label(String t,int sz,Color c){
        JLabel l=new JLabel(t); l.setFont(new Font("SansSerif",Font.PLAIN,sz)); l.setForeground(c); return l;
    }

    private JTable makeTable(DefaultTableModel model){
        JTable t=new JTable(model);
        t.setFont(new Font("SansSerif",Font.PLAIN,12));
        t.setForeground(TEXT_DARK); t.setBackground(BG_WHITE);
        t.setGridColor(BORDER_CLR); t.setRowHeight(40); t.setShowVerticalLines(false);
        t.getTableHeader().setFont(new Font("SansSerif",Font.BOLD,11));
        t.getTableHeader().setBackground(new Color(0xF1F5F9));
        t.getTableHeader().setForeground(TEXT_GRAY);
        t.getTableHeader().setBorder(BorderFactory.createMatteBorder(0,0,1,0,BORDER_CLR));
        t.setSelectionBackground(new Color(0xDBEAFE)); t.setSelectionForeground(TEXT_DARK);
        return t;
    }

    private JButton solidButton(String text, Color bg){
        JButton btn=new JButton(text){
            boolean h=false;
            {addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){h=true;repaint();}
                public void mouseExited(MouseEvent e){h=false;repaint();}
            });}
            @Override protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(h?bg.darker():bg); g2.fillRoundRect(0,0,getWidth(),getHeight(),8,8);
                g2.setColor(Color.WHITE); g2.setFont(getFont());
                FontMetrics fm=g2.getFontMetrics();
                g2.drawString(getText(),(getWidth()-fm.stringWidth(getText()))/2,(getHeight()+fm.getAscent()-fm.getDescent())/2);
            }
        };
        btn.setFont(new Font("SansSerif",Font.BOLD,12));
        btn.setPreferredSize(new Dimension(160,36));
        btn.setBorderPainted(false); btn.setFocusPainted(false); btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JButton qButton(String text, Color bg, Runnable action){
        JButton b=solidButton(text,bg);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE,38));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.addActionListener(e->action.run()); return b;
    }

    private JPanel dialogPanel(){
        JPanel p = new JPanel(new GridLayout(0, 1, 0, 8));
        p.setBackground(BG_WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        return p;
    }
    private JPanel dRow(String lbl, JComponent field){
        JPanel row = new JPanel(new BorderLayout(10, 0));
        row.setOpaque(false);
        row.setPreferredSize(new Dimension(420, 38));
        JLabel l = new JLabel(lbl);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(TEXT_GRAY);
        l.setPreferredSize(new Dimension(155, 34));
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        if (field instanceof JTextField || field instanceof JPasswordField) {
            field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_CLR, 1, true),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        }
        row.add(l, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        return row;
    }
    private JTextField dField(String ph){
        JTextField f=new JTextField();
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_CLR,1,true),
            BorderFactory.createEmptyBorder(4,8,4,8)));
        f.setPreferredSize(new Dimension(200,34)); return f;
    }
    private String fmt(double v){ return String.format("%,.2f",v); }

    // ══════════════════════════════════════════════════════════════════════════
    //  DATA MODELS
    // ══════════════════════════════════════════════════════════════════════════
    static class Account {
        String id,name,type,email;
        double balance;
        List<Transaction> transactions=new ArrayList<>();
        Account(String id,String name,String type,String email,double balance){
            this.id=id;this.name=name;this.type=type;this.email=email;this.balance=balance;
        }
        void deposit(double a){ balance+=a; addTx("Deposit","Income",a,now()); }
        void withdraw(double a){ balance-=a; addTx("Withdrawal","Expense",-a,now()); }
        void addTxDirect(String desc,String cat,double amt,String date){
            transactions.add(new Transaction(date,desc,cat,amt,balance));
        }
        void addTx(String desc,String cat,double amt,String date){
            transactions.add(0,new Transaction(date,desc,cat,amt,balance));
        }
        String now(){ return LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd")); }
    }

    static class Transaction {
        String date,desc,category;
        double amount,balAfter;
        Transaction(String date,String desc,String category,double amount,double balAfter){
            this.date=date;this.desc=desc;this.category=category;this.amount=amount;this.balAfter=balAfter;
        }
    }
}