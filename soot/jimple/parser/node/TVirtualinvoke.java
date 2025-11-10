// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TVirtualinvoke.java

package soot.jimple.parser.node;

import soot.jimple.parser.analysis.Analysis;

// Referenced classes of package soot.jimple.parser.node:
//            Token, Switch

public final class TVirtualinvoke extends Token
{

    public TVirtualinvoke()
    {
        super.setText("virtualinvoke");
    }

    public TVirtualinvoke(int line, int pos)
    {
        super.setText("virtualinvoke");
        setLine(line);
        setPos(pos);
    }

    public Object clone()
    {
        return new TVirtualinvoke(getLine(), getPos());
    }

    public void apply(Switch sw)
    {
        ((Analysis)sw).caseTVirtualinvoke(this);
    }

    public void setText(String text)
    {
        throw new RuntimeException("Cannot change TVirtualinvoke text.");
    }
}
