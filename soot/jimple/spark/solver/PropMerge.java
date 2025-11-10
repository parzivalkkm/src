// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropMerge.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.options.SparkOptions;

// Referenced classes of package soot.jimple.spark.solver:
//            Propagator, TopoSorter

public class PropMerge extends Propagator
{

    public PropMerge(PAG pag)
    {
        this.pag = pag;
    }

    public void propagate()
    {
        (new TopoSorter(pag, false)).sort();
        Object object;
        for(Iterator iterator = pag.allocSources().iterator(); iterator.hasNext(); handleAllocNode((AllocNode)object))
            object = iterator.next();

        boolean verbose = pag.getOpts().verbose();
        do
        {
            if(verbose)
                logger.debug((new StringBuilder()).append("Worklist has ").append(varNodeWorkList.size()).append(" nodes.").toString());
            int iter = 0;
            do
            {
                if(varNodeWorkList.isEmpty())
                    break;
                VarNode src = (VarNode)varNodeWorkList.iterator().next();
                varNodeWorkList.remove(src);
                handleVarNode(src);
                if(verbose && ++iter >= 1000)
                {
                    iter = 0;
                    logger.debug((new StringBuilder()).append("Worklist has ").append(varNodeWorkList.size()).append(" nodes.").toString());
                }
            } while(true);
            if(verbose)
                logger.debug("Now handling field references");
            for(Iterator iterator1 = pag.storeSources().iterator(); iterator1.hasNext();)
            {
                Object object = iterator1.next();
                VarNode src = (VarNode)object;
                Node storeTargets[] = pag.storeLookup(src);
                Node anode[] = storeTargets;
                int i = anode.length;
                int k = 0;
                while(k < i) 
                {
                    Node element0 = anode[k];
                    FieldRefNode fr = (FieldRefNode)element0;
                    fr.makeP2Set().addAll(src.getP2Set(), null);
                    k++;
                }
            }

            for(Iterator iterator2 = pag.loadSources().iterator(); iterator2.hasNext();)
            {
                Object object = iterator2.next();
                FieldRefNode src = (FieldRefNode)object;
                if(src != src.getReplacement())
                    throw new RuntimeException("shouldn't happen");
                Node targets[] = pag.loadLookup(src);
                Node anode1[] = targets;
                int j = anode1.length;
                int l = 0;
                while(l < j) 
                {
                    Node element0 = anode1[l];
                    VarNode target = (VarNode)element0;
                    if(target.makeP2Set().addAll(src.getP2Set(), null))
                        varNodeWorkList.add(target);
                    l++;
                }
            }

        } while(!varNodeWorkList.isEmpty());
    }

    protected boolean handleAllocNode(AllocNode src)
    {
        boolean ret = false;
        Node targets[] = pag.allocLookup(src);
        Node anode[] = targets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            if(element.makeP2Set().add(src))
            {
                varNodeWorkList.add(element);
                ret = true;
            }
        }

        return ret;
    }

    protected boolean handleVarNode(VarNode src)
    {
        boolean ret = false;
        if(src.getReplacement() != src)
            return ret;
        PointsToSetInternal newP2Set = src.getP2Set();
        if(newP2Set.isEmpty())
            return false;
        Node simpleTargets[] = pag.simpleLookup(src);
        Node storeTargets[] = simpleTargets;
        int i = storeTargets.length;
        for(int j = 0; j < i; j++)
        {
            Node element = storeTargets[j];
            if(element.makeP2Set().addAll(newP2Set, null))
            {
                varNodeWorkList.add(element);
                ret = true;
            }
        }

        storeTargets = pag.storeLookup(src);
        Node anode[] = storeTargets;
        int k = anode.length;
        for(int l = 0; l < k; l++)
        {
            Node element = anode[l];
            FieldRefNode fr = (FieldRefNode)element;
            if(fr.makeP2Set().addAll(newP2Set, null))
                ret = true;
        }

        for(Iterator iterator = src.getAllFieldRefs().iterator(); iterator.hasNext();)
        {
            final FieldRefNode fr = (FieldRefNode)iterator.next();
            final SparkField field = fr.getField();
            ret = newP2Set.forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, field);
                    Node nDotFNode = nDotF.getReplacement();
                    if(nDotFNode != fr)
                    {
                        fr.mergeWith(nDotFNode);
                        returnValue = true;
                    }
                }

                final SparkField val$field;
                final FieldRefNode val$fr;
                final PropMerge this$0;

            
            {
                this.this$0 = PropMerge.this;
                field = sparkfield;
                fr = fieldrefnode;
                super();
            }
            }
) | ret;
        }

        return ret;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/PropMerge);
    protected final Set varNodeWorkList = new TreeSet();
    protected PAG pag;

}
