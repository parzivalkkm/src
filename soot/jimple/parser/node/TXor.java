// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TXor.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TXor extends Token
{

    public TXor()
    {
        super.setText("^");
    }

    public TXor(int line, int pos)
    {
        super.setText("^");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TXor(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTXor(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TXor text.");
    }
}
