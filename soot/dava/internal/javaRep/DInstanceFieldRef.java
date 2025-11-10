// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DInstanceFieldRef.java

package soot.dava.internal.javaRep;

import java.util.HashSet;
import soot.*;
import soot.grimp.internal.GInstanceFieldRef;

public class DInstanceFieldRef extends GInstanceFieldRef
{

    public DInstanceFieldRef(Value base, SootFieldRef fieldRef, HashSet thisLocals)
    {
        super(base, fieldRef);
        this.thisLocals = thisLocals;
    }

    public void toString(UnitPrinter up)
    {
        if(thisLocals.contains(getBase()))
            up.fieldRef(fieldRef);
        else
            super.toString(up);
    }

    public String toString()
    {
        if(thisLocals.contains(getBase()))
            return fieldRef.name();
        else
            return super.toString();
    }

    public Object clone()
    {
        return new DInstanceFieldRef(getBase(), fieldRef, thisLocals);
    }

    private HashSet thisLocals;
}
