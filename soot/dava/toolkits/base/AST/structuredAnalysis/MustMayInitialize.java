// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MustMayInitialize.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.util.*;
import soot.*;
import soot.dava.DavaFlowAnalysisException;
import soot.dava.internal.AST.ASTUnaryBinaryCondition;
import soot.jimple.*;

// Referenced classes of package soot.dava.toolkits.base.AST.structuredAnalysis:
//            StructuredAnalysis, DavaFlowSet

public class MustMayInitialize extends StructuredAnalysis
{

    public MustMayInitialize(Object analyze, int MUSTorMAY)
    {
        mapping = new HashMap();
        MUSTMAY = MUSTorMAY;
        setMergeType();
        finalResult = process(analyze, new DavaFlowSet());
    }

    public DavaFlowSet emptyFlowSet()
    {
        return new DavaFlowSet();
    }

    public void setMergeType()
    {
        if(MUSTMAY == 0)
            MERGETYPE = 2;
        else
        if(MUSTMAY == 1)
            MERGETYPE = 1;
        else
            throw new DavaFlowAnalysisException("Only allowed 0 or 1 for MUST or MAY values");
    }

    public DavaFlowSet newInitialFlow()
    {
        return new DavaFlowSet();
    }

    public DavaFlowSet cloneFlowSet(DavaFlowSet flowSet)
    {
        return flowSet.clone();
    }

    public DavaFlowSet processUnaryBinaryCondition(ASTUnaryBinaryCondition cond, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processSynchronizedLocal(Local local, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processSwitchKey(Value key, DavaFlowSet input)
    {
        return input;
    }

    public DavaFlowSet processStatement(Stmt s, DavaFlowSet inSet)
    {
        if(inSet == NOPATH)
            return inSet;
        if(s instanceof DefinitionStmt)
        {
            DavaFlowSet toReturn = cloneFlowSet(inSet);
            Value leftOp = ((DefinitionStmt)s).getLeftOp();
            SootField field = null;
            if(leftOp instanceof Local)
            {
                toReturn.add(leftOp);
                Object temp = mapping.get(leftOp);
                List defs;
                if(temp == null)
                    defs = new ArrayList();
                else
                    defs = (ArrayList)temp;
                defs.add(s);
                mapping.put(leftOp, defs);
            } else
            if(leftOp instanceof FieldRef)
            {
                field = ((FieldRef)leftOp).getField();
                toReturn.add(field);
                Object temp = mapping.get(field);
                List defs;
                if(temp == null)
                    defs = new ArrayList();
                else
                    defs = (ArrayList)temp;
                defs.add(s);
                mapping.put(field, defs);
            }
            return toReturn;
        } else
        {
            return inSet;
        }
    }

    public boolean isMayInitialized(SootField field)
    {
        if(MUSTMAY == 1)
        {
            Object temp = mapping.get(field);
            if(temp == null)
                return false;
            List list = (List)temp;
            return list.size() != 0;
        } else
        {
            throw new RuntimeException("Cannot invoke isMayInitialized for a MUST analysis");
        }
    }

    public boolean isMayInitialized(Value local)
    {
        if(MUSTMAY == 1)
        {
            Object temp = mapping.get(local);
            if(temp == null)
                return false;
            List list = (List)temp;
            return list.size() != 0;
        } else
        {
            throw new RuntimeException("Cannot invoke isMayInitialized for a MUST analysis");
        }
    }

    public boolean isMustInitialized(SootField field)
    {
        if(MUSTMAY == 0)
            return finalResult.contains(field);
        else
            throw new RuntimeException("Cannot invoke isMustinitialized for a MAY analysis");
    }

    public boolean isMustInitialized(Value local)
    {
        if(MUSTMAY == 0)
            return finalResult.contains(local);
        else
            throw new RuntimeException("Cannot invoke isMustinitialized for a MAY analysis");
    }

    public List getDefs(Value local)
    {
        Object temp = mapping.get(local);
        if(temp == null)
            return null;
        else
            return (List)temp;
    }

    public List getDefs(SootField field)
    {
        Object temp = mapping.get(field);
        if(temp == null)
            return null;
        else
            return (List)temp;
    }

    HashMap mapping;
    DavaFlowSet finalResult;
    public static final int MUST = 0;
    public static final int MAY = 1;
    int MUSTMAY;
}
