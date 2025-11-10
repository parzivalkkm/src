// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_InvokeDynamic_info.java

package soot.coffi;

import soot.Value;

// Referenced classes of package soot.coffi:
//            cp_info

class CONSTANT_InvokeDynamic_info extends cp_info
{

    CONSTANT_InvokeDynamic_info()
    {
    }

    public int size()
    {
        return 5;
    }

    public String toString(cp_info constant_pool[])
    {
        cp_info bsm = constant_pool[bootstrap_method_index];
        cp_info nat = constant_pool[name_and_type_index];
        return (new StringBuilder()).append(nat.toString(constant_pool)).append(" - ").append(bsm.toString(constant_pool)).toString();
    }

    public String typeName()
    {
        return "invokedynamic";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
            return tag - cp.tag;
        CONSTANT_InvokeDynamic_info cu = (CONSTANT_InvokeDynamic_info)cp;
        int i = constant_pool[bootstrap_method_index].compareTo(constant_pool, cp_constant_pool[cu.bootstrap_method_index], cp_constant_pool);
        if(i != 0)
        {
            return i;
        } else
        {
            i = constant_pool[name_and_type_index].compareTo(constant_pool, cp_constant_pool[cu.name_and_type_index], cp_constant_pool);
            return i;
        }
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        throw new UnsupportedOperationException((new StringBuilder()).append("cannot convert to Jimple: ").append(typeName()).toString());
    }

    public int bootstrap_method_index;
    public int name_and_type_index;
}
