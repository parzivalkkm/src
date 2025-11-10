// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCmpl.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCmpl extends Token
{

    public TCmpl()
    {
        super.setText("cmpl");
    }

    public TCmpl(int line, int pos)
    {
        super.setText("cmpl");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCmpl(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCmpl(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCmpl text.");
    }
}
