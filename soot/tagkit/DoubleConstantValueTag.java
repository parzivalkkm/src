// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleConstantValueTag.java

package soot.tagkit;

import soot.jimple.Constant;
import soot.jimple.DoubleConstant;

// Referenced classes of package soot.tagkit:
//            ConstantValueTag

public class DoubleConstantValueTag extends ConstantValueTag
{

    public DoubleConstantValueTag(double val)
    {
        super(null);
        value = val;
    }

    public double getDoubleValue()
    {
        return value;
    }

    public String getName()
    {
        return "DoubleConstantValueTag";
    }

    public String toString()
    {
        return (new StringBuilder()).append("ConstantValue: ").append(Double.toString(value)).toString();
    }

    public DoubleConstant getConstant()
    {
        return DoubleConstant.v(value);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        long temp = Double.doubleToLongBits(value);
        result = 31 * result + (int)(temp ^ temp >>> 32);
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
            DoubleConstantValueTag other = (DoubleConstantValueTag)obj;
            return Double.doubleToLongBits(value) == Double.doubleToLongBits(other.value);
        }
    }

    public volatile Constant getConstant()
    {
        return getConstant();
    }

    public static final String NAME = "DoubleConstantValueTag";
    private final double value;
}
