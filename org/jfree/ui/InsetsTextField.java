// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsetsTextField.java

package org.jfree.ui;

import java.awt.Insets;
import java.util.ResourceBundle;
import javax.swing.JTextField;
import org.jfree.util.ResourceBundleWrapper;

public class InsetsTextField extends JTextField
{

    public InsetsTextField(Insets insets)
    {
        setInsets(insets);
        setEnabled(false);
    }

    public String formatInsetsString(Insets insets)
    {
        insets = insets != null ? insets : new Insets(0, 0, 0, 0);
        return localizationResources.getString("T") + insets.top + ", " + localizationResources.getString("L") + insets.left + ", " + localizationResources.getString("B") + insets.bottom + ", " + localizationResources.getString("R") + insets.right;
    }

    public void setInsets(Insets insets)
    {
        setText(formatInsetsString(insets));
    }

    protected static ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.ui.LocalizationBundle");

}
