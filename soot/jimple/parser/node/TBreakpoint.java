// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TBreakpoint.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TBreakpoint extends Token
{

    public TBreakpoint()
    {
        super.setText("breakpoint");
    }

    public TBreakpoint(int line, int pos)
    {
        super.setText("breakpoint");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TBreakpoint(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTBreakpoint(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TBreakpoint text.");
    }
}
