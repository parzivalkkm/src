// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, IntegerType, 
//            G, Singletons

public class IntType extends PrimType
    implements IntegerType
{

    public IntType(Singletons.Global g)
    {
    }

    public static IntType v()
    {
        return G.v().soot_IntType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0xb747239f;
    }

    public String toString()
    {
        return "int";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseIntType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Int32";
        else
            return "java.lang.Integer";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Integer;
    }

    public Class getJavaPrimitiveType()
    {
        return Integer.TYPE;
    }

    public static final int HASHCODE = 0xb747239f;
}
