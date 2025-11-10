// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TReturn.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TReturn extends Token
{

    public TReturn()
    {
        super.setText("return");
    }

    public TReturn(int line, int pos)
    {
        super.setText("return");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TReturn(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTReturn(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TReturn text.");
    }
}
