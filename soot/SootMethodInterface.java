// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethodInterface.java

package soot;

import java.util.List;

// Referenced classes of package soot:
//            SootClass, Type

public interface SootMethodInterface
{

    public abstract SootClass getDeclaringClass();

    public abstract String getName();

    public abstract List getParameterTypes();

    public abstract Type getParameterType(int i);

    public abstract Type getReturnType();

    public abstract boolean isStatic();

    public abstract String getSignature();
}
