// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Long_info.java

package soot.coffi;

import soot.Value;
import soot.jimple.LongConstant;

// Referenced classes of package soot.coffi:
//            cp_info

class CONSTANT_Long_info extends cp_info
{

    CONSTANT_Long_info()
    {
    }

    public int size()
    {
        return 9;
    }

    public long convert()
    {
        return ints2long(high, low);
    }

    public String toString(cp_info constant_pool[])
    {
        return (new StringBuilder()).append("(").append(high).append(",").append(low).append(") = ").append(Long.toString(convert())).toString();
    }

    public String typeName()
    {
        return "long";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
        {
            return tag - cp.tag;
        } else
        {
            CONSTANT_Long_info cu = (CONSTANT_Long_info)cp;
            long d = convert() - cu.convert();
            return d <= 0L ? d >= 0L ? 0 : -1 : 1;
        }
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        return LongConstant.v(convert());
    }

    public long high;
    public long low;
}
