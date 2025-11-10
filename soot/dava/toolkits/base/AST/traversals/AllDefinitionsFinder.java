// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllDefinitionsFinder.java

package soot.dava.toolkits.base.AST.traversals;

import java.util.ArrayList;
import java.util.List;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.DefinitionStmt;

public class AllDefinitionsFinder extends DepthFirstAdapter
{

    public AllDefinitionsFinder()
    {
        allDefs = new ArrayList();
    }

    public AllDefinitionsFinder(boolean verbose)
    {
        super(verbose);
        allDefs = new ArrayList();
    }

    public void inDefinitionStmt(DefinitionStmt s)
    {
        allDefs.add(s);
    }

    public List getAllDefs()
    {
        return allDefs;
    }

    ArrayList allDefs;
}
