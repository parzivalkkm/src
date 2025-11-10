// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryQuery.java

package soot.jimple.infoflow.methodSummary.taintWrappers.resolvers;

import soot.*;
import soot.jimple.*;

public class SummaryQuery
{

    public SummaryQuery(SootClass calleeClass, SootClass declaredClass, String subsignature)
    {
        this.calleeClass = calleeClass;
        this.declaredClass = declaredClass;
        this.subsignature = subsignature;
    }

    public static SummaryQuery fromStmt(Stmt stmt)
    {
        if(stmt != null && stmt.containsInvokeExpr())
        {
            InvokeExpr iexpr = stmt.getInvokeExpr();
            SootClass declaredClass = null;
            if(iexpr instanceof InstanceInvokeExpr)
            {
                InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)iexpr;
                soot.Type baseType = iiexpr.getBase().getType();
                if(baseType instanceof RefType)
                    declaredClass = ((RefType)baseType).getSootClass();
            }
            SootMethod callee = iexpr.getMethod();
            SootClass calleeClass = callee.getDeclaringClass();
            return new SummaryQuery(calleeClass, declaredClass, callee.getSubSignature());
        } else
        {
            return null;
        }
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append(calleeClass.getName());
        sb.append(": ");
        sb.append(subsignature);
        return sb.toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (calleeClass != null ? calleeClass.hashCode() : 0);
        result = 31 * result + (declaredClass != null ? declaredClass.hashCode() : 0);
        result = 31 * result + (subsignature != null ? subsignature.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        SummaryQuery other = (SummaryQuery)obj;
        if(calleeClass == null)
        {
            if(other.calleeClass != null)
                return false;
        } else
        if(!calleeClass.equals(other.calleeClass))
            return false;
        if(declaredClass == null)
        {
            if(other.declaredClass != null)
                return false;
        } else
        if(!declaredClass.equals(other.declaredClass))
            return false;
        if(subsignature == null)
        {
            if(other.subsignature != null)
                return false;
        } else
        if(!subsignature.equals(other.subsignature))
            return false;
        return true;
    }

    public final SootClass calleeClass;
    public final SootClass declaredClass;
    public final String subsignature;
}
