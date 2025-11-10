// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TNewmultiarray.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TNewmultiarray extends Token
{

    public TNewmultiarray()
    {
        super.setText("newmultiarray");
    }

    public TNewmultiarray(int line, int pos)
    {
        super.setText("newmultiarray");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TNewmultiarray(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTNewmultiarray(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TNewmultiarray text.");
    }
}
