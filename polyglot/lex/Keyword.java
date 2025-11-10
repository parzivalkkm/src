// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Keyword.java

package polyglot.lex;

import polyglot.util.Position;

// Referenced classes of package polyglot.lex:
//            Token

public class Keyword extends Token
{

    public Keyword(Position position, String s, int sym)
    {
        super(position, sym);
        keyword = s;
    }

    public String toString()
    {
        return keyword;
    }

    String keyword;
}
