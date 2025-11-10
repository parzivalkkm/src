// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import com.lowagie.text.Document;
import java.awt.GraphicsEnvironment;
import java.io.PrintStream;
import java.lang.reflect.Method;
import javax.swing.JOptionPane;

public class ToolboxAvailable
{

    public ToolboxAvailable()
    {
    }

    public static void main(String args[])
    {
        if(GraphicsEnvironment.isHeadless())
            System.out.println(Document.getVersion() + " Toolbox error: headless display");
        else
            try
            {
                Class class1 = Class.forName("com.lowagie.toolbox.Toolbox");
                Method method = class1.getMethod("main", new Class[] {
                    args.getClass()
                });
                method.invoke(null, new Object[] {
                    args
                });
            }
            catch(Exception exception)
            {
                JOptionPane.showMessageDialog(null, "You need the iText-toolbox.jar with class com.lowagie.toolbox.Toolbox to use the iText Toolbox.", Document.getVersion() + " Toolbox error", 0);
            }
    }
}
