// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DStaticFieldRef.java

package soot.dava.internal.javaRep;

import soot.*;
import soot.jimple.StaticFieldRef;

public class DStaticFieldRef extends StaticFieldRef
{

    public void toString(UnitPrinter up)
    {
        if(!supressDeclaringClass)
        {
            up.type(fieldRef.declaringClass().getType());
            up.literal(".");
        }
        up.fieldRef(fieldRef);
    }

    public DStaticFieldRef(SootFieldRef fieldRef, String myClassName)
    {
        super(fieldRef);
        supressDeclaringClass = myClassName.equals(fieldRef.declaringClass().getName());
    }

    public DStaticFieldRef(SootFieldRef fieldRef, boolean supressDeclaringClass)
    {
        super(fieldRef);
        this.supressDeclaringClass = supressDeclaringClass;
    }

    public Object clone()
    {
        return new DStaticFieldRef(fieldRef, supressDeclaringClass);
    }

    private boolean supressDeclaringClass;
}
