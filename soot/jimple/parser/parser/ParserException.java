// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserException.java

package soot.jimple.parser.parser;

import soot.jimple.parser.node.Token;

public class ParserException extends Exception
{

    public ParserException(Token token, String message)
    {
        super(message);
        this.token = token;
    }

    public Token getToken()
    {
        return token;
    }

    Token token;
}
