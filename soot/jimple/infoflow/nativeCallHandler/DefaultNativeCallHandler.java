// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultNativeCallHandler.java

package soot.jimple.infoflow.nativeCallHandler;

import java.util.Collections;
import java.util.Set;
import soot.SootMethod;
import soot.Value;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow.nativeCallHandler:
//            AbstractNativeCallHandler

public class DefaultNativeCallHandler extends AbstractNativeCallHandler
{

    public DefaultNativeCallHandler()
    {
    }

    public Set getTaintedValues(Stmt call, Abstraction source, Value params[])
    {
        if(source.isAbstractionActive())
            if(call.getInvokeExpr().getMethod().getSignature().equals("<java.lang.System: void arraycopy(java.lang.Object,int,java.lang.Object,int,int)>"))
            {
                if(params[0].equals(source.getAccessPath().getPlainValue()) && manager.getTypeUtils().checkCast(source.getAccessPath(), params[2].getType()))
                {
                    AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), params[2], source.getAccessPath().getBaseType(), false);
                    Abstraction abs = source.deriveNewAbstraction(ap, call);
                    abs.setCorrespondingCallSite(call);
                    return Collections.singleton(abs);
                }
            } else
            if(call.getInvokeExpr().getMethod().getSignature().equals("<java.lang.reflect.Array: java.lang.Object newArray(java.lang.Class,int)>") && params[1].equals(source.getAccessPath().getPlainValue()) && manager.getTypeUtils().checkCast(source.getAccessPath(), params[1].getType()))
            {
                AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(source.getAccessPath(), params[1], source.getAccessPath().getBaseType(), false, true, soot.jimple.infoflow.data.AccessPath.ArrayTaintType.Length);
                Abstraction abs = source.deriveNewAbstraction(ap, call);
                abs.setCorrespondingCallSite(call);
                return Collections.singleton(abs);
            }
        return null;
    }

    public boolean supportsCall(Stmt call)
    {
        return call.containsInvokeExpr() && call.getInvokeExpr().getMethod().getSignature().equals("<java.lang.System: void arraycopy(java.lang.Object,int,java.lang.Object,int,int)>");
    }

    private static final String SIG_ARRAYCOPY = "<java.lang.System: void arraycopy(java.lang.Object,int,java.lang.Object,int,int)>";
    private static final String SIG_NEW_ARRAY = "<java.lang.reflect.Array: java.lang.Object newArray(java.lang.Class,int)>";
}
