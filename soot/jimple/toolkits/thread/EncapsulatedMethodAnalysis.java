// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EncapsulatedMethodAnalysis.java

package soot.jimple.toolkits.thread;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.StaticFieldRef;
import soot.jimple.Stmt;
import soot.toolkits.graph.UnitGraph;

public class EncapsulatedMethodAnalysis
{

    public EncapsulatedMethodAnalysis(UnitGraph g)
    {
        isMethodPure = true;
        isMethodConditionallyPure = true;
        for(Iterator stmtIt = g.iterator(); stmtIt.hasNext();)
        {
            Stmt s = (Stmt)stmtIt.next();
            if(s.containsFieldRef())
            {
                soot.jimple.FieldRef ref = s.getFieldRef();
                if((ref instanceof StaticFieldRef) && (Type.toMachineType(((StaticFieldRef)ref).getType()) instanceof RefLikeType))
                {
                    isMethodPure = false;
                    isMethodConditionallyPure = false;
                    return;
                }
            }
        }

        for(Iterator paramTypesIt = g.getBody().getMethod().getParameterTypes().iterator(); paramTypesIt.hasNext();)
        {
            Type paramType = (Type)paramTypesIt.next();
            if(Type.toMachineType(paramType) != IntType.v())
            {
                isMethodPure = false;
                return;
            }
        }

    }

    public boolean isPure()
    {
        return isMethodPure;
    }

    public boolean isConditionallyPure()
    {
        return isMethodConditionallyPure;
    }

    boolean isMethodPure;
    boolean isMethodConditionallyPure;
}
