// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TStaticinvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TStaticinvoke extends Token
{

    public TStaticinvoke()
    {
        super.setText("staticinvoke");
    }

    public TStaticinvoke(int line, int pos)
    {
        super.setText("staticinvoke");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TStaticinvoke(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTStaticinvoke(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TStaticinvoke text.");
    }
}
