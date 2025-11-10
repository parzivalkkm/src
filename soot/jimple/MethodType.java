// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodType.java

package soot.jimple;

import java.util.*;
import soot.*;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Constant, ConstantSwitch

public class MethodType extends Constant
{

    private MethodType(List parameterTypes, Type returnType)
    {
        this.returnType = returnType;
        this.parameterTypes = parameterTypes;
    }

    public static MethodType v(List paramaterTypes, Type returnType)
    {
        return new MethodType(paramaterTypes, returnType);
    }

    public Type getType()
    {
        return RefType.v("java.lang.invoke.MethodType");
    }

    public String toString()
    {
        return (new StringBuilder()).append("methodtype: ").append(SootMethod.getSubSignature("__METHODTYPE__", parameterTypes, returnType)).toString();
    }

    public List getParameterTypes()
    {
        return parameterTypes != null ? parameterTypes : Collections.emptyList();
    }

    public Type getReturnType()
    {
        return returnType;
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseMethodType(this);
    }

    public int hashCode()
    {
        int result = 17;
        result = 31 * result + Objects.hashCode(parameterTypes);
        result = 31 * result + Objects.hashCode(returnType);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            MethodType other = (MethodType)obj;
            return Objects.equals(returnType, other.returnType) && Objects.equals(parameterTypes, other.parameterTypes);
        }
    }

    private static final long serialVersionUID = 0x30e7681601978c97L;
    protected Type returnType;
    protected List parameterTypes;
}
