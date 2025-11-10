// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeParameter.java

package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.TypeVariable;

// Referenced classes of package com.google.common.reflect:
//            TypeCapture

public abstract class TypeParameter extends TypeCapture
{

    protected TypeParameter()
    {
        java.lang.reflect.Type type = capture();
        Preconditions.checkArgument(type instanceof TypeVariable, "%s should be a type variable.", type);
        typeVariable = (TypeVariable)type;
    }

    public final int hashCode()
    {
        return typeVariable.hashCode();
    }

    public final boolean equals(Object o)
    {
        if(o instanceof TypeParameter)
        {
            TypeParameter that = (TypeParameter)o;
            return typeVariable.equals(that.typeVariable);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return typeVariable.toString();
    }

    final TypeVariable typeVariable;
}
