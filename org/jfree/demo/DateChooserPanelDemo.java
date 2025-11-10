// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateChooserPanelDemo.java

package org.jfree.demo;

import org.jfree.ui.*;

public class DateChooserPanelDemo extends ApplicationFrame
{

    public DateChooserPanelDemo(String title)
    {
        super(title);
        setContentPane(new DateChooserPanel());
    }

    public static void main(String args[])
    {
        DateChooserPanelDemo demo = new DateChooserPanelDemo("DateChooserPanel Demo");
        demo.pack();
        RefineryUtilities.centerFrameOnScreen(demo);
        demo.setVisible(true);
    }
}
