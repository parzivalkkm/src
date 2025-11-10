// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PDGRegion.java

package soot.toolkits.graph.pdg;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.toolkits.graph.Block;
import soot.toolkits.graph.UnitGraph;

// Referenced classes of package soot.toolkits.graph.pdg:
//            IRegion, PDGNode, LoopedPDGNode

public class PDGRegion
    implements IRegion, Iterable
{
    class ChildPDGFlowIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(beginning && m_list.size() > 0)
                return true;
            else
                return m_current != null && m_current.getNext() != null;
        }

        public PDGNode next()
        {
label0:
            {
label1:
                {
                    if(!beginning)
                        break label0;
                    beginning = false;
                    for(m_current = (PDGNode)m_list.get(0); m_current.getPrev() != null; m_current = m_current.getPrev());
                    if(m_current.getType() == PDGNode.Type.CFGNODE || m_current.getAttrib() == PDGNode.Attribute.LOOPHEADER)
                        break label1;
                    Iterator depItr = m_list.iterator();
                    PDGNode dep;
                    do
                    {
                        if(!depItr.hasNext())
                            break label1;
                        dep = (PDGNode)depItr.next();
                    } while(dep.getType() != PDGNode.Type.CFGNODE && dep.getAttrib() != PDGNode.Attribute.LOOPHEADER);
                    for(m_current = dep; m_current.getPrev() != null; m_current = m_current.getPrev());
                }
                return m_current;
            }
            if(!hasNext())
            {
                throw new RuntimeException("No more nodes!");
            } else
            {
                m_current = m_current.getNext();
                return m_current;
            }
        }

        public void remove()
        {
        }

        public volatile Object next()
        {
            return next();
        }

        List m_list;
        PDGNode m_current;
        boolean beginning;
        final PDGRegion this$0;

        public ChildPDGFlowIterator(List list)
        {
            this.this$0 = PDGRegion.this;
            super();
            m_list = null;
            m_current = null;
            beginning = true;
            m_list = list;
        }
    }


    public PDGRegion(int id, SootMethod m, SootClass c, UnitGraph ug, PDGNode node)
    {
        this(id, ((List) (new ArrayList())), m, c, ug, node);
    }

    public PDGRegion(int id, List nodes, SootMethod m, SootClass c, UnitGraph ug, PDGNode node)
    {
        m_class = null;
        m_method = null;
        m_nodes = null;
        m_units = null;
        m_unit2pdgnode = null;
        m_id = -1;
        m_unitGraph = null;
        m_corrspondingPDGNode = null;
        m_parent = null;
        m_children = new ArrayList();
        m_nodes = nodes;
        m_id = id;
        m_method = m;
        m_class = c;
        m_unitGraph = ug;
        m_units = null;
        m_corrspondingPDGNode = node;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("New pdg region create: ").append(id).toString());
    }

    public PDGRegion(PDGNode node)
    {
        this(((IRegion)node.getNode()).getID(), ((List) (new ArrayList())), ((IRegion)node.getNode()).getSootMethod(), ((IRegion)node.getNode()).getSootClass(), ((IRegion)node.getNode()).getUnitGraph(), node);
    }

    public PDGNode getCorrespondingPDGNode()
    {
        return m_corrspondingPDGNode;
    }

    public Object clone()
    {
        PDGRegion r = new PDGRegion(m_id, m_method, m_class, m_unitGraph, m_corrspondingPDGNode);
        r.m_nodes = (List)((ArrayList)m_nodes).clone();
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

    public List getNodes()
    {
        return m_nodes;
    }

    public UnitGraph getUnitGraph()
    {
        return m_unitGraph;
    }

    public Iterator iterator()
    {
        return new ChildPDGFlowIterator(m_nodes);
    }

    public List getUnits()
    {
        if(m_units == null)
        {
            m_units = new LinkedList();
            m_unit2pdgnode = new LinkedHashMap();
            Iterator itr = iterator();
            do
            {
                if(!itr.hasNext())
                    break;
                PDGNode node = (PDGNode)itr.next();
                if(node.getType() == PDGNode.Type.REGION)
                {
                    if(node instanceof LoopedPDGNode)
                    {
                        LoopedPDGNode n = (LoopedPDGNode)node;
                        PDGNode header = n.getHeader();
                        Block headerBlock = (Block)header.getNode();
                        Iterator itr1 = headerBlock.iterator();
                        while(itr1.hasNext()) 
                        {
                            Unit u = (Unit)itr1.next();
                            ((LinkedList)m_units).addLast(u);
                            m_unit2pdgnode.put(u, header);
                        }
                    }
                } else
                if(node.getType() == PDGNode.Type.CFGNODE)
                {
                    Block b = (Block)node.getNode();
                    Iterator itr1 = b.iterator();
                    while(itr1.hasNext()) 
                    {
                        Unit u = (Unit)itr1.next();
                        ((LinkedList)m_units).addLast(u);
                        m_unit2pdgnode.put(u, node);
                    }
                } else
                {
                    throw new RuntimeException("Exception in PDGRegion.getUnits: PDGNode's type is undefined!");
                }
            } while(true);
        }
        return m_units;
    }

    public PDGNode unit2PDGNode(Unit u)
    {
        if(m_unit2pdgnode.containsKey(u))
            return (PDGNode)m_unit2pdgnode.get(u);
        else
            return null;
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

    public List getBlocks()
    {
        return new ArrayList();
    }

    public void addPDGNode(PDGNode node)
    {
        m_nodes.add(node);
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
        str = (new StringBuilder()).append(str).append("Begin-----------PDGRegion:  ").append(m_id).append("-------------\n").toString();
        if(m_parent != null)
            str = (new StringBuilder()).append(str).append("Parent is: ").append(m_parent.getID()).append("----\n").toString();
        str = (new StringBuilder()).append(str).append("Children Regions are: ").toString();
        for(Iterator ritr = m_children.iterator(); ritr.hasNext();)
            str = (new StringBuilder()).append(str).append(((IRegion)ritr.next()).getID()).append(", ").toString();

        str = (new StringBuilder()).append(str).append("\nUnits are: \n").toString();
        List regionUnits = getUnits();
        for(Iterator itr = regionUnits.iterator(); itr.hasNext();)
        {
            Unit u = (Unit)itr.next();
            str = (new StringBuilder()).append(str).append(u).append("\n").toString();
        }

        str = (new StringBuilder()).append(str).append("End of PDG Region ").append(m_id).append(" -----------------------------\n").toString();
        return str;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/pdg/PDGRegion);
    private SootClass m_class;
    private SootMethod m_method;
    private List m_nodes;
    private List m_units;
    private LinkedHashMap m_unit2pdgnode;
    private int m_id;
    private UnitGraph m_unitGraph;
    private PDGNode m_corrspondingPDGNode;
    private IRegion m_parent;
    private List m_children;

}
