// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationException.java

package soot.validation;


public class ValidationException extends RuntimeException
{

    public ValidationException(Object concerned, String strMessage, String strCompatibilityMessage, boolean isWarning)
    {
        super(strMessage);
        this.strCompatibilityMessage = strCompatibilityMessage;
        this.strMessage = strMessage;
        this.concerned = concerned;
        warning = isWarning;
    }

    public ValidationException(Object concerned, String strMessage, String strCompatibilityMessage)
    {
        this(concerned, strMessage, strCompatibilityMessage, false);
    }

    public ValidationException(Object concerned, String strCompatibilityMessage)
    {
        this(concerned, strCompatibilityMessage, strCompatibilityMessage, false);
    }

    public boolean isWarning()
    {
        return warning;
    }

    public String getRawMessage()
    {
        return strMessage;
    }

    public Object getConcerned()
    {
        return concerned;
    }

    public String toString()
    {
        return strCompatibilityMessage;
    }

    private Object concerned;
    private String strMessage;
    private String strCompatibilityMessage;
    private boolean warning;
    private static final long serialVersionUID = 1L;
}
