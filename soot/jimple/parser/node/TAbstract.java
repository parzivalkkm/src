// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TAbstract.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TAbstract extends Token
{

    public TAbstract()
    {
        super.setText("abstract");
    }

    public TAbstract(int line, int pos)
    {
        super.setText("abstract");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TAbstract(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTAbstract(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TAbstract text.");
    }
}
