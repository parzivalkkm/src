// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShl.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TShl extends Token
{

    public TShl()
    {
        super.setText("<<");
    }

    public TShl(int line, int pos)
    {
        super.setText("<<");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TShl(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTShl(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TShl text.");
    }
}
