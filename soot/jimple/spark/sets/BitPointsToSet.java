// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitPointsToSet.java

package soot.jimple.spark.sets;

import soot.Type;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.util.*;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetVisitor, P2SetFactory

public final class BitPointsToSet extends PointsToSetInternal
{

    public BitPointsToSet(Type type, PAG pag)
    {
        super(type);
        bits = null;
        empty = true;
        this.pag = null;
        this.pag = pag;
        bits = new BitVector(pag.getAllocNodeNumberer().size());
    }

    public final boolean isEmpty()
    {
        return empty;
    }

    private final boolean superAddAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        boolean ret = super.addAll(other, exclude);
        if(ret)
            empty = false;
        return ret;
    }

    private final boolean nativeAddAll(BitPointsToSet other, BitPointsToSet exclude)
    {
        BitVector mask = null;
        TypeManager typeManager = pag.getTypeManager();
        if(!typeManager.castNeverFails(other.getType(), getType()))
            mask = typeManager.get(getType());
        BitVector obits = other != null ? other.bits : null;
        BitVector ebits = exclude != null ? exclude.bits : null;
        boolean ret = bits.orAndAndNot(obits, mask, ebits);
        if(ret)
            empty = false;
        return ret;
    }

    public final boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        if(other != null && !(other instanceof BitPointsToSet) || exclude != null && !(exclude instanceof BitPointsToSet))
            return superAddAll(other, exclude);
        else
            return nativeAddAll((BitPointsToSet)other, (BitPointsToSet)exclude);
    }

    public final boolean forall(P2SetVisitor v)
    {
        for(BitSetIterator it = bits.iterator(); it.hasNext(); v.visit((Node)pag.getAllocNodeNumberer().get(it.next())));
        return v.getReturnValue();
    }

    public final boolean add(Node n)
    {
        if(pag.getTypeManager().castNeverFails(n.getType(), type))
            return fastAdd(n);
        else
            return false;
    }

    public final boolean contains(Node n)
    {
        return bits.get(n.getNumber());
    }

    public static P2SetFactory getFactory()
    {
        return new P2SetFactory() {

            public PointsToSetInternal newSet(Type type, PAG pag)
            {
                return new BitPointsToSet(type, pag);
            }

        }
;
    }

    private boolean fastAdd(Node n)
    {
        boolean ret = bits.set(n.getNumber());
        if(ret)
            empty = false;
        return ret;
    }

    private BitVector bits;
    private boolean empty;
    private PAG pag;
}
