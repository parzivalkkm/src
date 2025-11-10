// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementDefinitionException.java

package org.jfree.xml;

import java.io.PrintStream;
import java.io.PrintWriter;
import org.xml.sax.Locator;

// Referenced classes of package org.jfree.xml:
//            ParseException

public class ElementDefinitionException extends ParseException
{

    public ElementDefinitionException(String message)
    {
        super(message);
    }

    public ElementDefinitionException(Exception e)
    {
        this(e, e.getMessage());
    }

    public ElementDefinitionException(Exception e, String message)
    {
        this(message);
        parent = e;
    }

    public ElementDefinitionException(Exception e, Locator locator)
    {
        super(e, locator);
        parent = e;
    }

    public ElementDefinitionException(String message, Locator locator)
    {
        super(message, locator);
    }

    public ElementDefinitionException(String s, Exception e, Locator locator)
    {
        super(s, e, locator);
        parent = e;
    }

    public Exception getParentException()
    {
        return parent;
    }

    public void printStackTrace(PrintStream s)
    {
        super.printStackTrace(s);
        if(parent != null)
        {
            s.print("ParentException:");
            parent.printStackTrace(s);
        } else
        {
            s.println("ParentException: <null>");
        }
    }

    public void printStackTrace(PrintWriter s)
    {
        super.printStackTrace(s);
        if(parent != null)
        {
            s.print("ParentException:");
            parent.printStackTrace(s);
        } else
        {
            s.println("ParentException: <null>");
        }
    }

    private Exception parent;
}
