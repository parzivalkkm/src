// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TBoolConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TBoolConstant extends Token
{

    public TBoolConstant(String text)
    {
        setText(text);
    }

    public TBoolConstant(String text, int line, int pos)
    {
        setText(text);
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TBoolConstant(getText(), getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTBoolConstant(this);
    }
}
