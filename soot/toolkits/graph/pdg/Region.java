// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Region.java

package soot.toolkits.graph.pdg;

import java.util.*;
import soot.*;
import soot.toolkits.graph.Block;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.toolkits.graph.pdg:
//            IRegion

public class Region
    implements IRegion
{

    public Region(int id, SootMethod m, SootClass c, UnitGraph ug)
    {
        this(id, ((List) (new ArrayList())), m, c, ug);
    }

    public Region(int id, List blocks, SootMethod m, SootClass c, UnitGraph ug)
    {
        m_class = null;
        m_method = null;
        m_blocks = null;
        m_units = null;
        m_id = -1;
        m_unitGraph = null;
        m_parent = null;
        m_children = new ArrayList();
        m_blocks = blocks;
        m_id = id;
        m_method = m;
        m_class = c;
        m_unitGraph = ug;
        m_units = null;
    }

    public Object clone()
    {
        Region r = new Region(m_id, m_method, m_class, m_unitGraph);
        r.m_blocks = (List)((ArrayList)m_blocks).clone();
        return r;
    }

    public SootMethod getSootMethod()
    {
        return m_method;
    }

    public SootClass getSootClass()
    {
        return m_class;
    }

    public List getBlocks()
    {
        return m_blocks;
    }

    public UnitGraph getUnitGraph()
    {
        return m_unitGraph;
    }

    public List getUnits()
    {
        if(m_units == null)
        {
            m_units = new LinkedList();
            for(Iterator itr = m_blocks.iterator(); itr.hasNext();)
            {
                Block b = (Block)itr.next();
                Iterator itr1 = b.iterator();
                while(itr1.hasNext()) 
                {
                    Unit u = (Unit)itr1.next();
                    ((LinkedList)m_units).addLast(u);
                }
            }

        }
        return m_units;
    }

    public List getUnits(Unit from, Unit to)
    {
        return m_units.subList(m_units.indexOf(from), m_units.indexOf(to));
    }

    public Unit getLast()
    {
        if(m_units != null && m_units.size() > 0)
            return (Unit)((LinkedList)m_units).getLast();
        else
            return null;
    }

    public Unit getFirst()
    {
        if(m_units != null && m_units.size() > 0)
            return (Unit)((LinkedList)m_units).getFirst();
        else
            return null;
    }

    public void add(Block b)
    {
        m_blocks.add(0, b);
    }

    public void add2Back(Block b)
    {
        m_blocks.add(m_blocks.size(), b);
    }

    public void remove(Block b)
    {
        m_blocks.remove(b);
        m_units = null;
    }

    public int getID()
    {
        return m_id;
    }

    public boolean occursBefore(Unit u1, Unit u2)
    {
        int i = m_units.lastIndexOf(u1);
        int j = m_units.lastIndexOf(u2);
        if(i == -1 || j == -1)
            throw new RuntimeException("These units don't exist in the region!");
        else
            return i < j;
    }

    public void setParent(IRegion pr)
    {
        m_parent = pr;
    }

    public IRegion getParent()
    {
        return m_parent;
    }

    public void addChildRegion(IRegion chr)
    {
        if(!m_children.contains(chr))
            m_children.add(chr);
    }

    public List getChildRegions()
    {
        return m_children;
    }

    public String toString()
    {
        String str = new String();
        str = (new StringBuilder()).append(str).append("Begin-----------Region:  ").append(m_id).append("-------------\n").toString();
        List regionUnits = getUnits();
        for(Iterator itr = regionUnits.iterator(); itr.hasNext();)
        {
            Unit u = (Unit)itr.next();
            str = (new StringBuilder()).append(str).append(u).append("\n").toString();
        }

        str = (new StringBuilder()).append(str).append("End Region ").append(m_id).append(" -----------------------------\n").toString();
        return str;
    }

    private SootClass m_class;
    private SootMethod m_method;
    private List m_blocks;
    private List m_units;
    private int m_id;
    private UnitGraph m_unitGraph;
    private IRegion m_parent;
    private List m_children;
}
