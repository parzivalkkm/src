// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCmple.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCmple extends Token
{

    public TCmple()
    {
        super.setText("<=");
    }

    public TCmple(int line, int pos)
    {
        super.setText("<=");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCmple(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCmple(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCmple text.");
    }
}
