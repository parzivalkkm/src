// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsetsChooserPanel.java

package org.jfree.ui;

import java.awt.*;
import java.util.ResourceBundle;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import org.jfree.util.ResourceBundleWrapper;

// Referenced classes of package org.jfree.ui:
//            IntegerDocument

public class InsetsChooserPanel extends JPanel
{

    public InsetsChooserPanel()
    {
        this(new Insets(0, 0, 0, 0));
    }

    public InsetsChooserPanel(Insets current)
    {
        current = current != null ? current : new Insets(0, 0, 0, 0);
        topValueEditor = new JTextField(new IntegerDocument(), "" + current.top, 0);
        leftValueEditor = new JTextField(new IntegerDocument(), "" + current.left, 0);
        bottomValueEditor = new JTextField(new IntegerDocument(), "" + current.bottom, 0);
        rightValueEditor = new JTextField(new IntegerDocument(), "" + current.right, 0);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new TitledBorder(localizationResources.getString("Insets")));
        panel.add(new JLabel(localizationResources.getString("Top")), new GridBagConstraints(1, 0, 3, 1, 0.0D, 0.0D, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        panel.add(new JLabel(" "), new GridBagConstraints(1, 1, 1, 1, 0.0D, 0.0D, 10, 1, new Insets(0, 12, 0, 12), 8, 0));
        panel.add(topValueEditor, new GridBagConstraints(2, 1, 1, 1, 0.0D, 0.0D, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        panel.add(new JLabel(" "), new GridBagConstraints(3, 1, 1, 1, 0.0D, 0.0D, 10, 1, new Insets(0, 12, 0, 11), 8, 0));
        panel.add(new JLabel(localizationResources.getString("Left")), new GridBagConstraints(0, 2, 1, 1, 0.0D, 0.0D, 10, 1, new Insets(0, 4, 0, 4), 0, 0));
        panel.add(leftValueEditor, new GridBagConstraints(1, 2, 1, 1, 0.0D, 0.0D, 10, 1, new Insets(0, 0, 0, 0), 0, 0));
        panel.add(new JLabel(" "), new GridBagConstraints(2, 2, 1, 1, 0.0D, 0.0D, 10, 0, new Insets(0, 12, 0, 12), 8, 0));
        panel.add(rightValueEditor, new GridBagConstraints(3, 2, 1, 1, 0.0D, 0.0D, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        panel.add(new JLabel(localizationResources.getString("Right")), new GridBagConstraints(4, 2, 1, 1, 0.0D, 0.0D, 10, 0, new Insets(0, 4, 0, 4), 0, 0));
        panel.add(bottomValueEditor, new GridBagConstraints(2, 3, 1, 1, 0.0D, 0.0D, 10, 2, new Insets(0, 0, 0, 0), 0, 0));
        panel.add(new JLabel(localizationResources.getString("Bottom")), new GridBagConstraints(1, 4, 3, 1, 0.0D, 0.0D, 10, 0, new Insets(0, 0, 0, 0), 0, 0));
        setLayout(new BorderLayout());
        add(panel, "Center");
    }

    public Insets getInsetsValue()
    {
        return new Insets(Math.abs(stringToInt(topValueEditor.getText())), Math.abs(stringToInt(leftValueEditor.getText())), Math.abs(stringToInt(bottomValueEditor.getText())), Math.abs(stringToInt(rightValueEditor.getText())));
    }

    protected int stringToInt(String value)
    {
        value = value.trim();
        if(value.length() == 0)
            return 0;
        return Integer.parseInt(value);
        NumberFormatException e;
        e;
        return 0;
    }

    public void removeNotify()
    {
        super.removeNotify();
        removeAll();
    }

    private JTextField topValueEditor;
    private JTextField leftValueEditor;
    private JTextField bottomValueEditor;
    private JTextField rightValueEditor;
    protected static ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.ui.LocalizationBundle");

}
