// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardDialog.java

package org.jfree.ui;

import java.awt.Dialog;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ResourceBundle;
import javax.swing.*;
import org.jfree.util.ResourceBundleWrapper;

// Referenced classes of package org.jfree.ui:
//            L1R2ButtonPanel

public class StandardDialog extends JDialog
    implements ActionListener
{

    public StandardDialog(Frame owner, String title, boolean modal)
    {
        super(owner, title, modal);
        cancelled = false;
    }

    public StandardDialog(Dialog owner, String title, boolean modal)
    {
        super(owner, title, modal);
        cancelled = false;
    }

    public boolean isCancelled()
    {
        return cancelled;
    }

    public void actionPerformed(ActionEvent event)
    {
        String command = event.getActionCommand();
        if(!command.equals("helpButton"))
            if(command.equals("okButton"))
            {
                cancelled = false;
                setVisible(false);
            } else
            if(command.equals("cancelButton"))
            {
                cancelled = true;
                setVisible(false);
            }
    }

    protected JPanel createButtonPanel()
    {
        L1R2ButtonPanel buttons = new L1R2ButtonPanel(localizationResources.getString("Help"), localizationResources.getString("OK"), localizationResources.getString("Cancel"));
        JButton helpButton = buttons.getLeftButton();
        helpButton.setActionCommand("helpButton");
        helpButton.addActionListener(this);
        JButton okButton = buttons.getRightButton1();
        okButton.setActionCommand("okButton");
        okButton.addActionListener(this);
        JButton cancelButton = buttons.getRightButton2();
        cancelButton.setActionCommand("cancelButton");
        cancelButton.addActionListener(this);
        buttons.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        return buttons;
    }

    private boolean cancelled;
    protected static final ResourceBundle localizationResources = ResourceBundleWrapper.getBundle("org.jfree.ui.LocalizationBundle");

}
