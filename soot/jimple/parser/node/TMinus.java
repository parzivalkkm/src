// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TMinus.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TMinus extends Token
{

    public TMinus()
    {
        super.setText("-");
    }

    public TMinus(int line, int pos)
    {
        super.setText("-");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TMinus(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTMinus(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TMinus text.");
    }
}
