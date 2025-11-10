// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllocDotField.java

package soot.jimple.spark.pag;

import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.pag:
//            Node, PAG, AllocNode, SparkField

public class AllocDotField extends Node
{

    public AllocNode getBase()
    {
        return base;
    }

    public SparkField getField()
    {
        return field;
    }

    public String toString()
    {
        return (new StringBuilder()).append("AllocDotField ").append(getNumber()).append(" ").append(base).append(".").append(field).toString();
    }

    AllocDotField(PAG pag, AllocNode base, SparkField field)
    {
        super(pag, null);
        if(field == null)
        {
            throw new RuntimeException("null field");
        } else
        {
            this.base = base;
            this.field = field;
            base.addField(this, field);
            pag.getAllocDotFieldNodeNumberer().add(this);
            return;
        }
    }

    protected AllocNode base;
    protected SparkField field;
}
