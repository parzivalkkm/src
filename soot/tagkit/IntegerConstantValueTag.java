// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegerConstantValueTag.java

package soot.tagkit;

import soot.jimple.Constant;
import soot.jimple.IntConstant;

// Referenced classes of package soot.tagkit:
//            ConstantValueTag

public class IntegerConstantValueTag extends ConstantValueTag
{

    public IntegerConstantValueTag(int value)
    {
        super(new byte[] {
            (byte)(value >> 24 & 0xff), (byte)(value >> 16 & 0xff), (byte)(value >> 8 & 0xff), (byte)(value & 0xff)
        });
        this.value = value;
    }

    public int getIntValue()
    {
        return value;
    }

    public String getName()
    {
        return "IntegerConstantValueTag";
    }

    public String toString()
    {
        return (new StringBuilder()).append("ConstantValue: ").append(Integer.toString(value)).toString();
    }

    public IntConstant getConstant()
    {
        return IntConstant.v(value);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + value;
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
            IntegerConstantValueTag other = (IntegerConstantValueTag)obj;
            return value == other.value;
        }
    }

    public volatile Constant getConstant()
    {
        return getConstant();
    }

    public static final String NAME = "IntegerConstantValueTag";
    private final int value;
}
