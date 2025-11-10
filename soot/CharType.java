// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharType.java

package soot;

import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            PrimType, TypeSwitch, JavaBasicTypes, IntegerType, 
//            G, Singletons

public class CharType extends PrimType
    implements IntegerType
{

    public CharType(Singletons.Global g)
    {
    }

    public static CharType v()
    {
        return G.v().soot_CharType();
    }

    public boolean equals(Object t)
    {
        return this == t;
    }

    public String toString()
    {
        return "char";
    }

    public int hashCode()
    {
        return 0x739ea474;
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseCharType(this);
    }

    public String getTypeAsString()
    {
        if(Options.v().src_prec() == 7)
            return "System.Char";
        else
            return "java.lang.Character";
    }

    public Class getJavaBoxedType()
    {
        return java/lang/Character;
    }

    public Class getJavaPrimitiveType()
    {
        return Character.TYPE;
    }

    public static final int HASHCODE = 0x739ea474;
}
