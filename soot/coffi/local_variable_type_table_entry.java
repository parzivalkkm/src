// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   local_variable_type_table_entry.java

package soot.coffi;


class local_variable_type_table_entry
{

    local_variable_type_table_entry()
    {
    }

    public String toString()
    {
        return (new StringBuilder()).append("start: ").append(start_pc).append("length: ").append(length).append("name_index: ").append(name_index).append("signature_index: ").append(signature_index).append("index: ").append(index).toString();
    }

    public int start_pc;
    public int length;
    public int name_index;
    public int signature_index;
    public int index;
}
