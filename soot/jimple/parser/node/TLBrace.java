// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TLBrace.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TLBrace extends Token
{

    public TLBrace()
    {
        super.setText("{");
    }

    public TLBrace(int line, int pos)
    {
        super.setText("{");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TLBrace(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTLBrace(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TLBrace text.");
    }
}
