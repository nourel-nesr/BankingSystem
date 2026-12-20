package com.mycompany.bankingsystem;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class BankGUI {
    private static final Color SKY_BLUE = new Color(86, 190, 255);
    private static final Color OUTER_WHITE = Color.WHITE;
    private static final Color INK_WHITE = Color.WHITE;
    private static final Color BORDER_BLACK = Color.BLACK;
    private static final Color FIELD_BG = Color.WHITE;
    private static final Color FIELD_TEXT = new Color(25, 55, 80);
    private static final Color MENU_BTN_BG = new Color(116, 204, 255);

    private static final Font PROMPT_FONT = new Font("Serif", Font.BOLD | Font.ITALIC, 22);
    private static final Font ACTION_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Font EXIT_TITLE_FONT = new Font("Serif", Font.BOLD | Font.ITALIC, 20);
    private static final Font EXIT_MSG_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Font MONO_FONT = new Font("Monospaced", Font.PLAIN, 12);

    private final Bank bank = new Bank("JKNM");
    private final JFrame frame = new JFrame("JKNM Bank");
    private final JPanel rootPanel = new JPanel(new BorderLayout());

    private BankGUI() {
        Customer ali = new Customer("C1", "Ali", "01294042743");
        Customer mona = new Customer("C2", "Mona", "");
        bank.addCustomer(ali);
        bank.addCustomer(mona);

        bank.addAccount(new SavingsAccount("A1", ali, 5000));
        bank.addAccount(new CurrentAccount("A2", mona, 2000));
        bank.addAccount(new FixedDepositAccount("A3", ali, 10000, 6));
    }

    private void show() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(760, 780);
        frame.setMinimumSize(new Dimension(620, 680));
        frame.setLocationRelativeTo(null);
        frame.setContentPane(rootPanel);
        showMainMenu();
        frame.setVisible(true);
    }

    private void setScreen(JPanel cardContent) {
        rootPanel.removeAll();
        rootPanel.setBackground(OUTER_WHITE);

        JPanel topBanner = new JPanel(new BorderLayout());
        topBanner.setBackground(SKY_BLUE);
        topBanner.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, BORDER_BLACK));
        topBanner.setPreferredSize(new Dimension(0, 118));
        topBanner.add(new BankLogoPanel(), BorderLayout.CENTER);

        JPanel outerStage = new JPanel(new GridBagLayout());
        outerStage.setBackground(OUTER_WHITE);
        outerStage.setBorder(BorderFactory.createEmptyBorder(26, 75, 26, 75));

        JPanel cardBox = new JPanel(new BorderLayout());
        cardBox.setBackground(SKY_BLUE);
        cardBox.setBorder(BorderFactory.createLineBorder(BORDER_BLACK, 2));
        cardBox.add(cardContent, BorderLayout.CENTER);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        outerStage.add(cardBox, gbc);

        rootPanel.add(topBanner, BorderLayout.NORTH);
        rootPanel.add(outerStage, BorderLayout.CENTER);
        rootPanel.revalidate();
        rootPanel.repaint();
    }

    private void showMainMenu() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBackground(SKY_BLUE);
        menuPanel.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel prompt = new JLabel("choose an action from the following", SwingConstants.CENTER);
        prompt.setFont(PROMPT_FONT);
        prompt.setForeground(INK_WHITE);
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuPanel.add(prompt);
        menuPanel.add(Box.createVerticalStrut(16));

        addMenuLink(menuPanel, "Add Customer", this::showAddCustomer);
        addMenuLink(menuPanel, "Open Account", this::showOpenAccount);
        addMenuLink(menuPanel, "Deposit", this::showDeposit);
        addMenuLink(menuPanel, "Withdraw", this::showWithdraw);
        addMenuLink(menuPanel, "Transfer", this::showTransfer);
        addMenuLink(menuPanel, "Month End (interest and fees)", this::showMonthEnd);
        addMenuLink(menuPanel, "Print Statement", this::showPrintStatement);
        addMenuLink(menuPanel, "Print All Statements", this::showPrintAllStatements);
        addMenuLink(menuPanel, "List All", this::showListAll);
        addMenuLink(menuPanel, "New Loan", this::showNewLoan);
        addMenuLink(menuPanel, "Pay Loan", this::showPayLoan);
        addMenuLink(menuPanel, "Close Account", this::showCloseAccount);
        addMenuLink(menuPanel, "Exit", this::showExitScreen);

        setScreen(menuPanel);
    }

    private void addMenuLink(JPanel container, String labelText, Runnable action) {
        JButton btn = new JButton(labelText);
        btn.setFont(ACTION_FONT);
        btn.setForeground(INK_WHITE);
        btn.setBackground(MENU_BTN_BG);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(330, 34));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INK_WHITE, 1),
                BorderFactory.createEmptyBorder(5, 16, 5, 16)
        ));
        btn.addActionListener(e -> action.run());
        container.add(btn);
        container.add(Box.createVerticalStrut(7));
    }

    private JPanel buildActionPage(String titleText, JPanel formPanel, JTextArea resultArea) {
        JPanel page = new JPanel(new BorderLayout(0, 12));
        page.setBackground(SKY_BLUE);
        page.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));

        JLabel title = new JLabel(titleText, SwingConstants.CENTER);
        title.setFont(PROMPT_FONT);
        title.setForeground(INK_WHITE);
        page.add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 12));
        center.setBackground(SKY_BLUE);
        if (formPanel != null) {
            center.add(formPanel, BorderLayout.NORTH);
        }

        resultArea.setEditable(false);
        resultArea.setFont(MONO_FONT);
        resultArea.setBackground(FIELD_BG);
        resultArea.setForeground(FIELD_TEXT);
        resultArea.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scroll = new JScrollPane(resultArea);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_BLACK, 1));
        center.add(scroll, BorderLayout.CENTER);
        page.add(center, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel();
        bottomBar.setBackground(SKY_BLUE);
        JButton backBtn = makeSolidButton("Back to Menu");
        backBtn.addActionListener(e -> showMainMenu());
        bottomBar.add(backBtn);
        page.add(bottomBar, BorderLayout.SOUTH);

        return page;
    }

    private JPanel makeFormGrid(int rows) {
        JPanel grid = new JPanel(new GridLayout(rows, 2, 10, 8));
        grid.setBackground(SKY_BLUE);
        return grid;
    }

    private JLabel makeFormLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(LABEL_FONT);
        lbl.setForeground(INK_WHITE);
        return lbl;
    }

    private JTextField makeField(String initialText) {
        JTextField tf = new JTextField(initialText);
        tf.setFont(ACTION_FONT);
        tf.setBackground(FIELD_BG);
        tf.setForeground(FIELD_TEXT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_BLACK, 1),
                BorderFactory.createEmptyBorder(4, 7, 4, 7)
        ));
        return tf;
    }

    private JButton makeSolidButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(LABEL_FONT);
        btn.setBackground(FIELD_BG);
        btn.setForeground(FIELD_TEXT);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_BLACK, 1),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)
        ));
        return btn;
    }

    private double parseAmount(String raw) {
        String clean;
        if (raw == null) {
            clean = "";
        } else {
            clean = raw.trim();
        }
        if (clean.equals("")) {
            JOptionPane.showMessageDialog(frame, "Please enter an amount.");
            return -1;
        }
        int dotCount = 0;
        int i = 0;
        while (i < clean.length()) {
            char ch = clean.charAt(i);
            if (ch == '.') {
                dotCount++;
                if (dotCount > 1) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number.");
                    return -1;
                }
            } else if (ch < '0' || ch > '9') {
                JOptionPane.showMessageDialog(frame, "Please enter digits only.");
                return -1;
            }
            i++;
        }
        double val = Double.parseDouble(clean);
        if (val <= 0) {
            JOptionPane.showMessageDialog(frame, "Amount must be greater than zero.");
            return -1;
        }
        return val;
    }

    private void showAddCustomer() {
        JTextField idField = makeField("");
        JTextField nameField = makeField("");
        JTextField phoneField = makeField("");
        JTextArea area = new JTextArea(7, 40);

        JPanel form = makeFormGrid(4);
        form.add(makeFormLabel("Customer ID:"));
        form.add(idField);
        form.add(makeFormLabel("Full Name:"));
        form.add(nameField);
        form.add(makeFormLabel("Phone (optional):"));
        form.add(phoneField);

        JButton submit = makeSolidButton("Add Customer");
        submit.addActionListener(e -> {
            Customer c = new Customer(idField.getText().trim(), nameField.getText().trim(), phoneField.getText().trim());
            bank.addCustomer(c);
            area.setText(bank.getLastMessage() + "\n" + c.toString());
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Add Customer", form, area));
    }

    private void showOpenAccount() {
        JTextField custIdField = makeField("C1");
        JTextField typeField = makeField("1");
        JTextField accNumField = makeField("");
        JTextField openBalField = makeField("500");
        JTextArea area = new JTextArea(7, 40);

        JPanel form = makeFormGrid(5);
        form.add(makeFormLabel("Customer ID:"));
        form.add(custIdField);
        form.add(makeFormLabel("Type (1=Savings, 2=Current, 3=Fixed):"));
        form.add(typeField);
        form.add(makeFormLabel("New Account Number:"));
        form.add(accNumField);
        form.add(makeFormLabel("Opening Balance:"));
        form.add(openBalField);

        JButton submit = makeSolidButton("Open Account");
        submit.addActionListener(e -> {
            Customer owner = bank.findCustomer(custIdField.getText().trim());
            if (owner == null) {
                area.setText("Customer not found.");
                return;
            }
            double opening = parseAmount(openBalField.getText());
            if (opening < 0) {
                return;
            }
            String t = typeField.getText().trim();
            String num = accNumField.getText().trim();
            Account acc;
            if (t.equals("1")) {
                acc = new SavingsAccount(num, owner, opening);
            } else if (t.equals("2")) {
                acc = new CurrentAccount(num, owner, opening);
            } else if (t.equals("3")) {
                acc = new FixedDepositAccount(num, owner, opening);
            } else {
                area.setText("Unknown account type. Use 1, 2, or 3.");
                return;
            }
            if (bank.addAccount(acc)) {
                area.setText("Account opened.\n" + acc.getStatement());
            } else {
                area.setText(bank.getLastMessage());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Open Account", form, area));
    }

    private void showDeposit() {
        JTextField accField = makeField("A1");
        JTextField amtField = makeField("100");
        JTextArea area = new JTextArea(8, 40);

        JPanel form = makeFormGrid(3);
        form.add(makeFormLabel("Account Number:"));
        form.add(accField);
        form.add(makeFormLabel("Amount:"));
        form.add(amtField);

        JButton submit = makeSolidButton("Deposit");
        submit.addActionListener(e -> {
            Account acc = bank.findAccount(accField.getText().trim());
            if (acc == null) {
                area.setText("Account not found.");
                return;
            }
            double amt = parseAmount(amtField.getText());
            if (amt < 0) {
                return;
            }
            if (acc.deposit(amt)) {
                area.setText("Done. Balance: " + acc.getBalance() + "\n\n" + acc.getStatement());
            } else {
                area.setText(acc.getLastMessage());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Deposit", form, area));
    }

    private void showWithdraw() {
        JTextField accField = makeField("A1");
        JTextField amtField = makeField("100");
        JTextArea area = new JTextArea(8, 40);

        JPanel form = makeFormGrid(3);
        form.add(makeFormLabel("Account Number:"));
        form.add(accField);
        form.add(makeFormLabel("Amount:"));
        form.add(amtField);

        JButton submit = makeSolidButton("Withdraw");
        submit.addActionListener(e -> {
            Account acc = bank.findAccount(accField.getText().trim());
            if (acc == null) {
                area.setText("Account not found.");
                return;
            }
            double amt = parseAmount(amtField.getText());
            if (amt < 0) {
                return;
            }
            if (acc.withdraw(amt)) {
                area.setText("Done. Balance: " + acc.getBalance() + "\n\n" + acc.getStatement());
            } else {
                area.setText(acc.getLastMessage());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Withdraw", form, area));
    }

    private void showTransfer() {
        JTextField fromField = makeField("A1");
        JTextField toField = makeField("A2");
        JTextField amtField = makeField("100");
        JTextArea area = new JTextArea(8, 40);

        JPanel form = makeFormGrid(4);
        form.add(makeFormLabel("From Account:"));
        form.add(fromField);
        form.add(makeFormLabel("To Account:"));
        form.add(toField);
        form.add(makeFormLabel("Amount:"));
        form.add(amtField);

        JButton submit = makeSolidButton("Transfer");
        submit.addActionListener(e -> {
            Account from = bank.findAccount(fromField.getText().trim());
            Account to = bank.findAccount(toField.getText().trim());
            double amt = parseAmount(amtField.getText());
            if (amt < 0) {
                return;
            }
            Transfer t = new Transfer(from, to, amt);
            if (t.execute()) {
                area.setText("Transfer complete.\n\n" + from.getStatement());
            } else {
                area.setText(t.getLastMessage());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Transfer", form, area));
    }

    private void showMonthEnd() {
        JTextArea area = new JTextArea(12, 40);
        JButton runBtn = makeSolidButton("Run Month End");
        runBtn.addActionListener(e -> {
            bank.runMonthEnd();
            String text = "Month end applied.\n\n";
            for (Statementable s : bank.getStatementItems()) {
                text = text + s.getStatement() + "\n";
            }
            area.setText(text);
        });

        JPanel topForm = new JPanel();
        topForm.setBackground(SKY_BLUE);
        topForm.add(runBtn);

        setScreen(buildActionPage("Month End (interest and fees)", topForm, area));
    }

    private void showPrintStatement() {
        JTextField accField = makeField("A1");
        JTextArea area = new JTextArea(10, 40);

        JPanel form = makeFormGrid(2);
        form.add(makeFormLabel("Account Number:"));
        form.add(accField);

        JButton submit = makeSolidButton("Show Statement");
        submit.addActionListener(e -> {
            Account acc = bank.findAccount(accField.getText().trim());
            if (acc == null) {
                area.setText("Account not found.");
            } else {
                area.setText(acc.getStatement());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Print Statement", form, area));
    }

    private void showPrintAllStatements() {
        JTextArea area = new JTextArea(14, 40);
        String text = "";
        for (Statementable s : bank.getStatementItems()) {
            text = text + s.getStatement() + "\n";
        }
        if (text.equals("")) {
            text = "No statements available.";
        }
        area.setText(text);
        setScreen(buildActionPage("Print All Statements", null, area));
    }

    private void showListAll() {
        JTextArea area = new JTextArea(14, 40);
        String text = "=== Customers ===\n";
        for (Customer c : bank.getCustomers()) {
            text = text + c.toString() + "\n";
        }
        text = text + "\n=== Accounts ===\n";
        for (Account a : bank.getAllAccounts()) {
            text = text + a.toString() + "\n";
        }
        area.setText(text);
        setScreen(buildActionPage("List All", null, area));
    }

    private void showNewLoan() {
        JTextField loanIdField = makeField("");
        JTextField custIdField = makeField("C1");
        JTextField amtField = makeField("1000");
        JTextArea area = new JTextArea(7, 40);

        JPanel form = makeFormGrid(4);
        form.add(makeFormLabel("Loan ID:"));
        form.add(loanIdField);
        form.add(makeFormLabel("Borrower Customer ID:"));
        form.add(custIdField);
        form.add(makeFormLabel("Loan Amount:"));
        form.add(amtField);

        JButton submit = makeSolidButton("Create Loan");
        submit.addActionListener(e -> {
            Customer borrower = bank.findCustomer(custIdField.getText().trim());
            if (borrower == null) {
                area.setText("Customer not found.");
                return;
            }
            double amt = parseAmount(amtField.getText());
            if (amt < 0) {
                return;
            }
            Loan loan = new Loan(loanIdField.getText().trim(), borrower, amt);
            if (bank.addLoan(loan)) {
                area.setText("Loan added.\n" + loan.getStatement());
            } else {
                area.setText(bank.getLastMessage());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("New Loan", form, area));
    }

    private void showPayLoan() {
        JTextField loanIdField = makeField("");
        JTextField amtField = makeField("200");
        JTextArea area = new JTextArea(8, 40);

        JPanel form = makeFormGrid(3);
        form.add(makeFormLabel("Loan ID:"));
        form.add(loanIdField);
        form.add(makeFormLabel("Payment Amount:"));
        form.add(amtField);

        JButton submit = makeSolidButton("Pay Loan");
        submit.addActionListener(e -> {
            Loan loan = bank.findLoan(loanIdField.getText().trim());
            if (loan == null) {
                area.setText("Loan not found.");
                return;
            }
            double amt = parseAmount(amtField.getText());
            if (amt < 0) {
                return;
            }
            if (loan.pay(amt)) {
                area.setText("Payment recorded.\n" + loan.getStatement());
            } else {
                area.setText(loan.getLastMessage());
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Pay Loan", form, area));
    }

    private void showCloseAccount() {
        JTextField accField = makeField("A2");
        JTextArea area = new JTextArea(8, 40);

        JPanel form = makeFormGrid(2);
        form.add(makeFormLabel("Account Number:"));
        form.add(accField);

        JButton submit = makeSolidButton("Close Account");
        submit.addActionListener(e -> {
            double payout = bank.closeAccount(accField.getText().trim());
            if (payout < 0) {
                area.setText(bank.getLastMessage());
            } else {
                area.setText("Account closed. Paid out: " + payout);
            }
        });
        form.add(new JLabel(""));
        form.add(submit);

        setScreen(buildActionPage("Close Account", form, area));
    }

    private void showExitScreen() {
        JPanel exitCard = new JPanel(new BorderLayout());
        exitCard.setBackground(SKY_BLUE);
        exitCard.setBorder(BorderFactory.createEmptyBorder(18, 24, 24, 24));

        JLabel topExit = new JLabel("Exit", SwingConstants.CENTER);
        topExit.setFont(EXIT_TITLE_FONT);
        topExit.setForeground(INK_WHITE);
        exitCard.add(topExit, BorderLayout.NORTH);

        JLabel thanks = new JLabel("THANK YOU FOR CHOOSING JKNM BANK!", SwingConstants.CENTER);
        thanks.setFont(EXIT_MSG_FONT);
        thanks.setForeground(INK_WHITE);
        exitCard.add(thanks, BorderLayout.CENTER);

        setScreen(exitCard);
    }

    private static class BankLogoPanel extends JPanel {
        BankLogoPanel() {
            setBackground(SKY_BLUE);
            setOpaque(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cx = getWidth() / 2;
            int topY = 14;

            g2.setColor(Color.WHITE);
            int roofW = 72;
            int[] px = { cx - roofW / 2, cx, cx + roofW / 2 };
            int[] py = { topY + 14, topY, topY + 14 };
            g2.fillPolygon(px, py, 3);
            g2.fillRect(cx - 32, topY + 15, 64, 5);

            g2.setColor(SKY_BLUE);
            g2.fillOval(cx - 5, topY + 7, 10, 6);

            g2.setColor(Color.WHITE);
            int colTop = topY + 22;
            int colH = 26;
            int[] colX = { cx - 26, cx - 10, cx + 6, cx + 22 };
            int i = 0;
            while (i < colX.length) {
                g2.fillRect(colX[i], colTop, 5, colH);
                i++;
            }
            g2.fillRect(cx - 32, colTop + colH, 64, 5);

            g2.setFont(new Font("Serif", Font.ITALIC, 11));
            String line1 = "JKNM";
            String line2 = "bank";
            int w1 = g2.getFontMetrics().stringWidth(line1);
            int w2 = g2.getFontMetrics().stringWidth(line2);
            int textY = colTop + colH + 16;
            g2.drawString(line1, cx - w1 / 2, textY);
            g2.drawString(line2, cx - w2 / 2, textY + 11);
            g2.setStroke(new BasicStroke(1f));
            g2.drawLine(cx - w2 / 2, textY + 13, cx + w2 / 2, textY + 13);

            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankGUI().show());
    }
}
