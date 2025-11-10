// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TInterfaceinvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TInterfaceinvoke extends Token
{

    public TInterfaceinvoke()
    {
        super.setText("interfaceinvoke");
    }

    public TInterfaceinvoke(int line, int pos)
    {
        super.setText("interfaceinvoke");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TInterfaceinvoke(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTInterfaceinvoke(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TInterfaceinvoke text.");
    }
}
