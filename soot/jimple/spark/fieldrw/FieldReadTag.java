// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldReadTag.java

package soot.jimple.spark.fieldrw;

import java.util.Set;

// Referenced classes of package soot.jimple.spark.fieldrw:
//            FieldRWTag

public class FieldReadTag extends FieldRWTag
{

    FieldReadTag(Set fields)
    {
        super(fields);
    }

    public String getName()
    {
        return "FieldReadTag";
    }

    public static final String NAME = "FieldReadTag";
}
