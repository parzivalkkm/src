// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryNativeCallHandler.java

package soot.jimple.infoflow.methodSummary.generator;

import java.util.*;
import soot.Value;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.nativeCallHandler.*;

public class SummaryNativeCallHandler extends AbstractNativeCallHandler
{

    public SummaryNativeCallHandler()
    {
        this(((INativeCallHandler) (new DefaultNativeCallHandler())));
    }

    public SummaryNativeCallHandler(INativeCallHandler fallbackHandler)
    {
        this.fallbackHandler = fallbackHandler;
    }

    public void initialize(InfoflowManager manager)
    {
        super.initialize(manager);
        fallbackHandler.initialize(manager);
    }

    public Set getTaintedValues(Stmt call, Abstraction source, Value params[])
    {
        if(fallbackHandler.supportsCall(call))
            return fallbackHandler.getTaintedValues(call, source, params);
        boolean found = false;
        Iterator iterator = call.getInvokeExpr().getArgs().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Value val = (Value)iterator.next();
            if(val != source.getAccessPath().getPlainValue())
                continue;
            found = true;
            break;
        } while(true);
        if(!found)
            return Collections.emptySet();
        if(call instanceof DefinitionStmt)
        {
            DefinitionStmt defStmt = (DefinitionStmt)call;
            return Collections.singleton(source.deriveNewAbstraction(manager.getAccessPathFactory().createAccessPath(defStmt.getLeftOp(), true), call));
        } else
        {
            return Collections.emptySet();
        }
    }

    public boolean supportsCall(Stmt call)
    {
        return true;
    }

    private final INativeCallHandler fallbackHandler;
}
