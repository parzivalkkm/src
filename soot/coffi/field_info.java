// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   field_info.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            CONSTANT_Utf8_info, ConstantValue_attribute, ClassFile, attribute_info, 
//            cp_info

public class field_info
{

    public field_info()
    {
    }

    public String toName(cp_info constant_pool[])
    {
        CONSTANT_Utf8_info ci = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index];
        return ci.convert();
    }

    public String prototype(cp_info constant_pool[])
    {
        CONSTANT_Utf8_info cm = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index];
        CONSTANT_Utf8_info dm = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[descriptor_index];
        String s = ClassFile.access_string(access_flags, " ");
        if(s.compareTo("") != 0)
            s = (new StringBuilder()).append(s).append(" ").toString();
        return (new StringBuilder()).append(s).append(ClassFile.parseDesc(dm.convert(), "")).append(" ").append(cm.convert()).toString();
    }

    public ConstantValue_attribute findConstantValue_attribute()
    {
        for(int i = 0; i < attributes_count; i++)
            if(attributes[i] instanceof ConstantValue_attribute)
                return (ConstantValue_attribute)(ConstantValue_attribute)attributes[i];

        return null;
    }

    public int access_flags;
    public int name_index;
    public int descriptor_index;
    public int attributes_count;
    public attribute_info attributes[];
}
