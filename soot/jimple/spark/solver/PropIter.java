// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropIter.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.ClassConstant;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.options.SparkOptions;
import soot.util.ArrayNumberer;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.spark.solver:
//            Propagator, TopoSorter, OnFlyCallGraph

public class PropIter extends Propagator
{

    public PropIter(PAG pag)
    {
        this.pag = pag;
    }

    public void propagate()
    {
        OnFlyCallGraph ofcg = pag.getOnFlyCallGraph();
        (new TopoSorter(pag, false)).sort();
        Object object;
        for(Iterator iterator = pag.allocSources().iterator(); iterator.hasNext(); handleAllocNode((AllocNode)object))
            object = iterator.next();

        int iteration = 1;
        boolean change;
        do
        {
            change = false;
            TreeSet simpleSources = new TreeSet(pag.simpleSources());
            if(pag.getOpts().verbose())
                logger.debug((new StringBuilder()).append("Iteration ").append(iteration++).toString());
            for(Iterator iterator1 = simpleSources.iterator(); iterator1.hasNext();)
            {
                VarNode object = (VarNode)iterator1.next();
                change = handleSimples(object) | change;
            }

            if(ofcg != null)
            {
                QueueReader addedEdges = pag.edgeReader();
                VarNode src;
                for(Iterator iterator5 = pag.getVarNodeNumberer().iterator(); iterator5.hasNext(); ofcg.updatedNode(src))
                    src = (VarNode)iterator5.next();

                ofcg.build();
                do
                {
                    if(!addedEdges.hasNext())
                        break;
                    Node addedSrc = (Node)addedEdges.next();
                    Node addedTgt = (Node)addedEdges.next();
                    change = true;
                    if(addedSrc instanceof VarNode)
                    {
                        PointsToSetInternal p2set = ((VarNode)addedSrc).getP2Set();
                        if(p2set != null)
                            p2set.unFlushNew();
                    } else
                    if(addedSrc instanceof AllocNode)
                        ((VarNode)addedTgt).makeP2Set().add(addedSrc);
                } while(true);
                if(change)
                    (new TopoSorter(pag, false)).sort();
            }
            for(Iterator iterator2 = pag.loadSources().iterator(); iterator2.hasNext();)
            {
                FieldRefNode object = (FieldRefNode)iterator2.next();
                change = handleLoads(object) | change;
            }

            for(Iterator iterator3 = pag.storeSources().iterator(); iterator3.hasNext();)
            {
                VarNode object = (VarNode)iterator3.next();
                change = handleStores(object) | change;
            }

            for(Iterator iterator4 = pag.assignInstanceSources().iterator(); iterator4.hasNext();)
            {
                NewInstanceNode object = (NewInstanceNode)iterator4.next();
                change = handleNewInstances(object) | change;
            }

        } while(change);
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
            ret = element.makeP2Set().add(src) | ret;
        }

        return ret;
    }

    protected boolean handleSimples(VarNode src)
    {
        boolean ret = false;
        PointsToSetInternal srcSet = src.getP2Set();
        if(srcSet.isEmpty())
            return false;
        Node simpleTargets[] = pag.simpleLookup(src);
        Node newInstances[] = simpleTargets;
        int i = newInstances.length;
        for(int j = 0; j < i; j++)
        {
            Node element = newInstances[j];
            ret = element.makeP2Set().addAll(srcSet, null) | ret;
        }

        newInstances = pag.newInstanceLookup(src);
        Node anode[] = newInstances;
        int k = anode.length;
        for(int l = 0; l < k; l++)
        {
            Node element = anode[l];
            ret = element.makeP2Set().addAll(srcSet, null) | ret;
        }

        return ret;
    }

    protected boolean handleStores(VarNode src)
    {
        boolean ret = false;
        final PointsToSetInternal srcSet = src.getP2Set();
        if(srcSet.isEmpty())
            return false;
        Node storeTargets[] = pag.storeLookup(src);
        Node anode[] = storeTargets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            FieldRefNode fr = (FieldRefNode)element;
            final SparkField f = fr.getField();
            ret = fr.getBase().getP2Set().forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, f);
                    if(nDotF.makeP2Set().addAll(srcSet, null))
                        returnValue = true;
                }

                final SparkField val$f;
                final PointsToSetInternal val$srcSet;
                final PropIter this$0;

            
            {
                this.this$0 = PropIter.this;
                f = sparkfield;
                srcSet = pointstosetinternal;
                super();
            }
            }
) | ret;
        }

        return ret;
    }

    protected boolean handleLoads(FieldRefNode src)
    {
        boolean ret = false;
        final Node loadTargets[] = pag.loadLookup(src);
        final SparkField f = src.getField();
        ret = src.getBase().getP2Set().forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                AllocDotField nDotF = ((AllocNode)n).dot(f);
                if(nDotF == null)
                    return;
                PointsToSetInternal set = nDotF.getP2Set();
                if(set.isEmpty())
                    return;
                Node anode[] = loadTargets;
                int i = anode.length;
                for(int j = 0; j < i; j++)
                {
                    Node element = anode[j];
                    VarNode target = (VarNode)element;
                    if(target.makeP2Set().addAll(set, null))
                        returnValue = true;
                }

            }

            final SparkField val$f;
            final Node val$loadTargets[];
            final PropIter this$0;

            
            {
                this.this$0 = PropIter.this;
                f = sparkfield;
                loadTargets = anode;
                super();
            }
        }
) | ret;
        return ret;
    }

    protected boolean handleNewInstances(final NewInstanceNode src)
    {
        boolean ret = false;
        Node newInstances[] = pag.assignInstanceLookup(src);
        Node anode[] = newInstances;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            final Node instance = anode[j];
            ret = src.getP2Set().forall(new P2SetVisitor() {

                public void visit(Node n)
                {
                    if(n instanceof ClassConstantNode)
                    {
                        ClassConstantNode ccn = (ClassConstantNode)n;
                        Type ccnType = ccn.getClassConstant().toSootType();
                        SootClass targetClass = ((RefType)ccnType).getSootClass();
                        if(targetClass.resolvingLevel() == 0)
                            Scene.v().forceResolve(targetClass.getName(), 2);
                        instance.makeP2Set().add(pag.makeAllocNode(src.getValue(), ccnType, ccn.getMethod()));
                    }
                }

                final Node val$instance;
                final NewInstanceNode val$src;
                final PropIter this$0;

            
            {
                this.this$0 = PropIter.this;
                instance = node;
                src = newinstancenode;
                super();
            }
            }
);
        }

        return ret;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/PropIter);
    protected PAG pag;

}
