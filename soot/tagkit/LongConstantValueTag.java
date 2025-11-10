// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongConstantValueTag.java

package soot.tagkit;

import soot.jimple.Constant;
import soot.jimple.LongConstant;

// Referenced classes of package soot.tagkit:
//            ConstantValueTag

public class LongConstantValueTag extends ConstantValueTag
{

    public LongConstantValueTag(long value)
    {
        super(new byte[] {
            (byte)(int)(value >> 56 & 255L), (byte)(int)(value >> 48 & 255L), (byte)(int)(value >> 40 & 255L), (byte)(int)(value >> 32 & 255L), (byte)(int)(value >> 24 & 255L), (byte)(int)(value >> 16 & 255L), (byte)(int)(value >> 8 & 255L), (byte)(int)(value & 255L)
        });
        this.value = value;
    }

    public long getLongValue()
    {
        return value;
    }

    public String getName()
    {
        return "LongConstantValueTag";
    }

    public String toString()
    {
        return (new StringBuilder()).append("ConstantValue: ").append(Long.toString(value)).toString();
    }

    public LongConstant getConstant()
    {
        return LongConstant.v(value);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (int)(value ^ value >>> 32);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
        {
            return false;
        } else
        {
            LongConstantValueTag other = (LongConstantValueTag)obj;
            return value == other.value;
        }
    }

    public volatile Constant getConstant()
    {
        return getConstant();
    }

    public static final String NAME = "LongConstantValueTag";
    private final long value;
}
