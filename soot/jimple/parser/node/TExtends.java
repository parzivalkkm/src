// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TExtends.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TExtends extends Token
{

    public TExtends()
    {
        super.setText("extends");
    }

    public TExtends(int line, int pos)
    {
        super.setText("extends");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TExtends(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTExtends(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TExtends text.");
    }
}
