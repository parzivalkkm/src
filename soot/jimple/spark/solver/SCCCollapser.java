// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SCCCollapser.java

package soot.jimple.spark.solver;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.options.SparkOptions;
import soot.util.ArrayNumberer;

// Referenced classes of package soot.jimple.spark.solver:
//            TopoSorter

public class SCCCollapser
{

    public void collapse()
    {
        boolean verbose = pag.getOpts().verbose();
        if(verbose)
            logger.debug((new StringBuilder()).append("Total VarNodes: ").append(pag.getVarNodeNumberer().size()).append(". Collapsing SCCs...").toString());
        (new TopoSorter(pag, ignoreTypes)).sort();
        TreeSet s = new TreeSet();
        VarNode v;
        for(Iterator iterator = pag.getVarNodeNumberer().iterator(); iterator.hasNext(); s.add(v))
            v = (VarNode)iterator.next();

        VarNode v;
        for(Iterator iterator1 = s.iterator(); iterator1.hasNext(); dfsVisit(v, v))
            v = (VarNode)iterator1.next();

        if(verbose)
            logger.debug((new StringBuilder()).append("").append(numCollapsed).append(" nodes were collapsed.").toString());
        visited = null;
    }

    public SCCCollapser(PAG pag, boolean ignoreTypes)
    {
        numCollapsed = 0;
        visited = new HashSet();
        this.pag = pag;
        this.ignoreTypes = ignoreTypes;
        typeManager = pag.getTypeManager();
    }

    protected final void dfsVisit(VarNode v, VarNode rootOfSCC)
    {
        if(visited.contains(v))
            return;
        visited.add(v);
        Node succs[] = pag.simpleInvLookup(v);
        Node anode[] = succs;
        int i = anode.length;
        for(int j = 0; j < i; j++)
        {
            Node element = anode[j];
            if(ignoreTypes || typeManager.castNeverFails(element.getType(), v.getType()))
                dfsVisit((VarNode)element, rootOfSCC);
        }

        if(v != rootOfSCC)
            if(!ignoreTypes)
            {
                if(typeManager.castNeverFails(v.getType(), rootOfSCC.getType()) && typeManager.castNeverFails(rootOfSCC.getType(), v.getType()))
                {
                    rootOfSCC.mergeWith(v);
                    numCollapsed++;
                }
            } else
            {
                if(typeManager.castNeverFails(v.getType(), rootOfSCC.getType()))
                    rootOfSCC.mergeWith(v);
                else
                if(typeManager.castNeverFails(rootOfSCC.getType(), v.getType()))
                {
                    v.mergeWith(rootOfSCC);
                } else
                {
                    rootOfSCC.getReplacement().setType(null);
                    PointsToSetInternal set = rootOfSCC.getP2Set();
                    if(set != null)
                        set.setType(null);
                    rootOfSCC.mergeWith(v);
                }
                numCollapsed++;
            }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/SCCCollapser);
    protected int numCollapsed;
    protected PAG pag;
    protected HashSet visited;
    protected boolean ignoreTypes;
    protected TypeManager typeManager;

}
