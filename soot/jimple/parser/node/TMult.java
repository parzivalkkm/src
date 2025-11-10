// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TMult.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TMult extends Token
{

    public TMult()
    {
        super.setText("*");
    }

    public TMult(int line, int pos)
    {
        super.setText("*");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TMult(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTMult(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TMult text.");
    }
}
