// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TShort.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TShort extends Token
{

    public TShort()
    {
        super.setText("short");
    }

    public TShort(int line, int pos)
    {
        super.setText("short");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TShort(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTShort(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TShort text.");
    }
}
