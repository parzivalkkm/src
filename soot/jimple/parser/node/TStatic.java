// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TStatic.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TStatic extends Token
{

    public TStatic()
    {
        super.setText("static");
    }

    public TStatic(int line, int pos)
    {
        super.setText("static");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TStatic(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTStatic(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TStatic text.");
    }
}
