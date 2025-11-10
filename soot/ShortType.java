// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShortType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, IntegerType, 
//            G, Singletons

public class ShortType extends PrimType
    implements IntegerType
{

    public ShortType(Singletons.Global g)
    {
    }

    public static ShortType v()
    {
        return G.v().soot_ShortType();
    }

    public int hashCode()
    {
        return 0x8b817dd3;
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "short";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseShortType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Int16";
        else
            return "java.lang.Short";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Short;
    }

    public Class getJavaPrimitiveType()
    {
        return Short.TYPE;
    }

    public static final int HASHCODE = 0x8b817dd3;
}
