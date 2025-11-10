// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFloat.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TFloat extends Token
{

    public TFloat()
    {
        super.setText("float");
    }

    public TFloat(int line, int pos)
    {
        super.setText("float");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TFloat(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTFloat(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TFloat text.");
    }
}
