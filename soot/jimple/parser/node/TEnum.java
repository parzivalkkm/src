// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TEnum.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TEnum extends Token
{

    public TEnum()
    {
        super.setText("enum");
    }

    public TEnum(int line, int pos)
    {
        super.setText("enum");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TEnum(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTEnum(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TEnum text.");
    }
}
