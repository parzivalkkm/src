// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TAnd.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TAnd extends Token
{

    public TAnd()
    {
        super.setText("&");
    }

    public TAnd(int line, int pos)
    {
        super.setText("&");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TAnd(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTAnd(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TAnd text.");
    }
}
