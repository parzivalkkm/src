// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, G, 
//            Singletons

public class LongType extends PrimType
{

    public LongType(Singletons.Global g)
    {
    }

    public static LongType v()
    {
        return G.v().soot_LongType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0x23da077;
    }

    public String toString()
    {
        return "long";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseLongType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Int64";
        else
            return "java.lang.Long";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Long;
    }

    public Class getJavaPrimitiveType()
    {
        return Long.TYPE;
    }

    public static final int HASHCODE = 0x23da077;
}
