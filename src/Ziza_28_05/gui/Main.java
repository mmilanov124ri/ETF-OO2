package Ziza_28_05.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class Crtez extends Canvas {
    @Override
    public void paint(Graphics g) {
        g.drawLine(0, 0, 200, 200);
    }
}

class Prozor extends Frame {
    private Crtez crtez = new Crtez();

    public Prozor() {
        super("Crtanje");
        this.setSize(400, 400);

        //this.setLayout(new FlowLayout());

        this.setVisible(true); // prikazuje frame u odvojenoj niti

        this.addWindowListener(new  WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                Prozor.this.dispose();
            }
        });

        Button start = new Button("Start");
        start.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Clicked...");
            }
        });
        Panel panel = new Panel();
        panel.setLayout(new FlowLayout());
        panel.add(BorderLayout.CENTER, start);

        Button pause = new Button("Pause");
        panel.add(pause);
        Button reset = new Button("Reset");
        panel.add(reset);

        this.setVisible(true);
        this.add(BorderLayout.NORTH, panel);
        this.add(BorderLayout.CENTER, crtez);

    }
}

public class Main {

    public static void main(String[] args) {
        new Prozor();
        System.out.println("Program");
    }
}
