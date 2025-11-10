// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HybridPointsToSet.java

package soot.jimple.spark.sets;

import soot.Scene;
import soot.Type;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.util.*;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetVisitor, P2SetFactory

public class HybridPointsToSet extends PointsToSetInternal
{

    public HybridPointsToSet(Type type, PAG pag)
    {
        super(type);
        nodes = new Node[16];
        bits = null;
        empty = true;
        this.pag = pag;
    }

    public static void setPointsToSetFactory(P2SetFactory factory)
    {
        HYBRID_PTS_FACTORY = factory;
    }

    public final boolean isEmpty()
    {
        return empty;
    }

    private boolean superAddAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        boolean ret = super.addAll(other, exclude);
        if(ret)
            empty = false;
        return ret;
    }

    private boolean nativeAddAll(HybridPointsToSet other, HybridPointsToSet exclude)
    {
        boolean ret = false;
        TypeManager typeManager = pag.getTypeManager();
        if(other.bits != null)
        {
            convertToBits();
            if(exclude != null)
                exclude.convertToBits();
            BitVector mask = null;
            if(!typeManager.castNeverFails(other.getType(), getType()))
                mask = typeManager.get(getType());
            BitVector ebits = exclude != null ? exclude.bits : null;
            ret = bits.orAndAndNot(other.bits, mask, ebits);
        } else
        {
            for(int i = 0; i < nodes.length && other.nodes[i] != null; i++)
                if(exclude == null || !exclude.contains(other.nodes[i]))
                    ret = add(other.nodes[i]) | ret;

        }
        if(ret)
            empty = false;
        return ret;
    }

    public boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        if(other != null && !(other instanceof HybridPointsToSet) || exclude != null && !(exclude instanceof HybridPointsToSet))
            return superAddAll(other, exclude);
        else
            return nativeAddAll((HybridPointsToSet)other, (HybridPointsToSet)exclude);
    }

    public boolean forall(P2SetVisitor v)
    {
        if(bits == null)
        {
            Node anode[] = nodes;
            int i = anode.length;
            for(int j = 0; j < i; j++)
            {
                Node node = anode[j];
                if(node == null)
                    return v.getReturnValue();
                v.visit(node);
            }

        } else
        {
            for(BitSetIterator it = bits.iterator(); it.hasNext(); v.visit((Node)pag.getAllocNodeNumberer().get(it.next())));
        }
        return v.getReturnValue();
    }

    public boolean add(Node n)
    {
        if(pag.getTypeManager().castNeverFails(n.getType(), type))
            return fastAdd(n);
        else
            return false;
    }

    public boolean contains(Node n)
    {
        if(bits == null)
        {
            Node anode[] = nodes;
            int i = anode.length;
            int j = 0;
            do
            {
                if(j >= i)
                    break;
                Node node = anode[j];
                if(node == n)
                    return true;
                if(node == null)
                    break;
                j++;
            } while(true);
            return false;
        } else
        {
            return bits.get(n.getNumber());
        }
    }

    public static P2SetFactory getFactory()
    {
        return HYBRID_PTS_FACTORY;
    }

    protected boolean fastAdd(Node n)
    {
        if(bits == null)
        {
            for(int i = 0; i < nodes.length; i++)
            {
                if(nodes[i] == null)
                {
                    empty = false;
                    nodes[i] = n;
                    return true;
                }
                if(nodes[i] == n)
                    return false;
            }

            convertToBits();
        }
        boolean ret = bits.set(n.getNumber());
        if(ret)
            empty = false;
        return ret;
    }

    protected void convertToBits()
    {
        if(bits != null)
            return;
        bits = new BitVector(pag.getAllocNodeNumberer().size());
        Node anode[] = nodes;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node node = anode[j];
            if(node != null)
                fastAdd(node);
        }

    }

    public static HybridPointsToSet intersection(HybridPointsToSet set1, HybridPointsToSet set2, PAG pag)
    {
        HybridPointsToSet ret = (HybridPointsToSet)getFactory().newSet(Scene.v().getObjectType(), pag);
        BitVector s1Bits = set1.bits;
        BitVector s2Bits = set2.bits;
        if(s1Bits == null || s2Bits == null)
        {
            if(s1Bits != null)
                set2.forall(new P2SetVisitor(set1, ret) {

                    public void visit(Node n)
                    {
                        if(set1.contains(n))
                            ret.add(n);
                    }

                    final HybridPointsToSet val$set1;
                    final HybridPointsToSet val$ret;

            
            {
                set1 = hybridpointstoset;
                ret = hybridpointstoset1;
                super();
            }
                }
);
            else
                set1.forall(new P2SetVisitor(set2, ret) {

                    public void visit(Node n)
                    {
                        if(set2.contains(n))
                            ret.add(n);
                    }

                    final HybridPointsToSet val$set2;
                    final HybridPointsToSet val$ret;

            
            {
                set2 = hybridpointstoset;
                ret = hybridpointstoset1;
                super();
            }
                }
);
        } else
        {
            ret.bits = BitVector.and(s1Bits, s2Bits);
            ret.empty = false;
        }
        return ret;
    }

    private static P2SetFactory HYBRID_PTS_FACTORY = new P2SetFactory() {

        public final HybridPointsToSet newSet(Type type, PAG pag)
        {
            return new HybridPointsToSet(type, pag);
        }

        public volatile PointsToSetInternal newSet(Type type, PAG pag1)
        {
            return newSet(type, pag1);
        }

    }
;
    protected Node nodes[];
    protected BitVector bits;
    protected PAG pag;
    protected boolean empty;

}
