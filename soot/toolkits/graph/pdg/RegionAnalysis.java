// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegionAnalysis.java

package soot.toolkits.graph.pdg;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.*;

// Referenced classes of package soot.toolkits.graph.pdg:
//            EnhancedUnitGraph, EnhancedBlockGraph, MHGDominatorTree, Region

public class RegionAnalysis
{

    public RegionAnalysis(UnitGraph cfg, SootMethod m, SootClass c)
    {
        m_class = null;
        m_method = null;
        m_regions = new Hashtable();
        m_regionsList = null;
        m_regCount = 0;
        m_topLevelRegion = null;
        m_block2region = null;
        m_methodBody = cfg.getBody();
        m_cfg = cfg;
        m_method = m;
        m_class = c;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[RegionAnalysis]~~~~~~~~~~~~~~~ Begin Region Analsis for method: ").append(m.getName()).append(" ~~~~~~~~~~~~~~~~~~~~").toString());
        findWeakRegions();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[RegionAnalysis]~~~~~~~~~~~~~~~ End:").append(m.getName()).append(" ~~~~~~~~~~~~~~~~~~~~").toString());
    }

    private void findWeakRegions()
    {
        if(m_cfg instanceof ExceptionalUnitGraph)
            m_blockCFG = new ExceptionalBlockGraph((ExceptionalUnitGraph)m_cfg);
        else
        if(m_cfg instanceof EnhancedUnitGraph)
            m_blockCFG = new EnhancedBlockGraph((EnhancedUnitGraph)m_cfg);
        else
        if(m_cfg instanceof BriefUnitGraph)
            m_blockCFG = new BriefBlockGraph((BriefUnitGraph)m_cfg);
        else
            throw new RuntimeException("Unsupported CFG passed into the RegionAnalyis constructor!");
        m_dom = new MHGDominatorTree(new MHGDominatorsFinder(m_blockCFG));
        try
        {
            m_pdom = new MHGDominatorTree(new MHGPostDominatorsFinder(m_blockCFG));
            if(Options.v().verbose())
                logger.debug("[RegionAnalysis] PostDominator tree: ");
            m_regCount = -1;
            if(m_blockCFG.getHeads().size() == 1)
            {
                m_regCount++;
                m_regions.put(Integer.valueOf(m_regCount), createRegion(m_regCount));
                weakRegionDFS2((Block)m_blockCFG.getHeads().get(0), m_regCount);
            } else
            if(m_blockCFG.getTails().size() == 1)
            {
                m_regCount++;
                m_regions.put(Integer.valueOf(m_regCount), createRegion(m_regCount));
                weakRegionDFS((Block)m_blockCFG.getTails().get(0), m_regCount);
            } else
            {
                if(Options.v().verbose())
                    logger.warn("RegionAnalysis: the CFG is multi-headed and tailed, so, the results of this analysis might not be reliable!");
                for(int i = 0; i < m_blockCFG.getTails().size(); i++)
                {
                    m_regCount++;
                    m_regions.put(Integer.valueOf(m_regCount), createRegion(m_regCount));
                    weakRegionDFS((Block)m_blockCFG.getTails().get(i), m_regCount);
                }

            }
        }
        catch(RuntimeException e)
        {
            logger.debug((new StringBuilder()).append("[RegionAnalysis] Exception in findWeakRegions: ").append(e).toString());
        }
    }

    private void weakRegionDFS(Block v, int r)
    {
        try
        {
            ((Region)m_regions.get(Integer.valueOf(r))).add(v);
            DominatorNode parentOfV = m_dom.getParentOf(m_dom.getDode(v));
            Block u2 = parentOfV != null ? (Block)parentOfV.getGode() : null;
            List children = m_pdom.getChildrenOf(m_pdom.getDode(v));
            for(int i = 0; i < children.size(); i++)
            {
                DominatorNode w = (DominatorNode)children.get(i);
                Block u1 = (Block)w.getGode();
                if(u2 != null && u1.equals(u2))
                {
                    weakRegionDFS((Block)w.getGode(), r);
                } else
                {
                    m_regCount++;
                    m_regions.put(Integer.valueOf(m_regCount), createRegion(m_regCount));
                    weakRegionDFS((Block)w.getGode(), m_regCount);
                }
            }

        }
        catch(RuntimeException e)
        {
            logger.debug("[RegionAnalysis] Exception in weakRegionDFS: ", e);
            logger.debug((new StringBuilder()).append("v is  ").append(v.toShortString()).append(" in region ").append(r).toString());
            G.v().out.flush();
        }
    }

    private void weakRegionDFS2(Block v, int r)
    {
        ((Region)m_regions.get(Integer.valueOf(r))).add2Back(v);
        DominatorNode parentOfV = m_pdom.getParentOf(m_pdom.getDode(v));
        Block u2 = parentOfV != null ? (Block)parentOfV.getGode() : null;
        List children = m_dom.getChildrenOf(m_dom.getDode(v));
        for(int i = 0; i < children.size(); i++)
        {
            DominatorNode w = (DominatorNode)children.get(i);
            Block u1 = (Block)w.getGode();
            if(u2 != null && u1.equals(u2))
            {
                weakRegionDFS2((Block)w.getGode(), r);
            } else
            {
                m_regCount++;
                m_regions.put(Integer.valueOf(m_regCount), createRegion(m_regCount));
                weakRegionDFS2((Block)w.getGode(), m_regCount);
            }
        }

    }

    public List getRegions()
    {
        if(m_regionsList == null)
            m_regionsList = new ArrayList(m_regions.values());
        return m_regionsList;
    }

    public Hashtable getUnit2RegionMap()
    {
        Hashtable unit2region = new Hashtable();
        List regions = getRegions();
        for(Iterator itr = regions.iterator(); itr.hasNext();)
        {
            Region r = (Region)itr.next();
            List units = r.getUnits();
            Iterator itr1 = units.iterator();
            while(itr1.hasNext()) 
            {
                Unit u = (Unit)itr1.next();
                unit2region.put(u, r);
            }
        }

        return unit2region;
    }

    public Hashtable getBlock2RegionMap()
    {
        if(m_block2region == null)
        {
            m_block2region = new Hashtable();
            List regions = getRegions();
            for(Iterator itr = regions.iterator(); itr.hasNext();)
            {
                Region r = (Region)itr.next();
                List blocks = r.getBlocks();
                Iterator itr1 = blocks.iterator();
                while(itr1.hasNext()) 
                {
                    Block u = (Block)itr1.next();
                    m_block2region.put(u, r);
                }
            }

        }
        return m_block2region;
    }

    public BlockGraph getBlockCFG()
    {
        return m_blockCFG;
    }

    public DominatorTree getPostDominatorTree()
    {
        return m_pdom;
    }

    public DominatorTree getDominatorTree()
    {
        return m_dom;
    }

    public void reset()
    {
        m_regions.clear();
        m_regionsList.clear();
        m_regionsList = null;
        m_block2region.clear();
        m_block2region = null;
        m_regCount = 0;
    }

    protected Region createRegion(int id)
    {
        Region region = new Region(id, m_method, m_class, m_cfg);
        if(id == 0)
            m_topLevelRegion = region;
        return region;
    }

    public Region getTopLevelRegion()
    {
        return m_topLevelRegion;
    }

    public static String CFGtoString(DirectedGraph cfg, boolean blockDetail)
    {
        String s = "";
        s = (new StringBuilder()).append(s).append("Headers: ").append(cfg.getHeads().size()).append(" ").append(cfg.getHeads()).toString();
        for(Iterator iterator = cfg.iterator(); iterator.hasNext();)
        {
            Block node = (Block)iterator.next();
            s = (new StringBuilder()).append(s).append("Node = ").append(node.toShortString()).append("\n").toString();
            s = (new StringBuilder()).append(s).append("Preds:\n").toString();
            for(Iterator predsIt = cfg.getPredsOf(node).iterator(); predsIt.hasNext();)
            {
                s = (new StringBuilder()).append(s).append("     ").toString();
                s = (new StringBuilder()).append(s).append(((Block)predsIt.next()).toShortString()).append("\n").toString();
            }

            s = (new StringBuilder()).append(s).append("Succs:\n").toString();
            Iterator succsIt = cfg.getSuccsOf(node).iterator();
            while(succsIt.hasNext()) 
            {
                s = (new StringBuilder()).append(s).append("     ").toString();
                s = (new StringBuilder()).append(s).append(((Block)succsIt.next()).toShortString()).append("\n").toString();
            }
        }

        if(blockDetail)
        {
            s = (new StringBuilder()).append(s).append("Blocks Detail:").toString();
            for(Iterator it = cfg.iterator(); it.hasNext();)
            {
                Block node = (Block)it.next();
                s = (new StringBuilder()).append(s).append(node).append("\n").toString();
            }

        }
        return s;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/pdg/RegionAnalysis);
    protected SootClass m_class;
    protected SootMethod m_method;
    protected Body m_methodBody;
    protected UnitGraph m_cfg;
    protected UnitGraph m_reverseCFG;
    protected BlockGraph m_blockCFG;
    protected BlockGraph m_reverseBlockCFG;
    protected Hashtable m_regions;
    protected List m_regionsList;
    private int m_regCount;
    private MHGDominatorTree m_dom;
    private MHGDominatorTree m_pdom;
    protected Region m_topLevelRegion;
    protected Hashtable m_block2region;

}
