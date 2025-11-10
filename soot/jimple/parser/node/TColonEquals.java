// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TColonEquals.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TColonEquals extends Token
{

    public TColonEquals()
    {
        super.setText(":=");
    }

    public TColonEquals(int line, int pos)
    {
        super.setText(":=");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TColonEquals(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTColonEquals(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TColonEquals text.");
    }
}
