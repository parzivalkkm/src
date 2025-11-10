// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Class_info.java

package soot.coffi;

import soot.Value;
import soot.jimple.ClassConstant;

// Referenced classes of package soot.coffi:
//            cp_info, CONSTANT_Utf8_info

public class CONSTANT_Class_info extends cp_info
{

    public CONSTANT_Class_info()
    {
    }

    public int size()
    {
        return 3;
    }

    public String toString(cp_info constant_pool[])
    {
        CONSTANT_Utf8_info ci = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index];
        return ci.convert();
    }

    public String typeName()
    {
        return "class";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
        {
            return tag - cp.tag;
        } else
        {
            CONSTANT_Class_info cu = (CONSTANT_Class_info)cp;
            return ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index]).compareTo(cp_constant_pool[cu.name_index]);
        }
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        CONSTANT_Utf8_info ci = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index];
        String name = ci.convert();
        return ClassConstant.v(name);
    }

    public int name_index;
}
