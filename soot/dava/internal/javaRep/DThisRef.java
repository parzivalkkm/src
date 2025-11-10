// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DThisRef.java

package soot.dava.internal.javaRep;

import soot.RefType;
import soot.jimple.ThisRef;

public class DThisRef extends ThisRef
{

    public DThisRef(RefType thisType)
    {
        super(thisType);
    }

    public String toString()
    {
        return (new StringBuilder()).append("this: ").append(getType()).toString();
    }

    public Object clone()
    {
        return new DThisRef((RefType)getType());
    }
}
