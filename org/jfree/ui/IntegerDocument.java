// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerDocument.java

package org.jfree.ui;

import javax.swing.text.*;

public class IntegerDocument extends PlainDocument
{

    public IntegerDocument()
    {
    }

    public void insertString(int i, String s, AttributeSet attributes)
        throws BadLocationException
    {
        super.insertString(i, s, attributes);
        if(s != null && (!s.equals("-") || i != 0 || s.length() >= 2))
            try
            {
                Integer.parseInt(getText(0, getLength()));
            }
            catch(NumberFormatException e)
            {
                remove(i, s.length());
            }
    }
}
