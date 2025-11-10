// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TVolatile.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TVolatile extends Token
{

    public TVolatile()
    {
        super.setText("volatile");
    }

    public TVolatile(int line, int pos)
    {
        super.setText("volatile");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TVolatile(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTVolatile(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TVolatile text.");
    }
}
