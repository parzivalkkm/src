// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TTo.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TTo extends Token
{

    public TTo()
    {
        super.setText("to");
    }

    public TTo(int line, int pos)
    {
        super.setText("to");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TTo(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTTo(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TTo text.");
    }
}
