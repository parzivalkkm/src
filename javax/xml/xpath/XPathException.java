// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.xpath;

import java.io.PrintStream;
import java.io.PrintWriter;

public class XPathException extends Exception
{

    public XPathException(String s)
    {
        super(s);
        if(s == null)
        {
            throw new NullPointerException("message can't be null");
        } else
        {
            cause = null;
            return;
        }
    }

    public XPathException(Throwable throwable)
    {
        super(throwable != null ? throwable.toString() : null);
        cause = throwable;
        if(throwable == null)
            throw new NullPointerException("cause can't be null");
        else
            return;
    }

    public Throwable getCause()
    {
        return cause;
    }

    public void printStackTrace(PrintStream printstream)
    {
        if(getCause() != null)
        {
            getCause().printStackTrace(printstream);
            printstream.println("--------------- linked to ------------------");
        }
        super.printStackTrace(printstream);
    }

    public void printStackTrace()
    {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintWriter printwriter)
    {
        if(getCause() != null)
        {
            getCause().printStackTrace(printwriter);
            printwriter.println("--------------- linked to ------------------");
        }
        super.printStackTrace(printwriter);
    }

    private final Throwable cause;
    private static final long serialVersionUID = 0xe681613c88777f1cL;
}
