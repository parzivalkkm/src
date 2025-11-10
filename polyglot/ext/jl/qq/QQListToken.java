// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QQListToken.java

package polyglot.ext.jl.qq;

import java.util.List;
import polyglot.lex.Token;
import polyglot.util.Position;

public class QQListToken extends Token
{

    public QQListToken(Position position, List list, int sym)
    {
        super(position, sym);
        this.list = list;
    }

    public List list()
    {
        return list;
    }

    public String toString()
    {
        return "qq(" + list + ")";
    }

    List list;
}
