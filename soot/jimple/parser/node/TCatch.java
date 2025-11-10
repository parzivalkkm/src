// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCatch.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCatch extends Token
{

    public TCatch()
    {
        super.setText("catch");
    }

    public TCatch(int line, int pos)
    {
        super.setText("catch");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCatch(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCatch(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCatch text.");
    }
}
