// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNumberTable_attribute.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            attribute_info, line_number_table_entry

public class LineNumberTable_attribute extends attribute_info
{

    public LineNumberTable_attribute()
    {
    }

    public String toString()
    {
        String sv = (new StringBuilder()).append("LineNumberTable : ").append(line_number_table_length).append("\n").toString();
        for(int i = 0; i < line_number_table_length; i++)
        {
            sv = (new StringBuilder()).append(sv).append("LineNumber(").append(line_number_table[i].start_pc).append(":").append(line_number_table[i].start_inst).append(",").append(line_number_table[i].line_number).append(")").toString();
            sv = (new StringBuilder()).append(sv).append("\n").toString();
        }

        return sv;
    }

    public int line_number_table_length;
    public line_number_table_entry line_number_table[];
}
