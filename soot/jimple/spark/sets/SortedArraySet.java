// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedArraySet.java

package soot.jimple.spark.sets;

import soot.Type;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.util.BitVector;

// Referenced classes of package soot.jimple.spark.sets:
//            PointsToSetInternal, P2SetVisitor, P2SetFactory

public final class SortedArraySet extends PointsToSetInternal
{

    public SortedArraySet(Type type, PAG pag)
    {
        super(type);
        nodes = null;
        size = 0;
        this.pag = null;
        this.pag = pag;
    }

    public final boolean isEmpty()
    {
        return size == 0;
    }

    public final boolean addAll(PointsToSetInternal other, PointsToSetInternal exclude)
    {
        boolean ret = false;
        BitVector typeMask = pag.getTypeManager().get(type);
        if(other instanceof SortedArraySet)
        {
            SortedArraySet o = (SortedArraySet)other;
            Node mya[] = nodes;
            Node oa[] = o.nodes;
            int osize = o.size;
            Node newa[] = new Node[size + osize];
            int myi = 0;
            int oi = 0;
            int newi = 0;
            do
            {
                while(myi < size) 
                    if(oi < osize)
                    {
                        int myhc = mya[myi].getNumber();
                        int ohc = oa[oi].getNumber();
                        if(myhc < ohc)
                            newa[newi++] = mya[myi++];
                        else
                        if(myhc > ohc)
                        {
                            if((type == null || typeMask == null || typeMask.get(ohc)) && (exclude == null || !exclude.contains(oa[oi])))
                            {
                                newa[newi++] = oa[oi];
                                ret = true;
                            }
                            oi++;
                        } else
                        {
                            newa[newi++] = mya[myi++];
                            oi++;
                        }
                    } else
                    {
                        newa[newi++] = mya[myi++];
                    }
                if(oi < osize)
                {
                    int ohc = oa[oi].getNumber();
                    if((type == null || typeMask == null || typeMask.get(ohc)) && (exclude == null || !exclude.contains(oa[oi])))
                    {
                        newa[newi++] = oa[oi];
                        ret = true;
                    }
                    oi++;
                } else
                {
                    nodes = newa;
                    size = newi;
                    return ret;
                }
            } while(true);
        } else
        {
            return super.addAll(other, exclude);
        }
    }

    public final boolean forall(P2SetVisitor v)
    {
        for(int i = 0; i < size; i++)
            v.visit(nodes[i]);

        return v.getReturnValue();
    }

    public final boolean add(Node n)
    {
        if(pag.getTypeManager().castNeverFails(n.getType(), type))
        {
            if(contains(n))
                return false;
            int left = 0;
            int right = size;
            int hc = n.getNumber();
            do
            {
                if(left >= right)
                    break;
                int mid = (left + right) / 2;
                int midhc = nodes[mid].getNumber();
                if(midhc < hc)
                {
                    left = mid + 1;
                    continue;
                }
                if(midhc <= hc)
                    break;
                right = mid;
            } while(true);
            if(nodes == null)
                nodes = new Node[size + 4];
            else
            if(size == nodes.length)
            {
                Node newNodes[] = new Node[size + 4];
                System.arraycopy(nodes, 0, newNodes, 0, nodes.length);
                nodes = newNodes;
            }
            System.arraycopy(nodes, left, nodes, left + 1, size - left);
            nodes[left] = n;
            size++;
            return true;
        } else
        {
            return false;
        }
    }

    public final boolean contains(Node n)
    {
        int left = 0;
        int right = size;
        int hc = n.getNumber();
        while(left < right) 
        {
            int mid = (left + right) / 2;
            int midhc = nodes[mid].getNumber();
            if(midhc < hc)
                left = mid + 1;
            else
            if(midhc > hc)
                right = mid;
            else
                return true;
        }
        return false;
    }

    public static final P2SetFactory getFactory()
    {
        return new P2SetFactory() {

            public final PointsToSetInternal newSet(Type type, PAG pag)
            {
                return new SortedArraySet(type, pag);
            }

        }
;
    }

    private Node nodes[];
    private int size;
    private PAG pag;
}
