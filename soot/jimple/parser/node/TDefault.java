// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDefault.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TDefault extends Token
{

    public TDefault()
    {
        super.setText("default");
    }

    public TDefault(int line, int pos)
    {
        super.setText("default");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TDefault(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTDefault(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TDefault text.");
    }
}
