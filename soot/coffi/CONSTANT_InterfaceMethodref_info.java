// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_InterfaceMethodref_info.java

package soot.coffi;

import soot.Value;

// Referenced classes of package soot.coffi:
//            cp_info, CONSTANT_Class_info, CONSTANT_NameAndType_info, ICONSTANT_Methodref_info

class CONSTANT_InterfaceMethodref_info extends cp_info
    implements ICONSTANT_Methodref_info
{

    CONSTANT_InterfaceMethodref_info()
    {
    }

    public int size()
    {
        return 5;
    }

    public String toString(cp_info constant_pool[])
    {
        CONSTANT_Class_info cc = (CONSTANT_Class_info)(CONSTANT_Class_info)constant_pool[class_index];
        CONSTANT_NameAndType_info cn = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[name_and_type_index];
        return (new StringBuilder()).append(cc.toString(constant_pool)).append(".").append(cn.toString(constant_pool)).toString();
    }

    public String typeName()
    {
        return "interfacemethodref";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
            return tag - cp.tag;
        CONSTANT_InterfaceMethodref_info cu = (CONSTANT_InterfaceMethodref_info)cp;
        int i = constant_pool[class_index].compareTo(constant_pool, cp_constant_pool[cu.class_index], cp_constant_pool);
        if(i != 0)
            return i;
        else
            return constant_pool[name_and_type_index].compareTo(constant_pool, cp_constant_pool[cu.name_and_type_index], cp_constant_pool);
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        throw new UnsupportedOperationException((new StringBuilder()).append("cannot convert to Jimple: ").append(typeName()).toString());
    }

    public int getClassIndex()
    {
        return class_index;
    }

    public int getNameAndTypeIndex()
    {
        return name_and_type_index;
    }

    public int class_index;
    public int name_and_type_index;
}
