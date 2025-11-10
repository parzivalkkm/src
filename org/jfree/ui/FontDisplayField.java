// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontDisplayField.java

package org.jfree.ui;

import java.awt.Font;
import java.util.ResourceBundle;
import javax.swing.JTextField;
import org.jfree.util.ResourceBundleWrapper;

public class FontDisplayField extends JTextField
{

    public FontDisplayField(Font font)
    {
        super("");
        setDisplayFont(font);
        setEnabled(false);
    }

    public Font getDisplayFont()
    {
        return displayFont;
    }

    public void setDisplayFont(Font font)
    {
        displayFont = font;
        setText(fontToString(displayFont));
    }

    private String fontToString(Font font)
    {
        if(font != null)
            return font.getFontName() + ", " + font.getSize();
        else
            return localizationResources.getString("No_Font_Selected");
    }

    private Font displayFont;
    protected static final ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.ui.LocalizationBundle");

}
