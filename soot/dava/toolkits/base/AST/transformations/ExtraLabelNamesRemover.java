// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExtraLabelNamesRemover.java

package soot.dava.toolkits.base.AST.transformations;

import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;

public class ExtraLabelNamesRemover extends DepthFirstAdapter
{

    public ExtraLabelNamesRemover()
    {
    }

    public ExtraLabelNamesRemover(boolean verbose)
    {
        super(verbose);
    }
}
