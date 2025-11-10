// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldRefNode.java

package soot.jimple.spark.pag;

import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.pag:
//            ValNode, VarNode, PAG, SparkField, 
//            Node

public class FieldRefNode extends ValNode
{

    public VarNode getBase()
    {
        return base;
    }

    public Node getReplacement()
    {
        if(replacement == this)
        {
            if(base.replacement == base)
            {
                return this;
            } else
            {
                Node baseRep = base.getReplacement();
                FieldRefNode newRep = pag.makeFieldRefNode((VarNode)baseRep, field);
                newRep.mergeWith(this);
                return replacement = newRep.getReplacement();
            }
        } else
        {
            return replacement = replacement.getReplacement();
        }
    }

    public SparkField getField()
    {
        return field;
    }

    public String toString()
    {
        return (new StringBuilder()).append("FieldRefNode ").append(getNumber()).append(" ").append(base).append(".").append(field).toString();
    }

    FieldRefNode(PAG pag, VarNode base, SparkField field)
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
            pag.getFieldRefNodeNumberer().add(this);
            return;
        }
    }

    protected VarNode base;
    protected SparkField field;
}
