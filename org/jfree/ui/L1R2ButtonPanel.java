// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   L1R2ButtonPanel.java

package org.jfree.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class L1R2ButtonPanel extends JPanel
{

    public L1R2ButtonPanel(String label1, String label2, String label3)
    {
        setLayout(new BorderLayout());
        left = new JButton(label1);
        JPanel rightButtonPanel = new JPanel(new GridLayout(1, 2));
        right1 = new JButton(label2);
        right2 = new JButton(label3);
        rightButtonPanel.add(right1);
        rightButtonPanel.add(right2);
        add(left, "West");
        add(rightButtonPanel, "East");
    }

    public JButton getLeftButton()
    {
        return left;
    }

    public JButton getRightButton1()
    {
        return right1;
    }

    public JButton getRightButton2()
    {
        return right2;
    }

    private JButton left;
    private JButton right1;
    private JButton right2;
}
