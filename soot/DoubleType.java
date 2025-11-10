// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, G, 
//            Singletons

public class DoubleType extends PrimType
{

    public DoubleType(Singletons.Global g)
    {
    }

    public static DoubleType v()
    {
        return G.v().soot_DoubleType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0x4b9d7242;
    }

    public String toString()
    {
        return "double";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseDoubleType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Double";
        else
            return "java.lang.Double";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Double;
    }

    public Class getJavaPrimitiveType()
    {
        return Double.TYPE;
    }

    public static final int HASHCODE = 0x4b9d7242;
}
