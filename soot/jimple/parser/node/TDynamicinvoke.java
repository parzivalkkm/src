// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDynamicinvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TDynamicinvoke extends Token
{

    public TDynamicinvoke()
    {
        super.setText("dynamicinvoke");
    }

    public TDynamicinvoke(int line, int pos)
    {
        super.setText("dynamicinvoke");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TDynamicinvoke(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTDynamicinvoke(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TDynamicinvoke text.");
    }
}
