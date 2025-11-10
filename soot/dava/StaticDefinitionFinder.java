// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticDefinitionFinder.java

package soot.dava;

import soot.*;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.DefinitionStmt;
import soot.jimple.FieldRef;

public class StaticDefinitionFinder extends DepthFirstAdapter
{

    public StaticDefinitionFinder(SootMethod method)
    {
        this.method = method;
        finalFieldDefined = false;
    }

    public StaticDefinitionFinder(boolean verbose, SootMethod method)
    {
        super(verbose);
        this.method = method;
        finalFieldDefined = false;
    }

    public void inDefinitionStmt(DefinitionStmt s)
    {
        Value leftOp = s.getLeftOp();
        if(leftOp instanceof FieldRef)
        {
            SootField field = ((FieldRef)leftOp).getField();
            if(field.isFinal())
                finalFieldDefined = true;
        }
    }

    public boolean anyFinalFieldDefined()
    {
        return finalFieldDefined;
    }

    SootMethod method;
    boolean finalFieldDefined;
}
