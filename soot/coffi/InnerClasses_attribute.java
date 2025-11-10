// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClasses_attribute.java

package soot.coffi;


// Referenced classes of package soot.coffi:
//            attribute_info, inner_class_entry

class InnerClasses_attribute extends attribute_info
{

    InnerClasses_attribute()
    {
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer();
        for(int i = 0; i < inner_classes_length; i++)
        {
            buffer.append(inner_classes[i]);
            buffer.append('\n');
        }

        return buffer.toString();
    }

    public int inner_classes_length;
    public inner_class_entry inner_classes[];
}
