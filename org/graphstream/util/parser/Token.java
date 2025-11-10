// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Token.java

package org.graphstream.util.parser;

import java.io.Serializable;

public class Token
    implements Serializable
{

    public Object getValue()
    {
        return null;
    }

    public Token()
    {
    }

    public Token(int kind)
    {
        this(kind, null);
    }

    public Token(int kind, String image)
    {
        this.kind = kind;
        this.image = image;
    }

    public String toString()
    {
        return image;
    }

    public static Token newToken(int ofKind, String image)
    {
        switch(ofKind)
        {
        default:
            return new Token(ofKind, image);
        }
    }

    public static Token newToken(int ofKind)
    {
        return newToken(ofKind, null);
    }

    private static final long serialVersionUID = 1L;
    public int kind;
    public int beginLine;
    public int beginColumn;
    public int endLine;
    public int endColumn;
    public String image;
    public Token next;
    public Token specialToken;
}
