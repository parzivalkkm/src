// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarNode.java

package soot.jimple.spark.pag;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.toolkits.scalar.Pair;
import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.pag:
//            ValNode, FieldRefNode, PAG, SparkField

public abstract class VarNode extends ValNode
    implements Comparable
{

    public Context context()
    {
        return null;
    }

    public Collection getAllFieldRefs()
    {
        if(fields == null)
            return Collections.emptyList();
        else
            return fields.values();
    }

    public FieldRefNode dot(SparkField field)
    {
        return fields != null ? (FieldRefNode)fields.get(field) : null;
    }

    public int compareTo(Object o)
    {
        VarNode other = (VarNode)o;
        if(other.finishingNumber == finishingNumber && other != this)
        {
            logger.debug((new StringBuilder()).append("This is: ").append(this).append(" with id ").append(getNumber()).append(" and number ").append(finishingNumber).toString());
            logger.debug((new StringBuilder()).append("Other is: ").append(other).append(" with id ").append(other.getNumber()).append(" and number ").append(other.finishingNumber).toString());
            throw new RuntimeException("Comparison error");
        } else
        {
            return other.finishingNumber - finishingNumber;
        }
    }

    public void setFinishingNumber(int i)
    {
        finishingNumber = i;
        if(i > pag.maxFinishNumber)
            pag.maxFinishNumber = i;
    }

    public Object getVariable()
    {
        return variable;
    }

    public void setInterProcTarget()
    {
        interProcTarget = true;
    }

    public boolean isInterProcTarget()
    {
        return interProcTarget;
    }

    public void setInterProcSource()
    {
        interProcSource = true;
    }

    public boolean isInterProcSource()
    {
        return interProcSource;
    }

    public boolean isThisPtr()
    {
        if(variable instanceof Pair)
        {
            Pair o = (Pair)variable;
            return o.isThisParameter();
        } else
        {
            return false;
        }
    }

    VarNode(PAG pag, Object variable, Type t)
    {
        super(pag, t);
        finishingNumber = 0;
        interProcTarget = false;
        interProcSource = false;
        numDerefs = 0;
        if(!(t instanceof RefLikeType) || (t instanceof AnySubType))
        {
            throw new RuntimeException((new StringBuilder()).append("Attempt to create VarNode of type ").append(t).toString());
        } else
        {
            this.variable = variable;
            pag.getVarNodeNumberer().add(this);
            setFinishingNumber(++pag.maxFinishNumber);
            return;
        }
    }

    void addField(FieldRefNode frn, SparkField field)
    {
        if(fields == null)
            fields = new HashMap();
        fields.put(field, frn);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/pag/VarNode);
    protected Object variable;
    protected Map fields;
    protected int finishingNumber;
    protected boolean interProcTarget;
    protected boolean interProcSource;
    protected int numDerefs;

}
