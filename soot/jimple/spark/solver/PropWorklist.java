// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropWorklist.java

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
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.spark.solver:
//            Propagator, TopoSorter, OnFlyCallGraph

public class PropWorklist extends Propagator
{

    public PropWorklist(PAG pag)
    {
        this.pag = pag;
    }

    public void propagate()
    {
        ofcg = pag.getOnFlyCallGraph();
        (new TopoSorter(pag, false)).sort();
        AllocNode object;
        for(Iterator iterator = pag.allocSources().iterator(); iterator.hasNext(); handleAllocNode(object))
            object = (AllocNode)iterator.next();

        boolean verbose = pag.getOpts().verbose();
        do
        {
            if(verbose)
                logger.debug((new StringBuilder()).append("Worklist has ").append(varNodeWorkList.size()).append(" nodes.").toString());
            VarNode src;
            for(; !varNodeWorkList.isEmpty(); handleVarNode(src))
            {
                src = (VarNode)varNodeWorkList.iterator().next();
                varNodeWorkList.remove(src);
            }

            if(verbose)
                logger.debug("Now handling field references");
            for(Iterator iterator1 = pag.storeSources().iterator(); iterator1.hasNext();)
            {
                final VarNode src = (VarNode)iterator1.next();
                Node targets[] = pag.storeLookup(src);
                Node anode[] = targets;
                int i = anode.length;
                int j = 0;
                while(j < i) 
                {
                    Node element0 = anode[j];
                    final FieldRefNode target = (FieldRefNode)element0;
                    target.getBase().makeP2Set().forall(new P2SetVisitor() {

                        public final void visit(Node n)
                        {
                            AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, target.getField());
                            if(ofcg != null)
                                ofcg.updatedFieldRef(nDotF, src.getP2Set());
                            nDotF.makeP2Set().addAll(src.getP2Set(), null);
                        }

                        final FieldRefNode val$target;
                        final VarNode val$src;
                        final PropWorklist this$0;

            
            {
                this.this$0 = PropWorklist.this;
                target = fieldrefnode;
                src = varnode;
                super();
            }
                    }
);
                    j++;
                }
            }

            HashSet edgesToPropagate = new HashSet();
            FieldRefNode object;
            for(Iterator iterator2 = pag.loadSources().iterator(); iterator2.hasNext(); handleFieldRefNode(object, edgesToPropagate))
                object = (FieldRefNode)iterator2.next();

            Set nodesToFlush = Collections.newSetFromMap(new IdentityHashMap());
            PointsToSetInternal nDotF;
            for(Iterator iterator3 = edgesToPropagate.iterator(); iterator3.hasNext(); nodesToFlush.add(nDotF))
            {
                Object pair[] = (Object[])iterator3.next();
                nDotF = (PointsToSetInternal)pair[0];
                PointsToSetInternal newP2Set = nDotF.getNewSet();
                VarNode loadTarget = (VarNode)pair[1];
                if(loadTarget.makeP2Set().addAll(newP2Set, null))
                    varNodeWorkList.add(loadTarget);
            }

            PointsToSetInternal nDotF;
            for(Iterator iterator4 = nodesToFlush.iterator(); iterator4.hasNext(); nDotF.flushNew())
                nDotF = (PointsToSetInternal)iterator4.next();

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
                varNodeWorkList.add((VarNode)element);
                ret = true;
            }
        }

        return ret;
    }

    protected boolean handleVarNode(VarNode src)
    {
        boolean ret = false;
        boolean flush = true;
        if(src.getReplacement() != src)
            throw new RuntimeException((new StringBuilder()).append("Got bad node ").append(src).append(" with rep ").append(src.getReplacement()).toString());
        final PointsToSetInternal newP2Set = src.getP2Set().getNewSet();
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
                    VarNode edgeSrc = (VarNode)addedSrc.getReplacement();
                    if(addedTgt instanceof VarNode)
                    {
                        VarNode edgeTgt = (VarNode)addedTgt.getReplacement();
                        if(edgeTgt.makeP2Set().addAll(edgeSrc.getP2Set(), null))
                        {
                            varNodeWorkList.add(edgeTgt);
                            if(edgeTgt == src)
                                flush = false;
                        }
                    } else
                    if(addedTgt instanceof NewInstanceNode)
                    {
                        NewInstanceNode edgeTgt = (NewInstanceNode)addedTgt.getReplacement();
                        if(edgeTgt.makeP2Set().addAll(edgeSrc.getP2Set(), null))
                        {
                            Node anode1[] = pag.assignInstanceLookup(edgeTgt);
                            int i1 = anode1.length;
                            int j1 = 0;
                            while(j1 < i1) 
                            {
                                Node element = anode1[j1];
                                varNodeWorkList.add((VarNode)element);
                                if(element == src)
                                    flush = false;
                                j1++;
                            }
                        }
                    }
                } else
                if(addedSrc instanceof AllocNode)
                {
                    VarNode edgeTgt = (VarNode)addedTgt.getReplacement();
                    if(edgeTgt.makeP2Set().add(addedSrc))
                    {
                        varNodeWorkList.add(edgeTgt);
                        if(edgeTgt == src)
                            flush = false;
                    }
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
                                varNodeWorkList.add(edgeTgt);
                            }
                        }

                        final VarNode val$edgeTgt;
                        final NewInstanceNode val$edgeSrc;
                        final PropWorklist this$0;

            
            {
                this.this$0 = PropWorklist.this;
                edgeTgt = varnode;
                edgeSrc = newinstancenode;
                super();
            }
                    }
);
                    if(edgeTgt.makeP2Set().add(addedSrc) && edgeTgt == src)
                        flush = false;
                }
            } while(true);
        }
        Node simpleTargets[] = pag.simpleLookup(src);
        Node storeTargets[] = simpleTargets;
        int i = storeTargets.length;
        for(int j = 0; j < i; j++)
        {
            Node element = storeTargets[j];
            if(!element.makeP2Set().addAll(newP2Set, null))
                continue;
            varNodeWorkList.add((VarNode)element);
            if(element == src)
                flush = false;
            ret = true;
        }

        storeTargets = pag.storeLookup(src);
        Node anode[] = storeTargets;
        int k = anode.length;
        for(int l = 0; l < k; l++)
        {
            Node element = anode[l];
            FieldRefNode fr = (FieldRefNode)element;
            final SparkField f = fr.getField();
            ret = fr.getBase().getP2Set().forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, f);
                    if(nDotF.makeP2Set().addAll(newP2Set, null))
                        returnValue = true;
                }

                final SparkField val$f;
                final PointsToSetInternal val$newP2Set;
                final PropWorklist this$0;

            
            {
                this.this$0 = PropWorklist.this;
                f = sparkfield;
                newP2Set = pointstosetinternal;
                super();
            }
            }
) | ret;
        }

        final HashSet storesToPropagate = new HashSet();
        final HashSet loadsToPropagate = new HashSet();
        Iterator iterator = src.getAllFieldRefs().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            FieldRefNode fr = (FieldRefNode)iterator.next();
            final SparkField field = fr.getField();
            final Node storeSources[] = pag.storeInvLookup(fr);
            if(storeSources.length > 0)
                newP2Set.forall(new P2SetVisitor() {

                    public final void visit(Node n)
                    {
                        AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, field);
                        Node anode2[] = storeSources;
                        int k1 = anode2.length;
                        for(int l1 = 0; l1 < k1; l1++)
                        {
                            Node element = anode2[l1];
                            Node pair[] = {
                                element, nDotF.getReplacement()
                            };
                            storesToPropagate.add(pair);
                        }

                    }

                    final SparkField val$field;
                    final Node val$storeSources[];
                    final HashSet val$storesToPropagate;
                    final PropWorklist this$0;

            
            {
                this.this$0 = PropWorklist.this;
                field = sparkfield;
                storeSources = anode;
                storesToPropagate = hashset;
                super();
            }
                }
);
            final Node loadTargets[] = pag.loadLookup(fr);
            if(loadTargets.length > 0)
                newP2Set.forall(new P2SetVisitor() {

                    public final void visit(Node n)
                    {
                        AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, field);
                        if(nDotF != null)
                        {
                            Node anode2[] = loadTargets;
                            int k1 = anode2.length;
                            for(int l1 = 0; l1 < k1; l1++)
                            {
                                Node element = anode2[l1];
                                Node pair[] = {
                                    nDotF.getReplacement(), element
                                };
                                loadsToPropagate.add(pair);
                            }

                        }
                    }

                    final SparkField val$field;
                    final Node val$loadTargets[];
                    final HashSet val$loadsToPropagate;
                    final PropWorklist this$0;

            
            {
                this.this$0 = PropWorklist.this;
                field = sparkfield;
                loadTargets = anode;
                loadsToPropagate = hashset;
                super();
            }
                }
);
        } while(true);
        if(flush)
            src.getP2Set().flushNew();
        iterator = storesToPropagate.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Node p[] = (Node[])iterator.next();
            VarNode storeSource = (VarNode)p[0];
            AllocDotField nDotF = (AllocDotField)p[1];
            if(nDotF.makeP2Set().addAll(storeSource.getP2Set(), null))
                ret = true;
        } while(true);
        iterator = loadsToPropagate.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Node p[] = (Node[])iterator.next();
            AllocDotField nDotF = (AllocDotField)p[0];
            VarNode loadTarget = (VarNode)p[1];
            if(loadTarget.makeP2Set().addAll(nDotF.getP2Set(), null))
            {
                varNodeWorkList.add(loadTarget);
                ret = true;
            }
        } while(true);
        return ret;
    }

    protected final void handleFieldRefNode(FieldRefNode src, final HashSet edgesToPropagate)
    {
        final Node loadTargets[] = pag.loadLookup(src);
        if(loadTargets.length == 0)
        {
            return;
        } else
        {
            final SparkField field = src.getField();
            src.getBase().getP2Set().forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, field);
                    if(nDotF != null)
                    {
                        PointsToSetInternal p2Set = nDotF.getP2Set();
                        if(!p2Set.getNewSet().isEmpty())
                        {
                            Node anode[] = loadTargets;
                            int i = anode.length;
                            for(int j = 0; j < i; j++)
                            {
                                Node element = anode[j];
                                Object pair[] = {
                                    p2Set, element
                                };
                                edgesToPropagate.add(((Object) (pair)));
                            }

                        }
                    }
                }

                final SparkField val$field;
                final Node val$loadTargets[];
                final HashSet val$edgesToPropagate;
                final PropWorklist this$0;

            
            {
                this.this$0 = PropWorklist.this;
                field = sparkfield;
                loadTargets = anode;
                edgesToPropagate = hashset;
                super();
            }
            }
);
            return;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/PropWorklist);
    protected final Set varNodeWorkList = new TreeSet();
    protected PAG pag;
    protected OnFlyCallGraph ofcg;

}
