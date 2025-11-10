// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLBracket.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TLBracket extends Token
{

    public TLBracket()
    {
        super.setText("[");
    }

    public TLBracket(int line, int pos)
    {
        super.setText("[");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TLBracket(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTLBracket(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TLBracket text.");
    }
}
