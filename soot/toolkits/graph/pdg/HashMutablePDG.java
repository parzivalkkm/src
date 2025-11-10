// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMutablePDG.java

package soot.toolkits.graph.pdg;

import java.util.*;
import soot.*;
import soot.toolkits.graph.*;

// Referenced classes of package soot.toolkits.graph.pdg:
//            RegionAnalysis, IRegion, PDGNode, Region, 
//            ConditionalPDGNode, LoopedPDGNode, PDGRegion, ProgramDependenceGraph

public class HashMutablePDG extends HashMutableEdgeLabelledDirectedGraph
    implements ProgramDependenceGraph
{

    public HashMutablePDG(UnitGraph cfg)
    {
        m_body = null;
        m_class = null;
        m_cfg = null;
        m_blockCFG = null;
        m_obj2pdgNode = new Hashtable();
        m_weakRegions = null;
        m_strongRegions = null;
        m_startNode = null;
        m_pdgRegions = null;
        m_regionAnalysis = null;
        m_body = cfg.getBody();
        m_class = m_body.getMethod().getDeclaringClass();
        m_cfg = cfg;
        m_regionAnalysis = new RegionAnalysis(m_cfg, m_body.getMethod(), m_class);
        m_strongRegions = m_regionAnalysis.getRegions();
        m_weakRegions = cloneRegions(m_strongRegions);
        m_blockCFG = m_regionAnalysis.getBlockCFG();
        constructPDG();
        m_pdgRegions = computePDGRegions(m_startNode);
        IRegion r;
        for(r = (IRegion)m_pdgRegions.get(0); r.getParent() != null; r = r.getParent());
        m_startNode.setNode(r);
    }

    public BlockGraph getBlockGraph()
    {
        return m_blockCFG;
    }

    protected void constructPDG()
    {
        Hashtable block2region = m_regionAnalysis.getBlock2RegionMap();
        DominatorTree pdom = m_regionAnalysis.getPostDominatorTree();
        DominatorTree dom = m_regionAnalysis.getDominatorTree();
        List regions2process = new LinkedList();
        Region topLevelRegion = m_regionAnalysis.getTopLevelRegion();
        m_strongRegionStartID = m_weakRegions.size();
        PDGNode pdgnode = new PDGNode(topLevelRegion, PDGNode.Type.REGION);
        addNode(pdgnode);
        m_obj2pdgNode.put(topLevelRegion, pdgnode);
        m_startNode = pdgnode;
        topLevelRegion.setParent(null);
        Set processedRegions = new HashSet();
        regions2process.add(topLevelRegion);
        do
        {
            if(regions2process.isEmpty())
                break;
            Region r = (Region)regions2process.remove(0);
            processedRegions.add(r);
            pdgnode = (PDGNode)m_obj2pdgNode.get(r);
            List blocks = r.getBlocks();
            Hashtable toBeRemoved = new Hashtable();
            PDGNode prevPDGNodeInRegion = null;
            for(Iterator iterator = blocks.iterator(); iterator.hasNext();)
            {
                Block a = (Block)iterator.next();
                PDGNode pdgNodeOfA;
                if(!m_obj2pdgNode.containsKey(a))
                {
                    pdgNodeOfA = new PDGNode(a, PDGNode.Type.CFGNODE);
                    addNode(pdgNodeOfA);
                    m_obj2pdgNode.put(a, pdgNodeOfA);
                } else
                {
                    pdgNodeOfA = (PDGNode)m_obj2pdgNode.get(a);
                }
                addEdge(pdgnode, pdgNodeOfA, "dependency");
                pdgnode.addDependent(pdgNodeOfA);
                PDGNode curNodeInRegion = pdgNodeOfA;
                for(Iterator iterator2 = m_blockCFG.getSuccsOf(a).iterator(); iterator2.hasNext();)
                {
                    Block b = (Block)iterator2.next();
                    if(!b.equals(a))
                    {
                        DominatorNode aDode = pdom.getDode(a);
                        DominatorNode bDode = pdom.getDode(b);
                        if(!pdom.isDominatorOf(bDode, aDode))
                        {
                            List dependents = new ArrayList();
                            DominatorNode aParentDode = aDode.getParent();
                            DominatorNode dode = bDode;
                            do
                            {
                                if(dode == aParentDode)
                                    break;
                                dependents.add(dode.getGode());
                                if(dode.getParent() == null)
                                    break;
                                dode = dode.getParent();
                            } while(true);
                            if(pdgNodeOfA.getAttrib() != PDGNode.Attribute.CONDHEADER)
                            {
                                PDGNode oldA = pdgNodeOfA;
                                pdgNodeOfA = new ConditionalPDGNode(pdgNodeOfA);
                                replaceInGraph(pdgNodeOfA, oldA);
                                pdgnode.removeDependent(oldA);
                                m_obj2pdgNode.put(a, pdgNodeOfA);
                                pdgnode.addDependent(pdgNodeOfA);
                                pdgNodeOfA.setAttrib(PDGNode.Attribute.CONDHEADER);
                                curNodeInRegion = pdgNodeOfA;
                            }
                            List copyOfDependents = new ArrayList(dependents);
                            Region regionOfB = (Region)block2region.get(b);
                            PDGNode pdgnodeOfBRegion;
                            if(m_obj2pdgNode.containsKey(regionOfB))
                            {
                                pdgnodeOfBRegion = (PDGNode)m_obj2pdgNode.get(regionOfB);
                            } else
                            {
                                pdgnodeOfBRegion = new PDGNode(regionOfB, PDGNode.Type.REGION);
                                addNode(pdgnodeOfBRegion);
                                m_obj2pdgNode.put(regionOfB, pdgnodeOfBRegion);
                            }
                            regionOfB.setParent(r);
                            r.addChildRegion(regionOfB);
                            addEdge(pdgNodeOfA, pdgnodeOfBRegion, "dependency");
                            pdgNodeOfA.addDependent(pdgnodeOfBRegion);
                            if(!processedRegions.contains(regionOfB))
                                regions2process.add(regionOfB);
                            copyOfDependents.remove(b);
                            copyOfDependents.removeAll(regionOfB.getBlocks());
                            while(!copyOfDependents.isEmpty()) 
                            {
                                Block depB = (Block)copyOfDependents.remove(0);
                                Region rdepB = (Region)block2region.get(depB);
                                PDGNode depBPDGNode = (PDGNode)m_obj2pdgNode.get(depB);
                                if(depBPDGNode == null)
                                {
                                    PDGNode pdgnodeOfdepBRegion;
                                    if(m_obj2pdgNode.containsKey(rdepB))
                                    {
                                        pdgnodeOfdepBRegion = (PDGNode)m_obj2pdgNode.get(rdepB);
                                    } else
                                    {
                                        pdgnodeOfdepBRegion = new PDGNode(rdepB, PDGNode.Type.REGION);
                                        addNode(pdgnodeOfdepBRegion);
                                        m_obj2pdgNode.put(rdepB, pdgnodeOfdepBRegion);
                                    }
                                    rdepB.setParent(regionOfB);
                                    regionOfB.addChildRegion(rdepB);
                                    addEdge(pdgnodeOfBRegion, pdgnodeOfdepBRegion, "dependency");
                                    pdgnodeOfBRegion.addDependent(pdgnodeOfdepBRegion);
                                    if(!processedRegions.contains(rdepB))
                                        regions2process.add(rdepB);
                                    copyOfDependents.removeAll(rdepB.getBlocks());
                                } else
                                if(dependents.containsAll(rdepB.getBlocks()))
                                {
                                    PDGNode pdgnodeOfdepBRegion;
                                    if(m_obj2pdgNode.containsKey(rdepB))
                                    {
                                        pdgnodeOfdepBRegion = (PDGNode)m_obj2pdgNode.get(rdepB);
                                    } else
                                    {
                                        pdgnodeOfdepBRegion = new PDGNode(rdepB, PDGNode.Type.REGION);
                                        addNode(pdgnodeOfdepBRegion);
                                        m_obj2pdgNode.put(rdepB, pdgnodeOfdepBRegion);
                                    }
                                    addEdge(pdgnodeOfBRegion, pdgnodeOfdepBRegion, "dependency");
                                    pdgnodeOfBRegion.addDependent(pdgnodeOfdepBRegion);
                                    if(!processedRegions.contains(rdepB))
                                        regions2process.add(rdepB);
                                    copyOfDependents.removeAll(rdepB.getBlocks());
                                } else
                                {
                                    PDGNode predPDGofdepB = (PDGNode)getPredsOf(depBPDGNode).get(0);
                                    if(!$assertionsDisabled && !m_obj2pdgNode.containsKey(rdepB))
                                        throw new AssertionError();
                                    PDGNode pdgnodeOfdepBRegion = (PDGNode)m_obj2pdgNode.get(rdepB);
                                    if(predPDGofdepB == pdgnodeOfdepBRegion)
                                    {
                                        Region newRegion = new Region(m_strongRegionStartID++, topLevelRegion.getSootMethod(), topLevelRegion.getSootClass(), m_cfg);
                                        newRegion.add(depB);
                                        m_strongRegions.add(newRegion);
                                        List blocks2BRemoved;
                                        if(toBeRemoved.contains(predPDGofdepB))
                                        {
                                            blocks2BRemoved = (List)toBeRemoved.get(predPDGofdepB);
                                        } else
                                        {
                                            blocks2BRemoved = new ArrayList();
                                            toBeRemoved.put(rdepB, blocks2BRemoved);
                                        }
                                        blocks2BRemoved.add(depB);
                                        PDGNode newpdgnode = new LoopedPDGNode(newRegion, PDGNode.Type.REGION, depBPDGNode);
                                        addNode(newpdgnode);
                                        m_obj2pdgNode.put(newRegion, newpdgnode);
                                        newpdgnode.setAttrib(PDGNode.Attribute.LOOPHEADER);
                                        depBPDGNode.setAttrib(PDGNode.Attribute.LOOPHEADER);
                                        removeEdge(pdgnodeOfdepBRegion, depBPDGNode, "dependency");
                                        pdgnodeOfdepBRegion.removeDependent(depBPDGNode);
                                        addEdge(pdgnodeOfdepBRegion, newpdgnode, "dependency");
                                        addEdge(newpdgnode, depBPDGNode, "dependency");
                                        pdgnodeOfdepBRegion.addDependent(newpdgnode);
                                        newpdgnode.addDependent(depBPDGNode);
                                        if(depB == a)
                                        {
                                            PDGNode loopBodyPDGNode = (PDGNode)getSuccsOf(depBPDGNode).get(0);
                                            addEdge(depBPDGNode, newpdgnode, "dependency-back");
                                            ((LoopedPDGNode)newpdgnode).setBody(loopBodyPDGNode);
                                            depBPDGNode.addBackDependent(newpdgnode);
                                            curNodeInRegion = newpdgnode;
                                        } else
                                        {
                                            pdgnodeOfBRegion.addBackDependent(newpdgnode);
                                            addEdge(pdgnodeOfBRegion, newpdgnode, "dependency-back");
                                            PDGNode loopBodyPDGNode = null;
                                            PDGNode prev = getSuccsOf(depBPDGNode).iterator();
                                            do
                                            {
                                                if(!prev.hasNext())
                                                    break;
                                                PDGNode succRPDGNode = (PDGNode)prev.next();
                                                if(succRPDGNode.getType() != PDGNode.Type.REGION)
                                                    continue;
                                                Region succR = (Region)succRPDGNode.getNode();
                                                Block h = (Block)succR.getBlocks().get(0);
                                                if(!dom.isDominatorOf(dom.getDode(h), dom.getDode(a)))
                                                    continue;
                                                loopBodyPDGNode = succRPDGNode;
                                                break;
                                            } while(true);
                                            if(!$assertionsDisabled && loopBodyPDGNode == null)
                                                throw new AssertionError();
                                            ((LoopedPDGNode)newpdgnode).setBody(loopBodyPDGNode);
                                            prev = depBPDGNode.getPrev();
                                            if(prev != null)
                                            {
                                                removeEdge(prev, depBPDGNode, "controlflow");
                                                addEdge(prev, newpdgnode, "controlflow");
                                                prev.setNext(newpdgnode);
                                                newpdgnode.setPrev(prev);
                                                depBPDGNode.setPrev(null);
                                            }
                                            PDGNode next = depBPDGNode.getNext();
                                            if(next != null)
                                            {
                                                removeEdge(depBPDGNode, next, "controlflow");
                                                addEdge(newpdgnode, next, "controlflow");
                                                newpdgnode.setNext(next);
                                                next.setPrev(newpdgnode);
                                                depBPDGNode.setNext(null);
                                            }
                                        }
                                    } else
                                    {
                                        addEdge(pdgnodeOfBRegion, predPDGofdepB, "dependency-back");
                                        pdgnodeOfBRegion.addBackDependent(predPDGofdepB);
                                    }
                                }
                            }
                        }
                    }
                }

                if(prevPDGNodeInRegion != null)
                {
                    addEdge(prevPDGNodeInRegion, curNodeInRegion, "controlflow");
                    prevPDGNodeInRegion.setNext(curNodeInRegion);
                    curNodeInRegion.setPrev(prevPDGNodeInRegion);
                }
                prevPDGNodeInRegion = curNodeInRegion;
            }

            Enumeration itr = toBeRemoved.keys();
            while(itr.hasMoreElements()) 
            {
                Region region = (Region)itr.nextElement();
                Iterator iterator1 = ((List)toBeRemoved.get(region)).iterator();
                while(iterator1.hasNext()) 
                {
                    Block next = (Block)iterator1.next();
                    region.remove(next);
                }
            }
        } while(true);
    }

    private List cloneRegions(List weak)
    {
        List strong = new ArrayList();
        Region r;
        for(Iterator iterator = weak.iterator(); iterator.hasNext(); strong.add((Region)r.clone()))
            r = (Region)iterator.next();

        return strong;
    }

    public UnitGraph getCFG()
    {
        return m_cfg;
    }

    public List getWeakRegions()
    {
        return m_weakRegions;
    }

    public List getStrongRegions()
    {
        return m_strongRegions;
    }

    public IRegion GetStartRegion()
    {
        return (IRegion)GetStartNode().getNode();
    }

    public PDGNode GetStartNode()
    {
        return m_startNode;
    }

    public static List getPreorderRegionList(IRegion r)
    {
        List list = new ArrayList();
        Queue toProcess = new LinkedList();
        toProcess.add(r);
        while(!toProcess.isEmpty()) 
        {
            IRegion reg = (IRegion)toProcess.poll();
            list.add(reg);
            Iterator iterator = reg.getChildRegions().iterator();
            while(iterator.hasNext()) 
            {
                IRegion next = (IRegion)iterator.next();
                toProcess.add((Region)next);
            }
        }
        return list;
    }

    public static List getPostorderRegionList(IRegion r)
    {
        List list = new ArrayList();
        postorder(r, list);
        return list;
    }

    private static List postorder(IRegion r, List list)
    {
        IRegion next;
        for(Iterator iterator = r.getChildRegions().iterator(); iterator.hasNext(); postorder(next, list))
            next = (IRegion)iterator.next();

        list.add(r);
        return list;
    }

    public List getPDGRegions()
    {
        return m_pdgRegions;
    }

    public static List getPostorderPDGRegionList(PDGNode root)
    {
        return computePDGRegions(root);
    }

    private static List computePDGRegions(PDGNode root)
    {
        List regions = new ArrayList();
        node2Region.clear();
        pdgpostorder(root, regions);
        return regions;
    }

    private static PDGRegion pdgpostorder(PDGNode node, List list)
    {
        if(node.getVisited())
            return null;
        node.setVisited(true);
        PDGRegion region;
        if(!node2Region.containsKey(node))
        {
            region = new PDGRegion(node);
            node2Region.put(node, region);
        } else
        {
            region = (PDGRegion)node2Region.get(node);
        }
label0:
        do
        {
            PDGNode curNode;
label1:
            do
            {
                for(Iterator iterator = node.getDependents().iterator(); iterator.hasNext();)
                {
                    curNode = (PDGNode)iterator.next();
                    if(!curNode.getVisited())
                    {
                        region.addPDGNode(curNode);
                        if(!(curNode instanceof LoopedPDGNode))
                            continue label1;
                        PDGNode body = ((LoopedPDGNode)curNode).getBody();
                        PDGRegion kid = pdgpostorder(body, list);
                        if(kid != null)
                        {
                            kid.setParent(region);
                            region.addChildRegion(kid);
                            body.setNode(kid);
                        }
                    }
                }

                break label0;
            } while(!(curNode instanceof ConditionalPDGNode));
            Iterator iterator1 = curNode.getDependents().iterator();
            while(iterator1.hasNext()) 
            {
                PDGNode child = (PDGNode)iterator1.next();
                PDGRegion kid = pdgpostorder(child, list);
                if(kid != null)
                {
                    kid.setParent(region);
                    region.addChildRegion(kid);
                    child.setNode(kid);
                }
            }
        } while(true);
        list.add(region);
        return region;
    }

    public boolean dependentOn(PDGNode node1, PDGNode node2)
    {
        return node2.getDependents().contains(node1);
    }

    public List getDependents(PDGNode node)
    {
        List toReturn = new ArrayList();
        Iterator iterator = getSuccsOf(node).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PDGNode succ = (PDGNode)iterator.next();
            if(dependentOn(succ, node))
                toReturn.add(succ);
        } while(true);
        return toReturn;
    }

    public PDGNode getPDGNode(Object cfgNode)
    {
        if(cfgNode != null && (cfgNode instanceof Block) && m_obj2pdgNode.containsKey(cfgNode))
            return (PDGNode)m_obj2pdgNode.get(cfgNode);
        else
            return null;
    }

    private void replaceInGraph(PDGNode newnode, PDGNode oldnode)
    {
        addNode(newnode);
        HashMutableEdgeLabelledDirectedGraph graph = clone();
        for(Iterator iterator = graph.getSuccsOf(oldnode).iterator(); iterator.hasNext();)
        {
            PDGNode succ = (PDGNode)iterator.next();
            Iterator iterator2 = graph.getLabelsForEdges(oldnode, succ).iterator();
            while(iterator2.hasNext()) 
            {
                Object label = iterator2.next();
                addEdge(newnode, succ, label.toString());
            }
        }

        for(Iterator iterator1 = graph.getPredsOf(oldnode).iterator(); iterator1.hasNext();)
        {
            PDGNode pred = (PDGNode)iterator1.next();
            Iterator iterator3 = graph.getLabelsForEdges(pred, oldnode).iterator();
            while(iterator3.hasNext()) 
            {
                Object label = iterator3.next();
                addEdge(pred, newnode, label.toString());
            }
        }

        removeNode(oldnode);
    }

    public void removeAllEdges(PDGNode from, PDGNode to)
    {
        if(containsAnyEdge(from, to))
        {
            String label;
            for(Iterator iterator = (new ArrayList(getLabelsForEdges(from, to))).iterator(); iterator.hasNext(); removeEdge(from, to, label))
                label = (String)iterator.next();

        }
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("\nProgram Dependence Graph for Method ").append(m_body.getMethod().getName()).append("\n*********CFG******** \n").append(RegionAnalysis.CFGtoString(m_blockCFG, true)).append("\n*********PDG******** \n");
        List processed = new ArrayList();
        Queue nodes = new LinkedList();
        nodes.offer(m_startNode);
label0:
        for(; nodes.peek() != null; sb.append("\n End PDGNode."))
        {
            PDGNode node = (PDGNode)nodes.remove();
            processed.add(node);
            sb.append("\n Begin PDGNode: ").append(node);
            List succs = getSuccsOf(node);
            sb.append("\n has ").append(succs.size()).append(" successors:\n");
            int i = 0;
            Iterator iterator = succs.iterator();
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                PDGNode succ = (PDGNode)iterator.next();
                List labels = getLabelsForEdges(node, succ);
                sb.append(i++);
                sb.append(": Edge's label: ").append(labels).append(" \n");
                sb.append("   Target: ").append(succ.toShortString());
                sb.append('\n');
                if("dependency".equals(labels.get(0)) && !processed.contains(succ))
                    nodes.offer(succ);
            } while(true);
        }

        return sb.toString();
    }

    public volatile void removeAllEdges(Object obj, Object obj1)
    {
        removeAllEdges((PDGNode)obj, (PDGNode)obj1);
    }

    protected Body m_body;
    protected SootClass m_class;
    protected UnitGraph m_cfg;
    protected BlockGraph m_blockCFG;
    protected Hashtable m_obj2pdgNode;
    protected List m_weakRegions;
    protected List m_strongRegions;
    protected PDGNode m_startNode;
    protected List m_pdgRegions;
    private RegionAnalysis m_regionAnalysis;
    private int m_strongRegionStartID;
    private static Hashtable node2Region = new Hashtable();
    static final boolean $assertionsDisabled = !soot/toolkits/graph/pdg/HashMutablePDG.desiredAssertionStatus();

}
