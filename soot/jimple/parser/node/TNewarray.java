// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TNewarray.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TNewarray extends Token
{

    public TNewarray()
    {
        super.setText("newarray");
    }

    public TNewarray(int line, int pos)
    {
        super.setText("newarray");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TNewarray(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTNewarray(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TNewarray text.");
    }
}
