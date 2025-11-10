// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCmpne.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCmpne extends Token
{

    public TCmpne()
    {
        super.setText("!=");
    }

    public TCmpne(int line, int pos)
    {
        super.setText("!=");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCmpne(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCmpne(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCmpne text.");
    }
}
