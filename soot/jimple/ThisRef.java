// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThisRef.java

package soot.jimple;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            RefSwitch, IdentityRef

public class ThisRef
    implements IdentityRef
{

    public ThisRef(RefType thisType)
    {
        this.thisType = thisType;
    }

    public boolean equivTo(Object o)
    {
        return (o instanceof ThisRef) && thisType.equals(((ThisRef)o).thisType);
    }

    public int equivHashCode()
    {
        return thisType.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("@this: ").append(thisType).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.identityRef(this);
    }

    public final List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Type getType()
    {
        return thisType;
    }

    public void apply(Switch sw)
    {
        ((RefSwitch)sw).caseThisRef(this);
    }

    public Object clone()
    {
        return new ThisRef(thisType);
    }

    RefType thisType;
}
