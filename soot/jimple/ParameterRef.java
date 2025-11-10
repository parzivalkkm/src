// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParameterRef.java

package soot.jimple;

import java.util.Collections;
import java.util.List;
import soot.Type;
import soot.UnitPrinter;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            RefSwitch, IdentityRef

public class ParameterRef
    implements IdentityRef
{

    public ParameterRef(Type paramType, int number)
    {
        n = number;
        this.paramType = paramType;
    }

    public boolean equivTo(Object o)
    {
        if(o instanceof ParameterRef)
            return n == ((ParameterRef)o).n && paramType.equals(((ParameterRef)o).paramType);
        else
            return false;
    }

    public int equivHashCode()
    {
        return n * 101 + paramType.hashCode() * 17;
    }

    public Object clone()
    {
        return new ParameterRef(paramType, n);
    }

    public String toString()
    {
        return (new StringBuilder()).append("@parameter").append(n).append(": ").append(paramType).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.identityRef(this);
    }

    public int getIndex()
    {
        return n;
    }

    public void setIndex(int index)
    {
        n = index;
    }

    public final List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public Type getType()
    {
        return paramType;
    }

    public void apply(Switch sw)
    {
        ((RefSwitch)sw).caseParameterRef(this);
    }

    int n;
    Type paramType;
}
