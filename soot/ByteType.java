// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, IntegerType, 
//            G, Singletons

public class ByteType extends PrimType
    implements IntegerType
{

    public ByteType(Singletons.Global g)
    {
    }

    public static ByteType v()
    {
        return G.v().soot_ByteType();
    }

    public int hashCode()
    {
        return 0x813d1329;
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "byte";
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseByteType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Byte";
        else
            return "java.lang.Byte";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Byte;
    }

    public Class getJavaPrimitiveType()
    {
        return Byte.TYPE;
    }

    public static final int HASHCODE = 0x813d1329;
}
