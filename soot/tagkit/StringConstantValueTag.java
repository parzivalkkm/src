// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringConstantValueTag.java

package soot.tagkit;

import soot.coffi.CONSTANT_Utf8_info;
import soot.jimple.Constant;
import soot.jimple.StringConstant;

// Referenced classes of package soot.tagkit:
//            ConstantValueTag

public class StringConstantValueTag extends ConstantValueTag
{

    public StringConstantValueTag(String value)
    {
        super(CONSTANT_Utf8_info.toUtf8(value));
        this.value = value;
    }

    public String getStringValue()
    {
        return value;
    }

    public String getName()
    {
        return "StringConstantValueTag";
    }

    public String toString()
    {
        return (new StringBuilder()).append("ConstantValue: ").append(value).toString();
    }

    public StringConstant getConstant()
    {
        return StringConstant.v(value);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj) || getClass() != obj.getClass())
            return false;
        StringConstantValueTag other = (StringConstantValueTag)obj;
        if(value == null)
        {
            if(other.value != null)
                return false;
        } else
        if(!value.equals(other.value))
            return false;
        return true;
    }

    public volatile Constant getConstant()
    {
        return getConstant();
    }

    public static final String NAME = "StringConstantValueTag";
    private final String value;
}
