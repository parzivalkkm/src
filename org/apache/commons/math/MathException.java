// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathException.java

package org.apache.commons.math;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.text.MessageFormat;
import java.util.*;

public class MathException extends Exception
{

    public MathException()
    {
        pattern = null;
        arguments = new Object[0];
    }

    public transient MathException(String pattern, Object arguments[])
    {
        this.pattern = pattern;
        this.arguments = arguments != null ? (Object[])((Object []) (arguments)).clone() : new Object[0];
    }

    public MathException(Throwable rootCause)
    {
        super(rootCause);
        pattern = getMessage();
        arguments = new Object[0];
    }

    public transient MathException(Throwable rootCause, String pattern, Object arguments[])
    {
        super(rootCause);
        this.pattern = pattern;
        this.arguments = arguments != null ? (Object[])((Object []) (arguments)).clone() : new Object[0];
    }

    private static String translate(String s, Locale locale)
    {
        try
        {
            ResourceBundle bundle = ResourceBundle.getBundle("org.apache.commons.math.MessagesResources", locale);
            if(bundle.getLocale().getLanguage().equals(locale.getLanguage()))
                return bundle.getString(s);
        }
        catch(MissingResourceException mre) { }
        return s;
    }

    public String getPattern()
    {
        return pattern;
    }

    public Object[] getArguments()
    {
        return (Object[])((Object []) (arguments)).clone();
    }

    public String getMessage(Locale locale)
    {
        return pattern != null ? (new MessageFormat(translate(pattern, locale), locale)).format(((Object) (arguments))) : "";
    }

    public String getMessage()
    {
        return getMessage(Locale.US);
    }

    public String getLocalizedMessage()
    {
        return getMessage(Locale.getDefault());
    }

    public void printStackTrace()
    {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintStream out)
    {
        synchronized(out)
        {
            PrintWriter pw = new PrintWriter(out, false);
            printStackTrace(pw);
            pw.flush();
        }
    }

    private static final long serialVersionUID = 0x830932c649032cecL;
    private final String pattern;
    private final Object arguments[];
}
