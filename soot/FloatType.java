// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, G, 
//            Singletons

public class FloatType extends PrimType
{

    public FloatType(Singletons.Global g)
    {
    }

    public static FloatType v()
    {
        return G.v().soot_FloatType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0xa84373fa;
    }

    public String toString()
    {
        return "float";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseFloatType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Single";
        else
            return "java.lang.Float";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Float;
    }

    public Class getJavaPrimitiveType()
    {
        return Float.TYPE;
    }

    public static final int HASHCODE = 0xa84373fa;
}
