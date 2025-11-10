// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QQNodeToken.java

package polyglot.ext.jl.qq;

import polyglot.ast.Node;
import polyglot.lex.Token;
import polyglot.util.Position;

public class QQNodeToken extends Token
{

    public QQNodeToken(Position position, Node node, int sym)
    {
        super(position, sym);
        this.node = node;
    }

    public Node node()
    {
        return node;
    }

    public String toString()
    {
        return "qq" + symbol() + "(" + node + ")";
    }

    Node node;
}
