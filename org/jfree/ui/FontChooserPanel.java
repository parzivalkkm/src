// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontChooserPanel.java

package org.jfree.ui;

import java.awt.*;
import java.util.ResourceBundle;
import javax.swing.*;
import org.jfree.util.ResourceBundleWrapper;

public class FontChooserPanel extends JPanel
{

    public FontChooserPanel(Font font)
    {
        GraphicsEnvironment g = GraphicsEnvironment.getLocalGraphicsEnvironment();
        String fonts[] = g.getAvailableFontFamilyNames();
        setLayout(new BorderLayout());
        JPanel right = new JPanel(new BorderLayout());
        JPanel fontPanel = new JPanel(new BorderLayout());
        fontPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), localizationResources.getString("Font")));
        fontlist = new JList(fonts);
        JScrollPane fontpane = new JScrollPane(fontlist);
        fontpane.setBorder(BorderFactory.createEtchedBorder());
        fontPanel.add(fontpane);
        add(fontPanel);
        JPanel sizePanel = new JPanel(new BorderLayout());
        sizePanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), localizationResources.getString("Size")));
        sizelist = new JList(SIZES);
        JScrollPane sizepane = new JScrollPane(sizelist);
        sizepane.setBorder(BorderFactory.createEtchedBorder());
        sizePanel.add(sizepane);
        JPanel attributes = new JPanel(new GridLayout(1, 2));
        bold = new JCheckBox(localizationResources.getString("Bold"));
        italic = new JCheckBox(localizationResources.getString("Italic"));
        attributes.add(bold);
        attributes.add(italic);
        attributes.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), localizationResources.getString("Attributes")));
        right.add(sizePanel, "Center");
        right.add(attributes, "South");
        add(right, "East");
        setSelectedFont(font);
    }

    public Font getSelectedFont()
    {
        return new Font(getSelectedName(), getSelectedStyle(), getSelectedSize());
    }

    public String getSelectedName()
    {
        return (String)fontlist.getSelectedValue();
    }

    public int getSelectedStyle()
    {
        if(bold.isSelected() && italic.isSelected())
            return 3;
        if(bold.isSelected())
            return 1;
        return !italic.isSelected() ? 0 : 2;
    }

    public int getSelectedSize()
    {
        String selected = (String)sizelist.getSelectedValue();
        if(selected != null)
            return Integer.parseInt(selected);
        else
            return 10;
    }

    public void setSelectedFont(Font font)
    {
        if(font == null)
            throw new NullPointerException();
        bold.setSelected(font.isBold());
        italic.setSelected(font.isItalic());
        String fontName = font.getName();
        ListModel model = fontlist.getModel();
        fontlist.clearSelection();
        int i = 0;
        do
        {
            if(i >= model.getSize())
                break;
            if(fontName.equals(model.getElementAt(i)))
            {
                fontlist.setSelectedIndex(i);
                break;
            }
            i++;
        } while(true);
        String fontSize = String.valueOf(font.getSize());
        model = sizelist.getModel();
        sizelist.clearSelection();
        int i = 0;
        do
        {
            if(i >= model.getSize())
                break;
            if(fontSize.equals(model.getElementAt(i)))
            {
                sizelist.setSelectedIndex(i);
                break;
            }
            i++;
        } while(true);
    }

    public static final String SIZES[] = {
        "9", "10", "11", "12", "14", "16", "18", "20", "22", "24", 
        "28", "36", "48", "72"
    };
    private JList fontlist;
    private JList sizelist;
    private JCheckBox bold;
    private JCheckBox italic;
    protected static ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.ui.LocalizationBundle");

}
