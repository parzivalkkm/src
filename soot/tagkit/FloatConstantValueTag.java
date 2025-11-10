// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatConstantValueTag.java

package soot.tagkit;

import soot.jimple.Constant;
import soot.jimple.FloatConstant;

// Referenced classes of package soot.tagkit:
//            ConstantValueTag

public class FloatConstantValueTag extends ConstantValueTag
{

    public FloatConstantValueTag(float value)
    {
        super(null);
        this.value = value;
    }

    public float getFloatValue()
    {
        return value;
    }

    public String getName()
    {
        return "FloatConstantValueTag";
    }

    public String toString()
    {
        return (new StringBuilder()).append("ConstantValue: ").append(Float.toString(value)).toString();
    }

    public FloatConstant getConstant()
    {
        return FloatConstant.v(value);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + Float.floatToIntBits(value);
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
            FloatConstantValueTag other = (FloatConstantValueTag)obj;
            return Float.floatToIntBits(value) == Float.floatToIntBits(other.value);
        }
    }

    public volatile Constant getConstant()
    {
        return getConstant();
    }

    public static final String NAME = "FloatConstantValueTag";
    private final float value;
}
