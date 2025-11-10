// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TStrictfp.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TStrictfp extends Token
{

    public TStrictfp()
    {
        super.setText("strictfp");
    }

    public TStrictfp(int line, int pos)
    {
        super.setText("strictfp");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TStrictfp(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTStrictfp(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TStrictfp text.");
    }
}
