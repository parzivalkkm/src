// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TCase.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TCase extends Token
{

    public TCase()
    {
        super.setText("case");
    }

    public TCase(int line, int pos)
    {
        super.setText("case");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TCase(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTCase(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TCase text.");
    }
}
