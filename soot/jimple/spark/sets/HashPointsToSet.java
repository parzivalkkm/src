// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashPointsToSet.java

package soot.jimple.spark.sets;

import java.util.*;
import soot.Type;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetVisitor, P2SetFactory

public final class HashPointsToSet extends PointsToSetInternal
{

    public HashPointsToSet(Type type, PAG pag)
    {
        super(type);
        this.pag = null;
        this.pag = pag;
    }

    public final boolean isEmpty()
    {
        return s.isEmpty();
    }

    public final boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        if((other instanceof HashPointsToSet) && exclude == null && (pag.getTypeManager().getFastHierarchy() == null || type == null || type.equals(other.type)))
            return s.addAll(((HashPointsToSet)other).s);
        else
            return super.addAll(other, exclude);
    }

    public final boolean forall(P2SetVisitor v)
    {
        for(Iterator it = (new ArrayList(s)).iterator(); it.hasNext(); v.visit((Node)it.next()));
        return v.getReturnValue();
    }

    public final boolean add(Node n)
    {
        if(pag.getTypeManager().castNeverFails(n.getType(), type))
            return s.add(n);
        else
            return false;
    }

    public final boolean contains(Node n)
    {
        return s.contains(n);
    }

    public static P2SetFactory getFactory()
    {
        return new P2SetFactory() {

            public PointsToSetInternal newSet(Type type, PAG pag)
            {
                return new HashPointsToSet(type, pag);
            }

        }
;
    }

    private final HashSet s = new HashSet(4);
    private PAG pag;
}
