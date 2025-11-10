// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontChooserDialog.java

package org.jfree.ui;

import java.awt.*;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

// Referenced classes of package org.jfree.ui:
//            StandardDialog, FontChooserPanel

public class FontChooserDialog extends StandardDialog
{

    public FontChooserDialog(Dialog owner, String title, boolean modal, Font font)
    {
        super(owner, title, modal);
        setContentPane(createContent(font));
    }

    public FontChooserDialog(Frame owner, String title, boolean modal, Font font)
    {
        super(owner, title, modal);
        setContentPane(createContent(font));
    }

    public Font getSelectedFont()
    {
        return fontChooserPanel.getSelectedFont();
    }

    private JPanel createContent(Font font)
    {
        JPanel content = new JPanel(new BorderLayout());
        content.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        if(font == null)
            font = new Font("Dialog", 10, 0);
        fontChooserPanel = new FontChooserPanel(font);
        content.add(fontChooserPanel);
        JPanel buttons = createButtonPanel();
        buttons.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        content.add(buttons, "South");
        return content;
    }

    private FontChooserPanel fontChooserPanel;
}
