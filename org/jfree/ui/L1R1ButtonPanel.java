// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   L1R1ButtonPanel.java

package org.jfree.ui;

import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class L1R1ButtonPanel extends JPanel
{

    public L1R1ButtonPanel(String leftLabel, String rightLabel)
    {
        setLayout(new BorderLayout());
        left = new JButton(leftLabel);
        right = new JButton(rightLabel);
        add(left, "West");
        add(right, "East");
    }

    public JButton getLeftButton()
    {
        return left;
    }

    public JButton getRightButton()
    {
        return right;
    }

    private JButton left;
    private JButton right;
}
