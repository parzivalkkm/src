// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLong.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TLong extends Token
{

    public TLong()
    {
        super.setText("long");
    }

    public TLong(int line, int pos)
    {
        super.setText("long");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TLong(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTLong(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TLong text.");
    }
}
