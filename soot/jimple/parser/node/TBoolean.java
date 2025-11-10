// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TBoolean.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TBoolean extends Token
{

    public TBoolean()
    {
        super.setText("boolean");
    }

    public TBoolean(int line, int pos)
    {
        super.setText("boolean");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TBoolean(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTBoolean(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TBoolean text.");
    }
}
