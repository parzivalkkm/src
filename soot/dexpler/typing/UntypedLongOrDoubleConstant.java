// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UntypedLongOrDoubleConstant.java

package soot.dexpler.typing;

import soot.*;
import soot.jimple.DoubleConstant;
import soot.jimple.LongConstant;

// Referenced classes of package soot.dexpler.typing:
//            UntypedConstant

public class UntypedLongOrDoubleConstant extends UntypedConstant
{

    private UntypedLongOrDoubleConstant(long value)
    {
        this.value = value;
    }

    public static UntypedLongOrDoubleConstant v(long value)
    {
        return new UntypedLongOrDoubleConstant(value);
    }

    public boolean equals(Object c)
    {
        return (c instanceof UntypedLongOrDoubleConstant) && ((UntypedLongOrDoubleConstant)c).value == value;
    }

    public int hashCode()
    {
        return (int)(value ^ value >>> 32);
    }

    public DoubleConstant toDoubleConstant()
    {
        return DoubleConstant.v(Double.longBitsToDouble(value));
    }

    public LongConstant toLongConstant()
    {
        return LongConstant.v(value);
    }

    public Value defineType(Type t)
    {
        if(t instanceof DoubleType)
            return toDoubleConstant();
        if(t instanceof LongType)
            return toLongConstant();
        else
            throw new RuntimeException((new StringBuilder()).append("error: expected Double type or Long type. Got ").append(t).toString());
    }

    private static final long serialVersionUID = 0xc8e785753decd363L;
    public final long value;
}
