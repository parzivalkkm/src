// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TUnknown.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TUnknown extends Token
{

    public TUnknown()
    {
        super.setText("unknown");
    }

    public TUnknown(int line, int pos)
    {
        super.setText("unknown");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TUnknown(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTUnknown(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TUnknown text.");
    }
}
