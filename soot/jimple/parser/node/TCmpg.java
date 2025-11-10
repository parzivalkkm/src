// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCmpg.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCmpg extends Token
{

    public TCmpg()
    {
        super.setText("cmpg");
    }

    public TCmpg(int line, int pos)
    {
        super.setText("cmpg");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCmpg(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCmpg(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCmpg text.");
    }
}
