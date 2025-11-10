// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Float_info.java

package soot.coffi;

import soot.Value;
import soot.jimple.FloatConstant;

// Referenced classes of package soot.coffi:
//            cp_info

class CONSTANT_Float_info extends cp_info
{

    CONSTANT_Float_info()
    {
    }

    public int size()
    {
        return 5;
    }

    public float convert()
    {
        return Float.intBitsToFloat((int)bytes);
    }

    public String toString(cp_info constant_pool[])
    {
        return Float.toString(bytes);
    }

    public String typeName()
    {
        return "float";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
        {
            return tag - cp.tag;
        } else
        {
            CONSTANT_Float_info cu = (CONSTANT_Float_info)cp;
            float d = convert() - cu.convert();
            return (double)d <= 0.0D ? (double)d >= 0.0D ? 0 : -1 : 1;
        }
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        return FloatConstant.v(convert());
    }

    public long bytes;
}
