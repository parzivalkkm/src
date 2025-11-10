// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemClassHandler.java

package soot.jimple.infoflow.util;

import java.util.Iterator;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.data.AccessPath;

public class SystemClassHandler
{

    public SystemClassHandler()
    {
        excludeSystemComponents = true;
    }

    public static SystemClassHandler v()
    {
        if(instance == null)
            instance = new SystemClassHandler();
        return instance;
    }

    public static void setInstance(SystemClassHandler instance)
    {
        instance = instance;
    }

    public boolean isClassInSystemPackage(SootClass clazz)
    {
        return clazz != null && isClassInSystemPackage(clazz.getName());
    }

    public boolean isClassInSystemPackage(String className)
    {
        return (className.startsWith("android.") || className.startsWith("java.") || className.startsWith("javax.") || className.startsWith("sun.") || className.startsWith("org.omg.") || className.startsWith("org.w3c.dom.") || className.startsWith("com.google.") || className.startsWith("com.android.")) && excludeSystemComponents;
    }

    public boolean isClassInSystemPackage(Type type)
    {
        if(type instanceof RefType)
            return isClassInSystemPackage(((RefType)type).getSootClass().getName());
        else
            return false;
    }

    public boolean isTaintVisible(AccessPath taintedPath, SootMethod method)
    {
        if(taintedPath == null)
            return true;
        if(!taintedPath.isInstanceFieldRef())
            return true;
        if(!isClassInSystemPackage(method.getDeclaringClass().getName()))
            return true;
        boolean hasSystemType = taintedPath.getBaseType() != null && isClassInSystemPackage(taintedPath.getBaseType());
        SootField asootfield[] = taintedPath.getFields();
        int i = asootfield.length;
        for(int j = 0; j < i; j++)
        {
            SootField fld = asootfield[j];
            boolean curFieldIsSystem = isClassInSystemPackage(fld.getType());
            if(isClassInSystemPackage(fld.getDeclaringClass().getType()))
                curFieldIsSystem = true;
            if(curFieldIsSystem)
            {
                hasSystemType = true;
                continue;
            }
            if(hasSystemType)
                return false;
        }

        return true;
    }

    public void setExcludeSystemComponents(boolean excludeSystemComponents)
    {
        this.excludeSystemComponents = excludeSystemComponents;
    }

    public boolean isStubImplementation(Body body)
    {
        Constant stubConst = StringConstant.v("Stub!");
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Stmt stmt = (Stmt)u;
            if(stmt.containsInvokeExpr())
            {
                InvokeExpr iexpr = stmt.getInvokeExpr();
                SootMethod targetMethod = iexpr.getMethod();
                if(targetMethod.isConstructor() && targetMethod.getDeclaringClass().getName().equals("java.lang.RuntimeException") && iexpr.getArgCount() > 0 && iexpr.getArg(0).equals(stubConst))
                    return true;
            }
        }

        return false;
    }

    private static SystemClassHandler instance;
    private boolean excludeSystemComponents;
}
