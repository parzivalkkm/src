// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSectionAwareSideEffectAnalysis.java

package soot.jimple.toolkits.thread.synchronization;

import soot.*;
import soot.jimple.FieldRef;

class WholeObject
{

    public WholeObject(Type type)
    {
        this.type = type;
    }

    public WholeObject()
    {
        type = null;
    }

    public String toString()
    {
        return (new StringBuilder()).append("All Fields").append(type != null ? (new StringBuilder()).append(" (").append(type).append(")").toString() : "").toString();
    }

    public int hashCode()
    {
        if(type == null)
            return 1;
        else
            return type.hashCode();
    }

    public boolean equals(Object o)
    {
        if(type == null)
            return true;
        if(o instanceof WholeObject)
        {
            WholeObject other = (WholeObject)o;
            if(other.type == null)
                return true;
            else
                return type == other.type;
        }
        if(o instanceof FieldRef)
            return type == ((FieldRef)o).getType();
        if(o instanceof SootFieldRef)
            return type == ((SootFieldRef)o).type();
        if(o instanceof SootField)
            return type == ((SootField)o).getType();
        else
            return true;
    }

    Type type;
}
