// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XmlPullParserException.java

package org.xmlpull.v1;

import java.io.PrintStream;

// Referenced classes of package org.xmlpull.v1:
//            XmlPullParser

public class XmlPullParserException extends Exception
{

    public XmlPullParserException(String s)
    {
        super(s);
        row = -1;
        column = -1;
    }

    public XmlPullParserException(String msg, XmlPullParser parser, Throwable chain)
    {
        super((msg != null ? msg + " " : "") + (parser != null ? "(position:" + parser.getPositionDescription() + ") " : "") + (chain != null ? "caused by: " + chain : ""));
        row = -1;
        column = -1;
        if(parser != null)
        {
            row = parser.getLineNumber();
            column = parser.getColumnNumber();
        }
        detail = chain;
    }

    public Throwable getDetail()
    {
        return detail;
    }

    public int getLineNumber()
    {
        return row;
    }

    public int getColumnNumber()
    {
        return column;
    }

    public void printStackTrace()
    {
        if(detail == null)
            super.printStackTrace();
        else
            synchronized(System.err)
            {
                System.err.println(super.getMessage() + "; nested exception is:");
                detail.printStackTrace();
            }
    }

    protected Throwable detail;
    protected int row;
    protected int column;
}
