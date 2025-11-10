// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_NameAndType_info.java

package soot.coffi;

import soot.Value;

// Referenced classes of package soot.coffi:
//            cp_info, CONSTANT_Utf8_info

class CONSTANT_NameAndType_info extends cp_info
{

    CONSTANT_NameAndType_info()
    {
    }

    public int size()
    {
        return 5;
    }

    public String toString(cp_info constant_pool[])
    {
        CONSTANT_Utf8_info ci = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index];
        return ci.convert();
    }

    public String typeName()
    {
        return "nameandtype";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
            return tag - cp.tag;
        CONSTANT_NameAndType_info cu = (CONSTANT_NameAndType_info)cp;
        int i = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index]).compareTo(cp_constant_pool[cu.name_index]);
        if(i != 0)
            return i;
        else
            return ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[descriptor_index]).compareTo(cp_constant_pool[cu.descriptor_index]);
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        throw new UnsupportedOperationException((new StringBuilder()).append("cannot convert to Jimple: ").append(typeName()).toString());
    }

    public int name_index;
    public int descriptor_index;
}
