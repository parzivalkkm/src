// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TFinal.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TFinal extends Token
{

    public TFinal()
    {
        super.setText("final");
    }

    public TFinal(int line, int pos)
    {
        super.setText("final");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TFinal(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTFinal(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TFinal text.");
    }
}
