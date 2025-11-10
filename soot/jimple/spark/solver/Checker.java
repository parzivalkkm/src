// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Checker.java

package soot.jimple.spark.solver;

import java.util.Iterator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.FastHierarchy;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;

public class Checker
{

    public Checker(PAG pag)
    {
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
            final Checker this$0;

            
            {
                this.this$0 = Checker.this;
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

    protected void handleStores(final VarNode src)
    {
        final PointsToSetInternal srcSet = src.getP2Set();
        if(srcSet.isEmpty())
            return;
        Node storeTargets[] = pag.storeLookup(src);
        Node anode[] = storeTargets;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            FieldRefNode fr = (FieldRefNode)element;
            final SparkField f = fr.getField();
            fr.getBase().getP2Set().forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    AllocDotField nDotF = pag.makeAllocDotField((AllocNode)n, f);
                    checkAll(nDotF, srcSet, src);
                }

                final SparkField val$f;
                final PointsToSetInternal val$srcSet;
                final VarNode val$src;
                final Checker this$0;

            
            {
                this.this$0 = Checker.this;
                f = sparkfield;
                srcSet = pointstosetinternal;
                src = varnode;
                super();
            }
            }
);
        }

    }

    protected void handleLoads(final FieldRefNode src)
    {
        final Node loadTargets[] = pag.loadLookup(src);
        final SparkField f = src.getField();
        src.getBase().getP2Set().forall(new P2SetVisitor() {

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
                    checkAll(target, set, src);
                }

            }

            final SparkField val$f;
            final Node val$loadTargets[];
            final FieldRefNode val$src;
            final Checker this$0;

            
            {
                this.this$0 = Checker.this;
                f = sparkfield;
                loadTargets = anode;
                src = fieldrefnode;
                super();
            }
        }
);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/Checker);
    protected PAG pag;

}
