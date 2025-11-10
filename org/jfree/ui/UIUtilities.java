// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UIUtilities.java

package org.jfree.ui;

import java.awt.Color;
import javax.swing.UIDefaults;
import javax.swing.UIManager;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.BorderUIResource;

public class UIUtilities
{

    private UIUtilities()
    {
    }

    public static void setupUI()
    {
        try
        {
            String classname = UIManager.getSystemLookAndFeelClassName();
            UIManager.setLookAndFeel(classname);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        UIDefaults defaults = UIManager.getDefaults();
        defaults.put("PopupMenu.border", new javax.swing.plaf.BorderUIResource.EtchedBorderUIResource(0, defaults.getColor("controlShadow"), defaults.getColor("controlLtHighlight")));
        MatteBorder matteborder = new MatteBorder(1, 1, 1, 1, Color.black);
        javax.swing.border.EmptyBorder emptyborder = new MatteBorder(2, 2, 2, 2, defaults.getColor("control"));
        javax.swing.plaf.BorderUIResource.CompoundBorderUIResource compBorder = new javax.swing.plaf.BorderUIResource.CompoundBorderUIResource(emptyborder, matteborder);
        javax.swing.plaf.BorderUIResource.EmptyBorderUIResource emptyBorderUI = new javax.swing.plaf.BorderUIResource.EmptyBorderUIResource(0, 0, 0, 0);
        defaults.put("SplitPane.border", emptyBorderUI);
        defaults.put("Table.scrollPaneBorder", emptyBorderUI);
        defaults.put("ComboBox.border", compBorder);
        defaults.put("TextField.border", compBorder);
        defaults.put("TextArea.border", compBorder);
        defaults.put("CheckBox.border", compBorder);
        defaults.put("ScrollPane.border", emptyBorderUI);
    }
}
