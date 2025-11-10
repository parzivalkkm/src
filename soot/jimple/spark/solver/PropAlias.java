// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropAlias.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.ClassConstant;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.*;
import soot.options.SparkOptions;
import soot.util.*;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.spark.solver:
//            Propagator, TopoSorter, OnFlyCallGraph

public class PropAlias extends Propagator
{

    public PropAlias(PAG pag)
    {
        fieldRefWorkList = new HashSet();
        outFieldRefWorkList = new HashSet();
        fieldToBase = new HashMultiMap();
        aliasEdges = new HashMultiMap();
        this.pag = pag;
        loadSets = new LargeNumberedMap(pag.getFieldRefNodeNumberer());
    }

    public void propagate()
    {
        ofcg = pag.getOnFlyCallGraph();
        (new TopoSorter(pag, false)).sort();
        FieldRefNode fr;
        for(Iterator iterator = pag.loadSources().iterator(); iterator.hasNext(); fieldToBase.put(fr.getField(), fr.getBase()))
        {
            Object object = iterator.next();
            fr = (FieldRefNode)object;
        }

        FieldRefNode fr;
        for(Iterator iterator1 = pag.storeInvSources().iterator(); iterator1.hasNext(); fieldToBase.put(fr.getField(), fr.getBase()))
        {
            Object object = iterator1.next();
            fr = (FieldRefNode)object;
        }

        Object object;
        for(Iterator iterator2 = pag.allocSources().iterator(); iterator2.hasNext(); handleAllocNode((AllocNode)object))
            object = iterator2.next();

        boolean verbose = pag.getOpts().verbose();
        do
        {
            if(verbose)
                logger.debug((new StringBuilder()).append("Worklist has ").append(varNodeWorkList.size()).append(" nodes.").toString());
            aliasWorkList = new HashSet();
            VarNode src;
            for(; !varNodeWorkList.isEmpty(); handleVarNode(src))
            {
                src = (VarNode)varNodeWorkList.iterator().next();
                varNodeWorkList.remove(src);
                aliasWorkList.add(src);
            }

            if(verbose)
                logger.debug("Now handling field references");
            for(Iterator iterator3 = aliasWorkList.iterator(); iterator3.hasNext();)
            {
                VarNode src = (VarNode)iterator3.next();
                Iterator iterator6 = src.getAllFieldRefs().iterator();
                while(iterator6.hasNext()) 
                {
                    FieldRefNode srcFr = (FieldRefNode)iterator6.next();
                    SparkField field = srcFr.getField();
                    Iterator iterator8 = fieldToBase.get(field).iterator();
                    while(iterator8.hasNext()) 
                    {
                        VarNode dst = (VarNode)iterator8.next();
                        if(src.getP2Set().hasNonEmptyIntersection(dst.getP2Set()))
                        {
                            FieldRefNode dstFr = dst.dot(field);
                            aliasEdges.put(srcFr, dstFr);
                            aliasEdges.put(dstFr, srcFr);
                            fieldRefWorkList.add(srcFr);
                            fieldRefWorkList.add(dstFr);
                            if(makeP2Set(dstFr).addAll(srcFr.getP2Set().getOldSet(), null))
                                outFieldRefWorkList.add(dstFr);
                            if(makeP2Set(srcFr).addAll(dstFr.getP2Set().getOldSet(), null))
                                outFieldRefWorkList.add(srcFr);
                        }
                    }
                }
            }

            FieldRefNode src;
label0:
            for(Iterator iterator4 = fieldRefWorkList.iterator(); iterator4.hasNext(); src.getP2Set().flushNew())
            {
                src = (FieldRefNode)iterator4.next();
                Iterator iterator7 = aliasEdges.get(src).iterator();
                do
                {
                    if(!iterator7.hasNext())
                        continue label0;
                    FieldRefNode dst = (FieldRefNode)iterator7.next();
                    if(makeP2Set(dst).addAll(src.getP2Set().getNewSet(), null))
                        outFieldRefWorkList.add(dst);
                } while(true);
            }

            fieldRefWorkList = new HashSet();
            Iterator iterator5 = outFieldRefWorkList.iterator();
            do
            {
                if(!iterator5.hasNext())
                    break;
                FieldRefNode src = (FieldRefNode)iterator5.next();
                PointsToSetInternal set = getP2Set(src).getNewSet();
                if(!set.isEmpty())
                {
                    Node targets[] = pag.loadLookup(src);
                    Node anode[] = targets;
                    int i = anode.length;
                    for(int j = 0; j < i; j++)
                    {
                        Node element0 = anode[j];
                        VarNode target = (VarNode)element0;
                        if(target.makeP2Set().addAll(set, null))
                            addToWorklist(target);
                    }

                    getP2Set(src).flushNew();
                }
            } while(true);
            outFieldRefWorkList = new HashSet();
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
                addToWorklist((VarNode)element);
                ret = true;
            }
        }

        return ret;
    }

    protected boolean handleVarNode(VarNode src)
    {
        boolean ret = false;
        if(src.getReplacement() != src)
            throw new RuntimeException((new StringBuilder()).append("Got bad node ").append(src).append(" with rep ").append(src.getReplacement()).toString());
        PointsToSetInternal newP2Set = src.getP2Set().getNewSet();
        if(newP2Set.isEmpty())
            return false;
        if(ofcg != null)
        {
            QueueReader addedEdges = pag.edgeReader();
            ofcg.updatedNode(src);
            ofcg.build();
            do
            {
                if(!addedEdges.hasNext())
                    break;
                Node addedSrc = (Node)addedEdges.next();
                Node addedTgt = (Node)addedEdges.next();
                ret = true;
                if(addedSrc instanceof VarNode)
                {
                    VarNode edgeSrc = (VarNode)addedSrc;
                    if(addedTgt instanceof VarNode)
                    {
                        VarNode edgeTgt = (VarNode)addedTgt;
                        if(edgeTgt.makeP2Set().addAll(edgeSrc.getP2Set(), null))
                            addToWorklist(edgeTgt);
                    } else
                    if(addedTgt instanceof NewInstanceNode)
                    {
                        NewInstanceNode edgeTgt = (NewInstanceNode)addedTgt.getReplacement();
                        if(edgeTgt.makeP2Set().addAll(edgeSrc.getP2Set(), null))
                        {
                            Node anode1[] = pag.assignInstanceLookup(edgeTgt);
                            int i1 = anode1.length;
                            for(int j1 = 0; j1 < i1; j1++)
                            {
                                Node element = anode1[j1];
                                addToWorklist((VarNode)element);
                            }

                        }
                    }
                } else
                if(addedSrc instanceof AllocNode)
                {
                    AllocNode edgeSrc = (AllocNode)addedSrc;
                    VarNode edgeTgt = (VarNode)addedTgt;
                    if(edgeTgt.makeP2Set().add(edgeSrc))
                        addToWorklist(edgeTgt);
                } else
                if((addedSrc instanceof NewInstanceNode) && (addedTgt instanceof VarNode))
                {
                    final NewInstanceNode edgeSrc = (NewInstanceNode)addedSrc.getReplacement();
                    final VarNode edgeTgt = (VarNode)addedTgt.getReplacement();
                    addedSrc.getP2Set().forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            if(n instanceof ClassConstantNode)
                            {
                                ClassConstantNode ccn = (ClassConstantNode)n;
                                Type ccnType = ccn.getClassConstant().toSootType();
                                SootClass targetClass = ((RefType)ccnType).getSootClass();
                                if(targetClass.resolvingLevel() == 0)
                                    Scene.v().forceResolve(targetClass.getName(), 2);
                                edgeTgt.makeP2Set().add(pag.makeAllocNode(edgeSrc.getValue(), ccnType, ccn.getMethod()));
                                addToWorklist(edgeTgt);
                            }
                        }

                        final VarNode val$edgeTgt;
                        final NewInstanceNode val$edgeSrc;
                        final PropAlias this$0;

            
            {
                this.this$0 = PropAlias.this;
                edgeTgt = varnode;
                edgeSrc = newinstancenode;
                super();
            }
                    }
);
                }
                FieldRefNode frn = null;
                if(addedSrc instanceof FieldRefNode)
                    frn = (FieldRefNode)addedSrc;
                if(addedTgt instanceof FieldRefNode)
                    frn = (FieldRefNode)addedTgt;
                if(frn != null)
                {
                    VarNode base = frn.getBase();
                    if(fieldToBase.put(frn.getField(), base))
                        aliasWorkList.add(base);
                }
            } while(true);
        }
        Node simpleTargets[] = pag.simpleLookup(src);
        Node storeTargets[] = simpleTargets;
        int i = storeTargets.length;
        for(int j = 0; j < i; j++)
        {
            Node element = storeTargets[j];
            if(element.makeP2Set().addAll(newP2Set, null))
            {
                addToWorklist((VarNode)element);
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
            {
                fieldRefWorkList.add(fr);
                ret = true;
            }
        }

        src.getP2Set().flushNew();
        return ret;
    }

    protected final PointsToSetInternal makeP2Set(FieldRefNode n)
    {
        PointsToSetInternal ret = (PointsToSetInternal)loadSets.get(n);
        if(ret == null)
        {
            ret = pag.getSetFactory().newSet(null, pag);
            loadSets.put(n, ret);
        }
        return ret;
    }

    protected final PointsToSetInternal getP2Set(FieldRefNode n)
    {
        PointsToSetInternal ret = (PointsToSetInternal)loadSets.get(n);
        if(ret == null)
            return EmptyPointsToSet.v();
        else
            return ret;
    }

    private boolean addToWorklist(VarNode n)
    {
        if(n.getReplacement() != n)
            throw new RuntimeException((new StringBuilder()).append("Adding bad node ").append(n).append(" with rep ").append(n.getReplacement()).toString());
        else
            return varNodeWorkList.add(n);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/PropAlias);
    protected final Set varNodeWorkList = new TreeSet();
    protected Set aliasWorkList;
    protected Set fieldRefWorkList;
    protected Set outFieldRefWorkList;
    protected PAG pag;
    protected MultiMap fieldToBase;
    protected MultiMap aliasEdges;
    protected LargeNumberedMap loadSets;
    protected OnFlyCallGraph ofcg;


}
