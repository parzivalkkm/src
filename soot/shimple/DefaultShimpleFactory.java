// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultShimpleFactory.java

package soot.shimple;

import soot.Body;
import soot.jimple.toolkits.scalar.UnreachableCodeEliminator;
import soot.shimple.toolkits.graph.GlobalValueNumberer;
import soot.shimple.toolkits.graph.SimpleGlobalValueNumberer;
import soot.toolkits.graph.*;

// Referenced classes of package soot.shimple:
//            ShimpleFactory

public class DefaultShimpleFactory
    implements ShimpleFactory
{

    public DefaultShimpleFactory(Body body)
    {
        this.body = body;
    }

    public void clearCache()
    {
        ug = null;
        bg = null;
        dFinder = null;
        dTree = null;
        dFrontier = null;
        gvn = null;
        rbg = null;
        rdFinder = null;
        rdTree = null;
        rdFrontier = null;
    }

    public Body getBody()
    {
        Body body = this.body;
        if(body == null)
            throw new RuntimeException("Assertion failed: Call setBody() first.");
        else
            return body;
    }

    public ReversibleGraph getReverseBlockGraph()
    {
        ReversibleGraph rbg = this.rbg;
        if(rbg == null)
        {
            rbg = new HashReversibleGraph(getBlockGraph());
            rbg.reverse();
            this.rbg = rbg;
        }
        return rbg;
    }

    public DominatorsFinder getReverseDominatorsFinder()
    {
        DominatorsFinder rdFinder = this.rdFinder;
        if(rdFinder == null)
        {
            rdFinder = new SimpleDominatorsFinder(getReverseBlockGraph());
            this.rdFinder = rdFinder;
        }
        return rdFinder;
    }

    public DominatorTree getReverseDominatorTree()
    {
        DominatorTree rdTree = this.rdTree;
        if(rdTree == null)
        {
            rdTree = new DominatorTree(getReverseDominatorsFinder());
            this.rdTree = rdTree;
        }
        return rdTree;
    }

    public DominanceFrontier getReverseDominanceFrontier()
    {
        DominanceFrontier rdFrontier = this.rdFrontier;
        if(rdFrontier == null)
        {
            rdFrontier = new CytronDominanceFrontier(getReverseDominatorTree());
            this.rdFrontier = rdFrontier;
        }
        return rdFrontier;
    }

    public BlockGraph getBlockGraph()
    {
        BlockGraph bg = this.bg;
        if(bg == null)
        {
            bg = new ExceptionalBlockGraph((ExceptionalUnitGraph)getUnitGraph());
            BlockGraphConverter.addStartStopNodesTo(bg);
            this.bg = bg;
        }
        return bg;
    }

    public UnitGraph getUnitGraph()
    {
        UnitGraph ug = this.ug;
        if(ug == null)
        {
            Body body = getBody();
            UnreachableCodeEliminator.v().transform(body);
            ug = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body);
            this.ug = ug;
        }
        return ug;
    }

    public DominatorsFinder getDominatorsFinder()
    {
        DominatorsFinder dFinder = this.dFinder;
        if(dFinder == null)
        {
            dFinder = new SimpleDominatorsFinder(getBlockGraph());
            this.dFinder = dFinder;
        }
        return dFinder;
    }

    public DominatorTree getDominatorTree()
    {
        DominatorTree dTree = this.dTree;
        if(dTree == null)
        {
            dTree = new DominatorTree(getDominatorsFinder());
            this.dTree = dTree;
        }
        return dTree;
    }

    public DominanceFrontier getDominanceFrontier()
    {
        DominanceFrontier dFrontier = this.dFrontier;
        if(dFrontier == null)
        {
            dFrontier = new CytronDominanceFrontier(getDominatorTree());
            this.dFrontier = dFrontier;
        }
        return dFrontier;
    }

    public GlobalValueNumberer getGlobalValueNumberer()
    {
        GlobalValueNumberer gvn = this.gvn;
        if(gvn == null)
        {
            gvn = new SimpleGlobalValueNumberer(getBlockGraph());
            this.gvn = gvn;
        }
        return gvn;
    }

    protected final Body body;
    protected UnitGraph ug;
    protected BlockGraph bg;
    protected DominatorsFinder dFinder;
    protected DominatorTree dTree;
    protected DominanceFrontier dFrontier;
    protected GlobalValueNumberer gvn;
    protected ReversibleGraph rbg;
    protected DominatorsFinder rdFinder;
    protected DominatorTree rdTree;
    protected DominanceFrontier rdFrontier;
}
