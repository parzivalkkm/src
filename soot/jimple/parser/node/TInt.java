// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TInt.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TInt extends Token
{

    public TInt()
    {
        super.setText("int");
    }

    public TInt(int line, int pos)
    {
        super.setText("int");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TInt(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTInt(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TInt text.");
    }
}
