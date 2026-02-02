package com.menulogger.ui;

import javax.swing.*;
import java.awt.*;

import com.menulogger.service.LogService;
import com.menulogger.service.TimeService;
import com.menulogger.util.GreenColorUtil;

public class MainFrame extends JFrame {

    private JTextArea textArea = new JTextArea();
    private JMenuItem greenItem = new JMenuItem("3) Random Green Hue");

    private TimeService timeService = new TimeService();
    private LogService logService = new LogService("log.txt");
    private GreenColorUtil greenUtil = new GreenColorUtil();

    public MainFrame() {

        setTitle("Menu Logger App");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        add(new JScrollPane(textArea));

        setJMenuBar(buildMenuBar());
    }

    private JMenuBar buildMenuBar() {

        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        JMenuItem timeItem = new JMenuItem("1) Print Date/Time");
        JMenuItem saveItem = new JMenuItem("2) Save Text");
        JMenuItem exitItem = new JMenuItem("4) Exit");

        timeItem.addActionListener(e -> printTime());
        saveItem.addActionListener(e -> saveText());
        greenItem.addActionListener(e -> changeGreen());
        exitItem.addActionListener(e -> System.exit(0));

        menu.add(timeItem);
        menu.add(saveItem);
        menu.add(greenItem);
        menu.add(exitItem);

        bar.add(menu);
        return bar;
    }

    private void printTime() {
        textArea.append(timeService.getNow() + "\n");
    }

    private void saveText() {
        try {
            logService.save(textArea.getText());
            JOptionPane.showMessageDialog(this, "Saved to log.txt");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "File error");
        }
    }

    private void changeGreen() {

        GreenColorUtil.GreenResult result = greenUtil.randomGreen();

        getContentPane().setBackground(result.color());

        textArea.setOpaque(false);
        ((JViewport) textArea.getParent()).setOpaque(false);

        greenItem.setText(
                String.format("3) Random Green Hue (h=%.3f)", result.hue())
        );
    }
}
