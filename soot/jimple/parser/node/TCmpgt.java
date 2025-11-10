// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCmpgt.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCmpgt extends Token
{

    public TCmpgt()
    {
        super.setText(">");
    }

    public TCmpgt(int line, int pos)
    {
        super.setText(">");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCmpgt(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCmpgt(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCmpgt text.");
    }
}
