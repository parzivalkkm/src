// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TImplements.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TImplements extends Token
{

    public TImplements()
    {
        super.setText("implements");
    }

    public TImplements(int line, int pos)
    {
        super.setText("implements");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TImplements(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTImplements(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TImplements text.");
    }
}
