// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LengthLimitingDocument.java

package org.jfree.ui;

import javax.swing.text.*;

public class LengthLimitingDocument extends PlainDocument
{

    public LengthLimitingDocument()
    {
        this(-1);
    }

    public LengthLimitingDocument(int maxlen)
    {
        this.maxlen = maxlen;
    }

    public void setMaxLength(int maxlen)
    {
        this.maxlen = maxlen;
    }

    public int getMaxLength()
    {
        return maxlen;
    }

    public void insertString(int offs, String str, AttributeSet a)
        throws BadLocationException
    {
        if(str == null)
            return;
        if(maxlen < 0)
            super.insertString(offs, str, a);
        char numeric[] = str.toCharArray();
        StringBuffer b = new StringBuffer();
        b.append(numeric, 0, Math.min(maxlen, numeric.length));
        super.insertString(offs, b.toString(), a);
    }

    private int maxlen;
}
