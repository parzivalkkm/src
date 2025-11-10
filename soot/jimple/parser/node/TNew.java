// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TNew.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TNew extends Token
{

    public TNew()
    {
        super.setText("new");
    }

    public TNew(int line, int pos)
    {
        super.setText("new");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TNew(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTNew(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TNew text.");
    }
}
