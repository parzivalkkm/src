// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVariableTypeTable_attribute.java

package soot.coffi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.coffi:
//            attribute_info, CONSTANT_Utf8_info, local_variable_type_table_entry, cp_info

class LocalVariableTypeTable_attribute extends attribute_info
{

    LocalVariableTypeTable_attribute()
    {
    }

    public String getLocalVariableType(cp_info constant_pool[], int idx)
    {
        return getLocalVariableType(constant_pool, idx, -1);
    }

    public String getLocalVariableType(cp_info constant_pool[], int idx, int code)
    {
        for(int i = 0; i < local_variable_type_table_length; i++)
        {
            local_variable_type_table_entry e = local_variable_type_table[i];
            if(e.index != idx || code != -1 && (code < e.start_pc || code > e.start_pc + e.length))
                continue;
            String s;
            if(constant_pool[e.signature_index] instanceof CONSTANT_Utf8_info)
                s = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[e.signature_index]).convert();
            else
                throw new RuntimeException("What? A local variable type table signature_index isn't a UTF8 entry?");
        }

        return null;
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer();
        for(int i = 0; i < local_variable_type_table_length; i++)
            buffer.append((new StringBuilder()).append(local_variable_type_table[i].toString()).append("\n").toString());

        return buffer.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/LocalVariableTypeTable_attribute);
    public int local_variable_type_table_length;
    public local_variable_type_table_entry local_variable_type_table[];

}
