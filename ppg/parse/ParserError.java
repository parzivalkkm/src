// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserError.java

package ppg.parse;

import ppg.lex.Token;

public class ParserError extends Exception
{

    public ParserError(String message)
    {
        errorMessage = message;
    }

    public ParserError(String file, String msg, Token tok)
    {
    }

    public ParserError()
    {
        this("There is a parse error in your code...");
    }

    public String getErrorMessage()
    {
        return errorMessage;
    }

    protected String errorMessage;
}
