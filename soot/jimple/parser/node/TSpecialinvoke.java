// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TSpecialinvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TSpecialinvoke extends Token
{

    public TSpecialinvoke()
    {
        super.setText("specialinvoke");
    }

    public TSpecialinvoke(int line, int pos)
    {
        super.setText("specialinvoke");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TSpecialinvoke(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTSpecialinvoke(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TSpecialinvoke text.");
    }
}
