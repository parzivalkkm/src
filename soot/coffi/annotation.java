// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   annotation.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            attribute_info, element_value

public class annotation extends attribute_info
{

    public annotation()
    {
    }

    public int type_index;
    public int num_element_value_pairs;
    public element_value element_value_pairs[];
}
