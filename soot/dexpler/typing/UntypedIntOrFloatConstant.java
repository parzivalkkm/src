// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UntypedIntOrFloatConstant.java

package soot.dexpler.typing;

import soot.*;
import soot.jimple.*;

// Referenced classes of package soot.dexpler.typing:
//            UntypedConstant

public class UntypedIntOrFloatConstant extends UntypedConstant
{

    private UntypedIntOrFloatConstant(int value)
    {
        this.value = value;
    }

    public static UntypedIntOrFloatConstant v(int value)
    {
        return new UntypedIntOrFloatConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof UntypedIntOrFloatConstant) && ((UntypedIntOrFloatConstant)c).value == value;
    }

    public int hashCode()
    {
        return value ^ value >>> 32;
    }

    public FloatConstant toFloatConstant()
    {
        return FloatConstant.v(Float.intBitsToFloat(value));
    }

    public IntConstant toIntConstant()
    {
        return IntConstant.v(value);
    }

    public Value defineType(Type t)
    {
        if(t instanceof FloatType)
            return toFloatConstant();
        if((t instanceof IntType) || (t instanceof CharType) || (t instanceof BooleanType) || (t instanceof ByteType) || (t instanceof ShortType))
            return toIntConstant();
        if(value == 0 && (t instanceof RefLikeType))
            return NullConstant.v();
        if(t == null)
            return toIntConstant();
        else
            throw new RuntimeException((new StringBuilder()).append("error: expected Float type or Int-like type. Got ").append(t).toString());
    }

    private static final long serialVersionUID = 0x3d3fb004be8a9aceL;
    public final int value;
}
