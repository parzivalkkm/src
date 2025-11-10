// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TEntermonitor.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TEntermonitor extends Token
{

    public TEntermonitor()
    {
        super.setText("entermonitor");
    }

    public TEntermonitor(int line, int pos)
    {
        super.setText("entermonitor");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TEntermonitor(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTEntermonitor(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TEntermonitor text.");
    }
}
