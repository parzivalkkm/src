// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvokeExpr.java

package soot.jimple;

import java.util.List;
import soot.*;

// Referenced classes of package soot.jimple:
//            Expr

public interface InvokeExpr
    extends Expr
{

    public abstract void setMethodRef(SootMethodRef sootmethodref);

    public abstract SootMethodRef getMethodRef();

    public abstract SootMethod getMethod();

    public abstract List getArgs();

    public abstract Value getArg(int i);

    public abstract int getArgCount();

    public abstract void setArg(int i, Value value);

    public abstract ValueBox getArgBox(int i);
}
