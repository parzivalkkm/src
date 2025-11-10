// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TAnnotation.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TAnnotation extends Token
{

    public TAnnotation()
    {
        super.setText("annotation");
    }

    public TAnnotation(int line, int pos)
    {
        super.setText("annotation");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TAnnotation(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTAnnotation(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TAnnotation text.");
    }
}
