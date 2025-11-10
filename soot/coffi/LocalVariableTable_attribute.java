// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalVariableTable_attribute.java

package soot.coffi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.coffi:
//            attribute_info, CONSTANT_Utf8_info, local_variable_table_entry, Util, 
//            cp_info

class LocalVariableTable_attribute extends attribute_info
{

    LocalVariableTable_attribute()
    {
    }

    public String getLocalVariableName(cp_info constant_pool[], int idx)
    {
        return getLocalVariableName(constant_pool, idx, -1);
    }

    public String getLocalVariableName(cp_info constant_pool[], int idx, int code)
    {
        for(int i = 0; i < local_variable_table_length; i++)
        {
            local_variable_table_entry e = local_variable_table[i];
            if(e.index == idx && (code == -1 || code >= e.start_pc && code < e.start_pc + e.length))
                if(constant_pool[e.name_index] instanceof CONSTANT_Utf8_info)
                {
                    String n = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[e.name_index]).convert();
                    if(Util.v().isValidJimpleName(n))
                        return n;
                    else
                        return null;
                } else
                {
                    throw new RuntimeException("What? A local variable table name_index isn't a UTF8 entry?");
                }
        }

        return null;
    }

    public String getLocalVariableDescriptor(cp_info constant_pool[], int idx, int code)
    {
        for(int i = 0; i < local_variable_table_length; i++)
        {
            local_variable_table_entry e = local_variable_table[i];
            if(e.index == idx && (code == -1 || code >= e.start_pc && code < e.start_pc + e.length))
                if(constant_pool[e.descriptor_index] instanceof CONSTANT_Utf8_info)
                {
                    String n = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[e.descriptor_index]).convert();
                    return n;
                } else
                {
                    throw new RuntimeException("What? A local variable table name_index isn't a UTF8 entry?");
                }
        }

        return null;
    }

    public String getEntryName(cp_info constant_pool[], int entryIndex)
    {
        local_variable_table_entry e = local_variable_table[entryIndex];
        if(!(constant_pool[e.name_index] instanceof CONSTANT_Utf8_info))
            break MISSING_BLOCK_LABEL_52;
        String n = ((CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[e.name_index]).convert();
        if(Util.v().isValidJimpleName(n))
            return n;
        try
        {
            return null;
        }
        catch(ArrayIndexOutOfBoundsException x)
        {
            return null;
        }
        throw new RuntimeException("name_index not addressing an UTF8 entry.");
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer();
        for(int i = 0; i < local_variable_table_length; i++)
            buffer.append((new StringBuilder()).append(local_variable_table[i].toString()).append("\n").toString());

        return buffer.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/LocalVariableTable_attribute);
    public int local_variable_table_length;
    public local_variable_table_entry local_variable_table[];

}
