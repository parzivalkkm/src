// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Integer_info.java

package soot.coffi;

import soot.Value;
import soot.jimple.IntConstant;

// Referenced classes of package soot.coffi:
//            cp_info

class CONSTANT_Integer_info extends cp_info
{

    CONSTANT_Integer_info()
    {
    }

    public int size()
    {
        return 5;
    }

    public String toString(cp_info constant_pool[])
    {
        return Integer.toString((int)bytes);
    }

    public String typeName()
    {
        return "int";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
        {
            return tag - cp.tag;
        } else
        {
            CONSTANT_Integer_info cu = (CONSTANT_Integer_info)cp;
            return (int)bytes - (int)cu.bytes;
        }
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        return IntConstant.v((int)bytes);
    }

    public long bytes;
}
