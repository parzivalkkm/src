// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCmp.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCmp extends Token
{

    public TCmp()
    {
        super.setText("cmp");
    }

    public TCmp(int line, int pos)
    {
        super.setText("cmp");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCmp(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCmp(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCmp text.");
    }
}
