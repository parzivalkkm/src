// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JTextObserver.java

package org.jfree.ui;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import javax.swing.text.JTextComponent;

public final class JTextObserver
    implements FocusListener
{

    private JTextObserver()
    {
    }

    public static JTextObserver getInstance()
    {
        if(singleton == null)
            singleton = new JTextObserver();
        return singleton;
    }

    public void focusGained(FocusEvent e)
    {
        if(e.getSource() instanceof JTextComponent)
        {
            JTextComponent tex = (JTextComponent)e.getSource();
            tex.selectAll();
        }
    }

    public void focusLost(FocusEvent e)
    {
        if(e.getSource() instanceof JTextComponent)
        {
            JTextComponent tex = (JTextComponent)e.getSource();
            tex.select(0, 0);
        }
    }

    public static void addTextComponent(JTextComponent t)
    {
        if(singleton == null)
            singleton = new JTextObserver();
        t.addFocusListener(singleton);
    }

    public static void removeTextComponent(JTextComponent t)
    {
        if(singleton == null)
            singleton = new JTextObserver();
        t.removeFocusListener(singleton);
    }

    private static JTextObserver singleton;
}
