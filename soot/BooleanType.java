// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, IntegerType, 
//            G, Singletons

public class BooleanType extends PrimType
    implements IntegerType
{

    public BooleanType(Singletons.Global g)
    {
    }

    public static BooleanType v()
    {
        return G.v().soot_BooleanType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public int hashCode()
    {
        return 0x1c4585da;
    }

    public String toString()
    {
        return "boolean";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseBooleanType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Boolean";
        else
            return "java.lang.Boolean";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Boolean;
    }

    public Class getJavaPrimitiveType()
    {
        return Boolean.TYPE;
    }

    public static final int HASHCODE = 0x1c4585da;
}
