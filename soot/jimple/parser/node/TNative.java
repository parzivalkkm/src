// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TNative.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TNative extends Token
{

    public TNative()
    {
        super.setText("native");
    }

    public TNative(int line, int pos)
    {
        super.setText("native");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TNative(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTNative(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TNative text.");
    }
}
