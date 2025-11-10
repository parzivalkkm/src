// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TByte.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TByte extends Token
{

    public TByte()
    {
        super.setText("byte");
    }

    public TByte(int line, int pos)
    {
        super.setText("byte");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TByte(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTByte(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TByte text.");
    }
}
