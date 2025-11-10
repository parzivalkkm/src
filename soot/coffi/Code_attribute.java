// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Code_attribute.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            attribute_info, LocalVariableTable_attribute, LocalVariableTypeTable_attribute, exception_table_entry

class Code_attribute extends attribute_info
{

    Code_attribute()
    {
    }

    public LocalVariableTable_attribute findLocalVariableTable()
    {
        for(int i = 0; i < attributes_count; i++)
            if(attributes[i] instanceof LocalVariableTable_attribute)
                return (LocalVariableTable_attribute)(LocalVariableTable_attribute)attributes[i];

        return null;
    }

    public LocalVariableTypeTable_attribute findLocalVariableTypeTable()
    {
        for(int i = 0; i < attributes_count; i++)
            if(attributes[i] instanceof LocalVariableTypeTable_attribute)
                return (LocalVariableTypeTable_attribute)(LocalVariableTypeTable_attribute)attributes[i];

        return null;
    }

    public int max_stack;
    public int max_locals;
    public long code_length;
    public byte code[];
    public int exception_table_length;
    public exception_table_entry exception_table[];
    int attributes_count;
    attribute_info attributes[];
}
