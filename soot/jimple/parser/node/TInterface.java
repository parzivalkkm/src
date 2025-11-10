// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TInterface.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TInterface extends Token
{

    public TInterface()
    {
        super.setText("interface");
    }

    public TInterface(int line, int pos)
    {
        super.setText("interface");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TInterface(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTInterface(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TInterface text.");
    }
}
