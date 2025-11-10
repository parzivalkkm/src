// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropCycle.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.options.SparkOptions;
import soot.util.ArrayNumberer;
import soot.util.LargeNumberedMap;

// Referenced classes of package soot.jimple.spark.solver:
//            Propagator, OnFlyCallGraph

public class PropCycle extends Propagator
{

    public PropCycle(PAG pag)
    {
        this.pag = pag;
        varNodeToIteration = new LargeNumberedMap(pag.getVarNodeNumberer());
    }

    public void propagate()
    {
        ofcg = pag.getOnFlyCallGraph();
        boolean verbose = pag.getOpts().verbose();
        Collection bases = new HashSet();
        FieldRefNode frn;
        for(Iterator iterator = pag.getFieldRefNodeNumberer().iterator(); iterator.hasNext(); bases.add(frn.getBase()))
            frn = (FieldRefNode)iterator.next();

        bases = new ArrayList(bases);
        int iteration = 0;
        boolean finalIter = false;
        boolean changed;
        do
        {
            changed = false;
            iteration++;
            currentIteration = new Integer(iteration);
            if(verbose)
                logger.debug((new StringBuilder()).append("Iteration: ").append(iteration).toString());
            for(Iterator iterator1 = bases.iterator(); iterator1.hasNext();)
            {
                VarNode v = (VarNode)iterator1.next();
                changed = computeP2Set((VarNode)v.getReplacement(), new ArrayList()) | changed;
            }

            if(ofcg != null)
                throw new RuntimeException("NYI");
            if(verbose)
                logger.debug("Processing stores");
            for(Iterator iterator2 = pag.storeSources().iterator(); iterator2.hasNext();)
            {
                Object object = iterator2.next();
                final VarNode src = (VarNode)object;
                Node targets[] = pag.storeLookup(src);
                Node anode[] = targets;
                int i = anode.length;
                int j = 0;
                while(j < i) 
                {
                    Node element0 = anode[j];
                    final FieldRefNode target = (FieldRefNode)element0;
                    changed = target.getBase().makeP2Set().forall(new P2SetVisitor() {

                        public final void visit(Node n)
                        {
                            AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, target.getField());
                            nDotF.makeP2Set().addAll(src.getP2Set(), null);
                        }

                        final FieldRefNode val$target;
                        final VarNode val$src;
                        final PropCycle this$0;

            
            {
                this.this$0 = PropCycle.this;
                target = fieldrefnode;
                src = varnode;
                super();
            }
                    }
) | changed;
                    j++;
                }
            }

            if(!changed && !finalIter)
            {
                finalIter = true;
                if(verbose)
                    logger.debug("Doing full graph");
                bases = new ArrayList(pag.getVarNodeNumberer().size());
                VarNode v;
                for(Iterator iterator3 = pag.getVarNodeNumberer().iterator(); iterator3.hasNext(); bases.add(v))
                    v = (VarNode)iterator3.next();

                changed = true;
            }
        } while(changed);
    }

    private boolean computeP2Set(final VarNode v, ArrayList path)
    {
        boolean ret = false;
        if(path.contains(v))
            return false;
        Integer vnIteration = (Integer)varNodeToIteration.get(v);
        if(currentIteration != null && vnIteration != null && currentIteration.intValue() == vnIteration.intValue())
            return false;
        varNodeToIteration.put(v, currentIteration);
        path.add(v);
        Node srcs[];
        if(v.getP2Set().isEmpty())
        {
            srcs = pag.allocInvLookup(v);
            Node anode[] = srcs;
            int i = anode.length;
            for(int k = 0; k < i; k++)
            {
                Node element = anode[k];
                ret = v.makeP2Set().add(element) | ret;
            }

        }
        srcs = pag.simpleInvLookup(v);
        Node anode1[] = srcs;
        int j = anode1.length;
        for(int l = 0; l < j; l++)
        {
            Node element = anode1[l];
            VarNode src = (VarNode)element;
            ret = computeP2Set(src, path) | ret;
            ret = v.makeP2Set().addAll(src.getP2Set(), null) | ret;
        }

        srcs = pag.loadInvLookup(v);
        anode1 = srcs;
        j = anode1.length;
        for(int i1 = 0; i1 < j; i1++)
        {
            Node element = anode1[i1];
            final FieldRefNode src = (FieldRefNode)element;
            ret = src.getBase().getP2Set().forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    AllocNode an = (AllocNode)n;
                    AllocDotField adf = pag.makeAllocDotField(an, src.getField());
                    returnValue = v.makeP2Set().addAll(adf.getP2Set(), null) | returnValue;
                }

                final FieldRefNode val$src;
                final VarNode val$v;
                final PropCycle this$0;

            
            {
                this.this$0 = PropCycle.this;
                src = fieldrefnode;
                v = varnode;
                super();
            }
            }
) | ret;
        }

        path.remove(path.size() - 1);
        return ret;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/PropCycle);
    private PAG pag;
    private OnFlyCallGraph ofcg;
    private Integer currentIteration;
    private final LargeNumberedMap varNodeToIteration;


}
