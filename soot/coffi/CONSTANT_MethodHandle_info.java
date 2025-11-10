// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_MethodHandle_info.java

package soot.coffi;

import soot.Value;

// Referenced classes of package soot.coffi:
//            cp_info

class CONSTANT_MethodHandle_info extends cp_info
{

    CONSTANT_MethodHandle_info()
    {
    }

    public int size()
    {
        return 4;
    }

    public String toString(cp_info constant_pool[])
    {
        cp_info target = constant_pool[target_index];
        return target.toString(constant_pool);
    }

    public String typeName()
    {
        return "methodhandle";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
            return tag - cp.tag;
        CONSTANT_MethodHandle_info cu = (CONSTANT_MethodHandle_info)cp;
        int i = constant_pool[target_index].compareTo(constant_pool, cp_constant_pool[cu.target_index], cp_constant_pool);
        if(i != 0)
            return i;
        else
            return kind - cu.kind;
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        return constant_pool[target_index].createJimpleConstantValue(constant_pool);
    }

    public int kind;
    public int target_index;
}
