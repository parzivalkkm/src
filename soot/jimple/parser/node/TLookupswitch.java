// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLookupswitch.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TLookupswitch extends Token
{

    public TLookupswitch()
    {
        super.setText("lookupswitch");
    }

    public TLookupswitch(int line, int pos)
    {
        super.setText("lookupswitch");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TLookupswitch(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTLookupswitch(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TLookupswitch text.");
    }
}
