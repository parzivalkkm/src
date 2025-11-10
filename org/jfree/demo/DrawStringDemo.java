// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DrawStringDemo.java

package org.jfree.demo;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import org.jfree.ui.*;

// Referenced classes of package org.jfree.demo:
//            DrawStringPanel

public class DrawStringDemo extends ApplicationFrame
    implements ActionListener, ChangeListener
{

    public DrawStringDemo(String title)
    {
        super(title);
        setContentPane(createContentPane());
    }

    public void actionPerformed(ActionEvent event)
    {
        if(event.getActionCommand().equals("fontButton.clicked"))
            displayFontDialog();
        if(event.getActionCommand().equals("combo1.changed"))
            handleCombo1Change();
        if(event.getActionCommand().equals("combo2.changed"))
            handleCombo2Change();
        if(event.getActionCommand().equals("combo3.changed"))
            handleCombo3Change();
    }

    public void stateChanged(ChangeEvent event)
    {
        int r = slider.getValue();
        double angle = 6.2831853071795862D * ((double)r / 360D);
        drawStringPanel2.setAngle(angle);
        drawStringPanel2.invalidate();
        drawStringPanel2.repaint();
    }

    private void handleCombo1Change()
    {
        String text = combo1.getSelectedItem().toString();
        drawStringPanel1.setAnchor(convertStringToAnchor(text));
        drawStringPanel1.invalidate();
        drawStringPanel1.repaint();
    }

    private void handleCombo2Change()
    {
        String text = combo2.getSelectedItem().toString();
        drawStringPanel2.setAnchor(convertStringToAnchor(text));
        drawStringPanel2.invalidate();
        drawStringPanel2.repaint();
    }

    private void handleCombo3Change()
    {
        String text = combo3.getSelectedItem().toString();
        drawStringPanel2.setRotationAnchor(convertStringToAnchor(text));
        drawStringPanel2.invalidate();
        drawStringPanel2.repaint();
    }

    private JPanel createContentPane()
    {
        JPanel content = new JPanel(new BorderLayout());
        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Alignment", createTab1Content());
        tabs.add("Rotation", createTab2Content());
        content.add(tabs);
        return content;
    }

    private JPanel createTab1Content()
    {
        JPanel content = new JPanel(new BorderLayout());
        combo1 = new JComboBox();
        combo1.setActionCommand("combo1.changed");
        populateTextAnchorCombo(combo1);
        combo1.addActionListener(this);
        JPanel controls = new JPanel();
        controls.add(combo1);
        JButton fontButton = new JButton("Select Font...");
        fontButton.setActionCommand("fontButton.clicked");
        fontButton.addActionListener(this);
        controls.add(fontButton);
        content.add(controls, "North");
        drawStringPanel1 = new DrawStringPanel("0123456789", false);
        content.add(drawStringPanel1);
        return content;
    }

    private JPanel createTab2Content()
    {
        JPanel content = new JPanel(new BorderLayout());
        JPanel controls = new JPanel();
        controls.add(new JLabel("Text anchor: "));
        combo2 = new JComboBox();
        populateTextAnchorCombo(combo2);
        combo2.setActionCommand("combo2.changed");
        combo2.addActionListener(this);
        controls.add(combo2);
        controls.add(new JLabel("Rotation anchor: "));
        combo3 = new JComboBox();
        populateTextAnchorCombo(combo3);
        combo3.setActionCommand("combo3.changed");
        combo3.addActionListener(this);
        controls.add(combo3);
        slider = new JSlider(1, 0, 360, 0);
        slider.setMajorTickSpacing(45);
        slider.setMinorTickSpacing(5);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setPaintTrack(true);
        slider.addChangeListener(this);
        content.add(controls, "North");
        content.add(slider, "West");
        drawStringPanel2 = new DrawStringPanel("Rotated Text", true);
        content.add(drawStringPanel2);
        return content;
    }

    private void displayFontDialog()
    {
        FontChooserPanel panel = new FontChooserPanel(drawStringPanel1.getFont());
        int result = JOptionPane.showConfirmDialog(this, panel, "Font Selection", 2, -1);
        if(result == 0)
        {
            drawStringPanel1.setFont(panel.getSelectedFont());
            drawStringPanel2.setFont(panel.getSelectedFont());
        }
    }

    private void populateTextAnchorCombo(JComboBox combo)
    {
        combo.addItem("TextAnchor.TOP_LEFT");
        combo.addItem("TextAnchor.TOP_CENTER");
        combo.addItem("TextAnchor.TOP_RIGHT");
        combo.addItem("TextAnchor.HALF_ASCENT_LEFT");
        combo.addItem("TextAnchor.HALF_ASCENT_CENTER");
        combo.addItem("TextAnchor.HALF_ASCENT_RIGHT");
        combo.addItem("TextAnchor.CENTER_LEFT");
        combo.addItem("TextAnchor.CENTER");
        combo.addItem("TextAnchor.CENTER_RIGHT");
        combo.addItem("TextAnchor.BASELINE_LEFT");
        combo.addItem("TextAnchor.BASELINE_CENTER");
        combo.addItem("TextAnchor.BASELINE_RIGHT");
        combo.addItem("TextAnchor.BOTTOM_LEFT");
        combo.addItem("TextAnchor.BOTTOM_CENTER");
        combo.addItem("TextAnchor.BOTTOM_RIGHT");
    }

    private TextAnchor convertStringToAnchor(String text)
    {
        if(text.equals("TextAnchor.TOP_LEFT"))
            return TextAnchor.TOP_LEFT;
        if(text.equals("TextAnchor.TOP_CENTER"))
            return TextAnchor.TOP_CENTER;
        if(text.equals("TextAnchor.TOP_RIGHT"))
            return TextAnchor.TOP_RIGHT;
        if(text.equals("TextAnchor.CENTER_LEFT"))
            return TextAnchor.CENTER_LEFT;
        if(text.equals("TextAnchor.CENTER"))
            return TextAnchor.CENTER;
        if(text.equals("TextAnchor.CENTER_RIGHT"))
            return TextAnchor.CENTER_RIGHT;
        if(text.equals("TextAnchor.HALF_ASCENT_LEFT"))
            return TextAnchor.HALF_ASCENT_LEFT;
        if(text.equals("TextAnchor.HALF_ASCENT_CENTER"))
            return TextAnchor.HALF_ASCENT_CENTER;
        if(text.equals("TextAnchor.HALF_ASCENT_RIGHT"))
            return TextAnchor.HALF_ASCENT_RIGHT;
        if(text.equals("TextAnchor.BASELINE_LEFT"))
            return TextAnchor.BASELINE_LEFT;
        if(text.equals("TextAnchor.BASELINE_CENTER"))
            return TextAnchor.BASELINE_CENTER;
        if(text.equals("TextAnchor.BASELINE_RIGHT"))
            return TextAnchor.BASELINE_RIGHT;
        if(text.equals("TextAnchor.BOTTOM_LEFT"))
            return TextAnchor.BOTTOM_LEFT;
        if(text.equals("TextAnchor.BOTTOM_CENTER"))
            return TextAnchor.BOTTOM_CENTER;
        if(text.equals("TextAnchor.BOTTOM_RIGHT"))
            return TextAnchor.BOTTOM_RIGHT;
        else
            return null;
    }

    public static void main(String args[])
    {
        DrawStringDemo demo = new DrawStringDemo("DrawString Demo");
        demo.pack();
        RefineryUtilities.centerFrameOnScreen(demo);
        demo.setVisible(true);
    }

    private JComboBox combo1;
    private JComboBox combo2;
    private JComboBox combo3;
    private JSlider slider;
    private DrawStringPanel drawStringPanel1;
    private DrawStringPanel drawStringPanel2;
}
