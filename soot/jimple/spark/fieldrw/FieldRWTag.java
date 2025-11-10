// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldRWTag.java

package soot.jimple.spark.fieldrw;

import java.util.Iterator;
import java.util.Set;
import soot.SootClass;
import soot.SootField;
import soot.tagkit.Tag;

public abstract class FieldRWTag
    implements Tag
{

    FieldRWTag(Set fields)
    {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        SootField field;
        for(Iterator iterator = fields.iterator(); iterator.hasNext(); sb.append(field.getName()))
        {
            field = (SootField)iterator.next();
            if(first)
                first = false;
            else
                sb.append('%');
            sb.append(field.getDeclaringClass().getName());
            sb.append(':');
        }

        fieldNames = sb.toString();
    }

    public byte[] getValue()
    {
        byte bytes[] = fieldNames.getBytes();
        byte ret[] = new byte[bytes.length + 2];
        ret[0] = (byte)(bytes.length / 256);
        ret[1] = (byte)(bytes.length % 256);
        System.arraycopy(bytes, 0, ret, 2, bytes.length);
        return ret;
    }

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(fieldNames).toString();
    }

    private final String fieldNames;
}
