// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TClass.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TClass extends Token
{

    public TClass()
    {
        super.setText("class");
    }

    public TClass(int line, int pos)
    {
        super.setText("class");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TClass(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTClass(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TClass text.");
    }
}
