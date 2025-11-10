// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TStringConstant.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TStringConstant extends Token
{

    public TStringConstant(String text)
    {
        setText(text);
    }

    public TStringConstant(String text, int line, int pos)
    {
        setText(text);
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TStringConstant(getText(), getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTStringConstant(this);
    }
}
