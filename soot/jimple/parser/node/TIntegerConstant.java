// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TIntegerConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TIntegerConstant extends Token
{

    public TIntegerConstant(String text)
    {
        setText(text);
    }

    public TIntegerConstant(String text, int line, int pos)
    {
        setText(text);
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TIntegerConstant(getText(), getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTIntegerConstant(this);
    }
}
