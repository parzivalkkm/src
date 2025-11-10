// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Double_info.java

package soot.coffi;

import soot.Value;
import soot.jimple.DoubleConstant;

// Referenced classes of package soot.coffi:
//            cp_info

class CONSTANT_Double_info extends cp_info
{

    CONSTANT_Double_info()
    {
    }

    public int size()
    {
        return 9;
    }

    public double convert()
    {
        return Double.longBitsToDouble(ints2long(high, low));
    }

    public String toString(cp_info constant_pool[])
    {
        return Double.toString(convert());
    }

    public String typeName()
    {
        return "double";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
        {
            return tag - cp.tag;
        } else
        {
            CONSTANT_Double_info cu = (CONSTANT_Double_info)cp;
            double d = convert() - cu.convert();
            return d <= 0.0D ? d >= 0.0D ? 0 : -1 : 1;
        }
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        return DoubleConstant.v(convert());
    }

    public long high;
    public long low;
}
