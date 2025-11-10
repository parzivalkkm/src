// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MergeChecker.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.FastHierarchy;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.util.*;

public class MergeChecker
{

    public MergeChecker(PAG pag)
    {
        fieldToBase = new HashMultiMap();
        this.pag = pag;
    }

    public void check()
    {
        Object object;
        for(Iterator iterator = pag.allocSources().iterator(); iterator.hasNext(); handleAllocNode((AllocNode)object))
            object = iterator.next();

        Object object;
        for(Iterator iterator1 = pag.simpleSources().iterator(); iterator1.hasNext(); handleSimples((VarNode)object))
            object = iterator1.next();

        Object object;
        for(Iterator iterator2 = pag.loadSources().iterator(); iterator2.hasNext(); handleLoads((FieldRefNode)object))
            object = iterator2.next();

        Object object;
        for(Iterator iterator3 = pag.storeSources().iterator(); iterator3.hasNext(); handleStores((VarNode)object))
            object = iterator3.next();

        FieldRefNode fr;
        for(Iterator iterator4 = pag.loadSources().iterator(); iterator4.hasNext(); fieldToBase.put(fr.getField(), fr.getBase()))
        {
            Object object = iterator4.next();
            fr = (FieldRefNode)object;
        }

        FieldRefNode fr;
        for(Iterator iterator5 = pag.storeInvSources().iterator(); iterator5.hasNext(); fieldToBase.put(fr.getField(), fr.getBase()))
        {
            Object object = iterator5.next();
            fr = (FieldRefNode)object;
        }

        for(Iterator iterator6 = pag.getVarNodeNumberer().iterator(); iterator6.hasNext();)
        {
            VarNode src = (VarNode)iterator6.next();
            Iterator iterator7 = src.getAllFieldRefs().iterator();
            while(iterator7.hasNext()) 
            {
                FieldRefNode fr = (FieldRefNode)iterator7.next();
                Iterator iterator8 = fieldToBase.get(fr.getField()).iterator();
                while(iterator8.hasNext()) 
                {
                    VarNode dst = (VarNode)iterator8.next();
                    if(src.getP2Set().hasNonEmptyIntersection(dst.getP2Set()))
                    {
                        FieldRefNode fr2 = dst.dot(fr.getField());
                        if(fr2.getReplacement() != fr.getReplacement())
                            logger.debug((new StringBuilder()).append("Check failure: ").append(fr).append(" should be merged with ").append(fr2).toString());
                    }
                }
            }
        }

    }

    protected void checkAll(final Node container, PointsToSetInternal nodes, final Node upstream)
    {
        nodes.forall(new P2SetVisitor() {

            public final void visit(Node n)
            {
                checkNode(container, n, upstream);
            }

            final Node val$container;
            final Node val$upstream;
            final MergeChecker this$0;

            
            {
                this.this$0 = MergeChecker.this;
                container = node;
                upstream = node1;
                super();
            }
        }
);
    }

    protected void checkNode(Node container, Node n, Node upstream)
    {
        if(container.getReplacement() != container)
            throw new RuntimeException((new StringBuilder()).append("container ").append(container).append(" is illegal").toString());
        if(upstream.getReplacement() != upstream)
            throw new RuntimeException((new StringBuilder()).append("upstream ").append(upstream).append(" is illegal").toString());
        PointsToSetInternal p2set = container.getP2Set();
        FastHierarchy fh = pag.getTypeManager().getFastHierarchy();
        if(!p2set.contains(n) && (fh == null || container.getType() == null || fh.canStoreType(n.getType(), container.getType())))
            logger.debug((new StringBuilder()).append("Check failure: ").append(container).append(" does not have ").append(n).append("; upstream is ").append(upstream).toString());
    }

    protected void handleAllocNode(AllocNode src)
    {
        Node targets[] = pag.allocLookup(src);
        Node anode[] = targets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            checkNode(element, src, src);
        }

    }

    protected void handleSimples(VarNode src)
    {
        PointsToSetInternal srcSet = src.getP2Set();
        if(srcSet.isEmpty())
            return;
        Node simpleTargets[] = pag.simpleLookup(src);
        Node anode[] = simpleTargets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            checkAll(element, srcSet, src);
        }

    }

    protected void handleStores(VarNode src)
    {
        PointsToSetInternal srcSet = src.getP2Set();
        if(srcSet.isEmpty())
            return;
        Node storeTargets[] = pag.storeLookup(src);
        Node anode[] = storeTargets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            FieldRefNode fr = (FieldRefNode)element;
            checkAll(fr, srcSet, src);
        }

    }

    protected void handleLoads(FieldRefNode src)
    {
        Node loadTargets[] = pag.loadLookup(src);
        PointsToSetInternal set = src.getP2Set();
        if(set.isEmpty())
            return;
        Node anode[] = loadTargets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            VarNode target = (VarNode)element;
            checkAll(target, set, src);
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/MergeChecker);
    protected PAG pag;
    protected MultiMap fieldToBase;

}
