// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLengthof.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TLengthof extends Token
{

    public TLengthof()
    {
        super.setText("lengthof");
    }

    public TLengthof(int line, int pos)
    {
        super.setText("lengthof");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TLengthof(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTLengthof(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TLengthof text.");
    }
}
