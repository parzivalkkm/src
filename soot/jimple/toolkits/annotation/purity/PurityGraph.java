// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityGraph.java

package soot.jimple.toolkits.annotation.purity;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Stmt;
import soot.util.HashMultiMap;
import soot.util.MultiMap;
import soot.util.dot.*;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityNode, PurityEdge, PurityParamNode, PurityMethodNode, 
//            PurityStmtNode, PurityGlobalNode, PurityThisNode

public class PurityGraph
{

    PurityGraph()
    {
        nodes = new HashSet();
        paramNodes = new HashSet();
        edges = new HashMultiMap();
        locals = new HashMultiMap();
        ret = new HashSet();
        globEscape = new HashSet();
        backEdges = new HashMultiMap();
        backLocals = new HashMultiMap();
        mutated = new HashMultiMap();
    }

    PurityGraph(PurityGraph x)
    {
        nodes = new HashSet(x.nodes);
        paramNodes = new HashSet(x.paramNodes);
        edges = new HashMultiMap(x.edges);
        locals = new HashMultiMap(x.locals);
        ret = new HashSet(x.ret);
        globEscape = new HashSet(x.globEscape);
        backEdges = new HashMultiMap(x.backEdges);
        backLocals = new HashMultiMap(x.backLocals);
        mutated = new HashMultiMap(x.mutated);
    }

    public int hashCode()
    {
        return nodes.hashCode() + edges.hashCode() + locals.hashCode() + ret.hashCode() + globEscape.hashCode() + mutated.hashCode();
    }

    public boolean equals(Object o)
    {
        if(!(o instanceof PurityGraph))
        {
            return false;
        } else
        {
            PurityGraph g = (PurityGraph)o;
            return nodes.equals(g.nodes) && edges.equals(g.edges) && locals.equals(g.locals) && ret.equals(g.ret) && globEscape.equals(g.globEscape) && mutated.equals(g.mutated);
        }
    }

    private static PurityNode cacheNode(PurityNode p)
    {
        if(!nodeCache.containsKey(p))
            nodeCache.put(p, p);
        return (PurityNode)nodeCache.get(p);
    }

    private static PurityEdge cacheEdge(PurityEdge e)
    {
        if(!edgeCache.containsKey(e))
            edgeCache.put(e, e);
        return (PurityEdge)edgeCache.get(e);
    }

    public static PurityGraph conservativeGraph(SootMethod m, boolean withEffect)
    {
        PurityGraph g = new PurityGraph();
        PurityNode glob = PurityGlobalNode.node;
        g.nodes.add(glob);
        int i = 0;
        for(Iterator iterator = m.getParameterTypes().iterator(); iterator.hasNext();)
        {
            Type next = (Type)iterator.next();
            if(next instanceof RefLikeType)
            {
                PurityNode n = cacheNode(new PurityParamNode(i));
                g.globEscape.add(n);
                g.nodes.add(n);
                g.paramNodes.add(n);
            }
            i++;
        }

        if(m.getReturnType() instanceof RefLikeType)
            g.ret.add(glob);
        if(withEffect)
            g.mutated.put(glob, "outside-world");
        return g;
    }

    public static PurityGraph freshGraph(SootMethod m)
    {
        PurityGraph g = new PurityGraph();
        if(m.getReturnType() instanceof RefLikeType)
        {
            PurityNode n = cacheNode(new PurityMethodNode(m));
            g.ret.add(n);
            g.nodes.add(n);
        }
        return g;
    }

    void union(PurityGraph arg)
    {
        nodes.addAll(arg.nodes);
        paramNodes.addAll(arg.paramNodes);
        edges.putAll(arg.edges);
        locals.putAll(arg.locals);
        ret.addAll(arg.ret);
        globEscape.addAll(arg.globEscape);
        backEdges.putAll(arg.backEdges);
        backLocals.putAll(arg.backLocals);
        mutated.putAll(arg.mutated);
    }

    protected void sanityCheck()
    {
        boolean err = false;
        for(Iterator iterator = edges.keySet().iterator(); iterator.hasNext();)
        {
            PurityNode src = (PurityNode)iterator.next();
            Iterator iterator3 = edges.get(src).iterator();
            while(iterator3.hasNext()) 
            {
                PurityEdge e = (PurityEdge)iterator3.next();
                if(!src.equals(e.getSource()))
                {
                    logger.debug((new StringBuilder()).append("invalid edge source ").append(e).append(", should be ").append(src).toString());
                    err = true;
                }
                if(!nodes.contains(e.getSource()))
                {
                    logger.debug((new StringBuilder()).append("nodes does not contain edge source ").append(e).toString());
                    err = true;
                }
                if(!nodes.contains(e.getTarget()))
                {
                    logger.debug((new StringBuilder()).append("nodes does not contain edge target ").append(e).toString());
                    err = true;
                }
                if(!backEdges.get(e.getTarget()).contains(e))
                {
                    logger.debug((new StringBuilder()).append("backEdges does not contain edge ").append(e).toString());
                    err = true;
                }
                if(!e.isInside() && !e.getTarget().isLoad())
                {
                    logger.debug((new StringBuilder()).append("target of outside edge is not a load node ").append(e).toString());
                    err = true;
                }
            }
        }

        for(Iterator iterator1 = backEdges.keySet().iterator(); iterator1.hasNext();)
        {
            PurityNode dst = (PurityNode)iterator1.next();
            Iterator iterator4 = backEdges.get(dst).iterator();
            while(iterator4.hasNext()) 
            {
                PurityEdge e = (PurityEdge)iterator4.next();
                if(!dst.equals(e.getTarget()))
                {
                    logger.debug((new StringBuilder()).append("invalid backEdge dest ").append(e).append(", should be ").append(dst).toString());
                    err = true;
                }
                if(!edges.get(e.getSource()).contains(e))
                {
                    logger.debug((new StringBuilder()).append("backEdge not in edges ").append(e).toString());
                    err = true;
                }
            }
        }

        Iterator iterator2 = nodes.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            PurityNode n = (PurityNode)iterator2.next();
            if(n.isParam() && !paramNodes.contains(n))
            {
                logger.debug((new StringBuilder()).append("paramNode not in paramNodes ").append(n).toString());
                err = true;
            }
        } while(true);
        iterator2 = paramNodes.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            PurityNode n = (PurityNode)iterator2.next();
            if(!n.isParam())
            {
                logger.debug((new StringBuilder()).append("paramNode contains a non-param node ").append(n).toString());
                err = true;
            }
            if(!nodes.contains(n))
            {
                logger.debug((new StringBuilder()).append("paramNode not in nodes ").append(n).toString());
                err = true;
            }
        } while(true);
        iterator2 = globEscape.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            PurityNode n = (PurityNode)iterator2.next();
            if(!nodes.contains(n))
            {
                logger.debug((new StringBuilder()).append("globEscape not in nodes ").append(n).toString());
                err = true;
            }
        } while(true);
        for(iterator2 = locals.keySet().iterator(); iterator2.hasNext();)
        {
            Local l = (Local)iterator2.next();
            Iterator iterator5 = locals.get(l).iterator();
            while(iterator5.hasNext()) 
            {
                PurityNode n = (PurityNode)iterator5.next();
                if(!nodes.contains(n))
                {
                    logger.debug((new StringBuilder()).append("target of local node in nodes ").append(l).append(" / ").append(n).toString());
                    err = true;
                }
                if(!backLocals.get(n).contains(l))
                {
                    logger.debug((new StringBuilder()).append("backLocals does contain local ").append(l).append(" / ").append(n).toString());
                    err = true;
                }
            }
        }

        for(iterator2 = backLocals.keySet().iterator(); iterator2.hasNext();)
        {
            PurityNode n = (PurityNode)iterator2.next();
            Iterator iterator6 = backLocals.get(n).iterator();
            while(iterator6.hasNext()) 
            {
                Local l = (Local)iterator6.next();
                if(!nodes.contains(n))
                {
                    logger.debug((new StringBuilder()).append("backLocal node not in in nodes ").append(l).append(" / ").append(n).toString());
                    err = true;
                }
                if(!locals.get(l).contains(n))
                {
                    logger.debug((new StringBuilder()).append("locals does contain backLocal ").append(l).append(" / ").append(n).toString());
                    err = true;
                }
            }
        }

        iterator2 = ret.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            PurityNode n = (PurityNode)iterator2.next();
            if(!nodes.contains(n))
            {
                logger.debug((new StringBuilder()).append("target of ret not in nodes ").append(n).toString());
                err = true;
            }
        } while(true);
        iterator2 = mutated.keySet().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            PurityNode n = (PurityNode)iterator2.next();
            if(!nodes.contains(n))
            {
                logger.debug((new StringBuilder()).append("mutated node not in nodes ").append(n).toString());
                err = true;
            }
        } while(true);
        if(err)
        {
            dump();
            DotGraph dot = new DotGraph("sanityCheckFailure");
            fillDotGraph("chk", dot);
            dot.plot("sanityCheckFailure.dot");
            throw new Error("PurityGraph sanity check failed!!!");
        } else
        {
            return;
        }
    }

    protected void internalPassEdges(Set toColor, Set dest, boolean consider_inside)
    {
        Iterator iterator = toColor.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityEdge edge = (PurityEdge)iterator.next();
            if(consider_inside || !edge.isInside())
            {
                PurityNode node = edge.getTarget();
                if(!dest.contains(node))
                {
                    dest.add(node);
                    internalPassEdges(edges.get(node), dest, consider_inside);
                }
            }
        } while(true);
    }

    protected void internalPassNode(PurityNode node, Set dest, boolean consider_inside)
    {
        if(!dest.contains(node))
        {
            dest.add(node);
            internalPassEdges(edges.get(node), dest, consider_inside);
        }
    }

    protected void internalPassNodes(Set toColor, Set dest, boolean consider_inside)
    {
        PurityNode n;
        for(Iterator iterator = toColor.iterator(); iterator.hasNext(); internalPassNode(n, dest, consider_inside))
            n = (PurityNode)iterator.next();

    }

    protected Set getEscaping()
    {
        Set escaping = new HashSet();
        internalPassNodes(ret, escaping, true);
        internalPassNodes(globEscape, escaping, true);
        internalPassNode(PurityGlobalNode.node, escaping, true);
        internalPassNodes(paramNodes, escaping, true);
        return escaping;
    }

    public boolean isPure()
    {
        if(!mutated.get(PurityGlobalNode.node).isEmpty())
            return false;
        Set A = new HashSet();
        Set B = new HashSet();
        internalPassNodes(paramNodes, A, false);
        internalPassNodes(globEscape, B, true);
        internalPassNode(PurityGlobalNode.node, B, true);
        for(Iterator iterator = A.iterator(); iterator.hasNext();)
        {
            PurityNode n = (PurityNode)iterator.next();
            if(B.contains(n) || !mutated.get(n).isEmpty())
                return false;
        }

        return true;
    }

    public boolean isPureConstructor()
    {
        if(!mutated.get(PurityGlobalNode.node).isEmpty())
            return false;
        Set A = new HashSet();
        Set B = new HashSet();
        internalPassNodes(paramNodes, A, false);
        internalPassNodes(globEscape, B, true);
        internalPassNode(PurityGlobalNode.node, B, true);
        PurityNode th = PurityThisNode.node;
        for(Iterator iterator = A.iterator(); iterator.hasNext();)
        {
            PurityNode n = (PurityNode)iterator.next();
            if(B.contains(n) || !n.equals(th) && !mutated.get(n).isEmpty())
                return false;
        }

        return true;
    }

    protected int internalParamStatus(PurityNode p)
    {
        if(!paramNodes.contains(p))
            return 0;
        Set S1 = new HashSet();
        internalPassNode(p, S1, false);
        for(Iterator iterator = S1.iterator(); iterator.hasNext();)
        {
            PurityNode n = (PurityNode)iterator.next();
            if((n.isLoad() || n.equals(p)) && (!mutated.get(n).isEmpty() || globEscape.contains(n)))
                return 0;
        }

        Set S2 = new HashSet();
        internalPassNodes(ret, S2, true);
        internalPassNodes(paramNodes, S2, true);
        Iterator iterator1 = S2.iterator();
label0:
        do
            if(iterator1.hasNext())
            {
                PurityNode n = (PurityNode)iterator1.next();
                Iterator iterator2 = edges.get(n).iterator();
                PurityEdge e;
                do
                {
                    if(!iterator2.hasNext())
                        continue label0;
                    e = (PurityEdge)iterator2.next();
                } while(!e.isInside() || !S1.contains(e.getTarget()));
                break;
            } else
            {
                return 2;
            }
        while(true);
        return 1;
    }

    public int paramStatus(int param)
    {
        return internalParamStatus(cacheNode(new PurityParamNode(param)));
    }

    public int thisStatus()
    {
        return internalParamStatus(PurityThisNode.node);
    }

    public Object clone()
    {
        return new PurityGraph(this);
    }

    protected final boolean localsRemove(Local local)
    {
        PurityNode node;
        for(Iterator iterator = locals.get(local).iterator(); iterator.hasNext(); backLocals.remove(node, local))
            node = (PurityNode)iterator.next();

        return locals.remove(local);
    }

    protected final boolean localsPut(Local local, PurityNode node)
    {
        backLocals.put(node, local);
        return locals.put(local, node);
    }

    protected final boolean localsPutAll(Local local, Set nodes)
    {
        PurityNode node;
        for(Iterator iterator = nodes.iterator(); iterator.hasNext(); backLocals.put(node, local))
            node = (PurityNode)iterator.next();

        return locals.putAll(local, nodes);
    }

    protected final void removeNode(PurityNode n)
    {
        PurityEdge e;
        for(Iterator iterator = edges.get(n).iterator(); iterator.hasNext(); backEdges.remove(e.getTarget(), e))
            e = (PurityEdge)iterator.next();

        PurityEdge e;
        for(Iterator iterator1 = backEdges.get(n).iterator(); iterator1.hasNext(); edges.remove(e.getSource(), e))
            e = (PurityEdge)iterator1.next();

        Local l;
        for(Iterator iterator2 = backLocals.get(n).iterator(); iterator2.hasNext(); locals.remove(l, n))
            l = (Local)iterator2.next();

        ret.remove(n);
        edges.remove(n);
        backEdges.remove(n);
        backLocals.remove(n);
        nodes.remove(n);
        paramNodes.remove(n);
        globEscape.remove(n);
        mutated.remove(n);
    }

    protected final void mergeNodes(PurityNode src, PurityNode dst)
    {
        PurityNode n;
        PurityEdge ee;
        for(Iterator iterator = (new ArrayList(edges.get(src))).iterator(); iterator.hasNext(); backEdges.put(n, ee))
        {
            PurityEdge e = (PurityEdge)iterator.next();
            n = e.getTarget();
            if(n.equals(src))
                n = dst;
            ee = cacheEdge(new PurityEdge(dst, e.getField(), n, e.isInside()));
            edges.remove(src, e);
            edges.put(dst, ee);
            backEdges.remove(n, e);
        }

        PurityEdge ee;
        for(Iterator iterator1 = (new ArrayList(backEdges.get(src))).iterator(); iterator1.hasNext(); backEdges.put(dst, ee))
        {
            PurityEdge e = (PurityEdge)iterator1.next();
            PurityNode n = e.getSource();
            if(n.equals(src))
                n = dst;
            ee = cacheEdge(new PurityEdge(n, e.getField(), dst, e.isInside()));
            edges.remove(n, e);
            edges.put(n, ee);
            backEdges.remove(src, e);
        }

        Local l;
        for(Iterator iterator2 = (new ArrayList(backLocals.get(src))).iterator(); iterator2.hasNext(); backLocals.put(dst, l))
        {
            l = (Local)iterator2.next();
            locals.remove(l, src);
            backLocals.remove(src, l);
            locals.put(l, dst);
        }

        Set m = mutated.get(src);
        mutated.remove(src);
        mutated.putAll(dst, m);
        if(ret.contains(src))
        {
            ret.remove(src);
            ret.add(dst);
        }
        if(globEscape.contains(src))
        {
            globEscape.remove(src);
            globEscape.add(dst);
        }
        nodes.remove(src);
        nodes.add(dst);
        paramNodes.remove(src);
        if(dst.isParam())
            paramNodes.add(dst);
    }

    void simplifyLoad()
    {
        for(Iterator iterator = (new ArrayList(nodes)).iterator(); iterator.hasNext();)
        {
            PurityNode p = (PurityNode)iterator.next();
            Map fmap = new HashMap();
            Iterator iterator1 = (new ArrayList(edges.get(p))).iterator();
            while(iterator1.hasNext()) 
            {
                PurityEdge e = (PurityEdge)iterator1.next();
                PurityNode tgt = e.getTarget();
                if(!e.isInside() && !tgt.equals(p))
                {
                    String f = e.getField();
                    if(fmap.containsKey(f) && nodes.contains(fmap.get(f)))
                        mergeNodes(tgt, (PurityNode)fmap.get(f));
                    else
                        fmap.put(f, tgt);
                }
            }
        }

    }

    void simplifyInside()
    {
        Set r = new HashSet();
        internalPassNodes(paramNodes, r, true);
        internalPassNodes(ret, r, true);
        internalPassNodes(globEscape, r, true);
        internalPassNode(PurityGlobalNode.node, r, true);
        Iterator iterator = nodes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityNode n = (PurityNode)iterator.next();
            if(n.isLoad())
                internalPassNode(n, r, true);
        } while(true);
        iterator = (new ArrayList(nodes)).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityNode n = (PurityNode)iterator.next();
            if(n.isInside() && !r.contains(n))
                removeNode(n);
        } while(true);
    }

    void removeLocals()
    {
        locals = new HashMultiMap();
        backLocals = new HashMultiMap();
    }

    void assignParamToLocal(int right, Local left)
    {
        PurityNode node = cacheNode(new PurityParamNode(right));
        localsRemove(left);
        localsPut(left, node);
        nodes.add(node);
        paramNodes.add(node);
    }

    void assignThisToLocal(Local left)
    {
        PurityNode node = PurityThisNode.node;
        localsRemove(left);
        localsPut(left, node);
        nodes.add(node);
        paramNodes.add(node);
    }

    void assignLocalToLocal(Local right, Local left)
    {
        localsRemove(left);
        localsPutAll(left, locals.get(right));
    }

    void returnLocal(Local right)
    {
        ret.clear();
        ret.addAll(locals.get(right));
    }

    void assignFieldToLocal(Stmt stmt, Local right, String field, Local left)
    {
        Set esc = new HashSet();
        Set escaping = getEscaping();
        localsRemove(left);
        Iterator iterator = locals.get(right).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityNode nodeRight = (PurityNode)iterator.next();
            Iterator iterator2 = edges.get(nodeRight).iterator();
            do
            {
                if(!iterator2.hasNext())
                    break;
                PurityEdge edge = (PurityEdge)iterator2.next();
                if(edge.isInside() && edge.getField().equals(field))
                    localsPut(left, edge.getTarget());
            } while(true);
            if(escaping.contains(nodeRight))
                esc.add(nodeRight);
        } while(true);
        if(!esc.isEmpty())
        {
            PurityNode loadNode = cacheNode(new PurityStmtNode(stmt, false));
            nodes.add(loadNode);
            Iterator iterator1 = esc.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                PurityNode node = (PurityNode)iterator1.next();
                PurityEdge edge = cacheEdge(new PurityEdge(node, field, loadNode, false));
                if(edges.put(node, edge))
                    backEdges.put(loadNode, edge);
            } while(true);
            localsPut(left, loadNode);
        }
    }

    void assignLocalToField(Local right, Local left, String field)
    {
        Iterator iterator = locals.get(left).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityNode nodeLeft = (PurityNode)iterator.next();
            Iterator iterator1 = locals.get(right).iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                PurityNode nodeRight = (PurityNode)iterator1.next();
                PurityEdge edge = cacheEdge(new PurityEdge(nodeLeft, field, nodeRight, true));
                if(edges.put(nodeLeft, edge))
                    backEdges.put(nodeRight, edge);
            } while(true);
            if(!nodeLeft.isInside())
                mutated.put(nodeLeft, field);
        } while(true);
    }

    void assignNewToLocal(Stmt stmt, Local left)
    {
        PurityNode node = cacheNode(new PurityStmtNode(stmt, true));
        localsRemove(left);
        localsPut(left, node);
        nodes.add(node);
    }

    void localEscapes(Local l)
    {
        globEscape.addAll(locals.get(l));
    }

    void localIsUnknown(Local l)
    {
        PurityNode node = PurityGlobalNode.node;
        localsRemove(l);
        localsPut(l, node);
        nodes.add(node);
    }

    void assignLocalToStaticField(Local right, String field)
    {
        PurityNode node = PurityGlobalNode.node;
        localEscapes(right);
        mutated.put(node, field);
        nodes.add(node);
    }

    void mutateField(Local left, String field)
    {
        Iterator iterator = locals.get(left).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityNode n = (PurityNode)iterator.next();
            if(!n.isInside())
                mutated.put(n, field);
        } while(true);
    }

    void mutateStaticField(String field)
    {
        PurityNode node = PurityGlobalNode.node;
        mutated.put(node, field);
        nodes.add(node);
    }

    void methodCall(PurityGraph g, Local right, List args, Local left)
    {
        MultiMap mu = new HashMultiMap();
        int nb = 0;
        for(Iterator iterator = args.iterator(); iterator.hasNext(); nb++)
        {
            Value arg = (Value)iterator.next();
            if(!(arg instanceof Local))
                continue;
            Local loc = (Local)arg;
            if(loc.getType() instanceof RefLikeType)
                mu.putAll(cacheNode(new PurityParamNode(nb)), locals.get(loc));
        }

        if(right != null)
            mu.putAll(PurityThisNode.node, locals.get(right));
        for(boolean hasChanged = true; hasChanged;)
        {
            hasChanged = false;
            for(Iterator iterator1 = (new ArrayList(mu.keySet())).iterator(); iterator1.hasNext();)
            {
                PurityNode n1 = (PurityNode)iterator1.next();
                Iterator iterator6 = (new ArrayList(mu.get(n1))).iterator();
                while(iterator6.hasNext()) 
                {
                    PurityNode n3 = (PurityNode)iterator6.next();
                    Iterator iterator10 = g.edges.get(n1).iterator();
                    while(iterator10.hasNext()) 
                    {
                        PurityEdge e12 = (PurityEdge)iterator10.next();
                        if(!e12.isInside())
                        {
                            Iterator iterator13 = edges.get(n3).iterator();
                            while(iterator13.hasNext()) 
                            {
                                PurityEdge e34 = (PurityEdge)iterator13.next();
                                if(e34.isInside() && e12.getField().equals(e34.getField()) && mu.put(e12.getTarget(), e34.getTarget()))
                                    hasChanged = true;
                            }
                        }
                    }
                }
            }

            Iterator iterator2 = g.edges.keySet().iterator();
            while(iterator2.hasNext()) 
            {
                PurityNode n1 = (PurityNode)iterator2.next();
                Iterator iterator7 = g.edges.keySet().iterator();
                while(iterator7.hasNext()) 
                {
                    PurityNode n3 = (PurityNode)iterator7.next();
                    Set mu1 = mu.get(n1);
                    Set mu3 = mu.get(n3);
                    boolean cond = n1.equals(n3) || mu1.contains(n3) || mu3.contains(n1);
                    if(!cond)
                    {
                        Iterator iterator14 = mu1.iterator();
                        do
                        {
                            if(!iterator14.hasNext())
                                break;
                            PurityNode next = (PurityNode)iterator14.next();
                            cond |= mu3.contains(next);
                        } while(!cond);
                    }
                    if(cond && (!n1.equals(n3) || n1.isLoad()))
                    {
                        Iterator iterator15 = g.edges.get(n1).iterator();
                        while(iterator15.hasNext()) 
                        {
                            PurityEdge e12 = (PurityEdge)iterator15.next();
                            if(!e12.isInside())
                            {
                                Iterator iterator17 = g.edges.get(n3).iterator();
                                while(iterator17.hasNext()) 
                                {
                                    PurityEdge e34 = (PurityEdge)iterator17.next();
                                    if(e34.isInside() && e12.getField().equals(e34.getField()))
                                    {
                                        PurityNode n2 = e12.getTarget();
                                        PurityNode n4 = e34.getTarget();
                                        if(!n4.isParam() && mu.put(n2, n4))
                                            hasChanged = true;
                                        if(mu.putAll(n2, mu.get(n4)))
                                            hasChanged = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        Set escaping = g.nodes.iterator();
        do
        {
            if(!escaping.hasNext())
                break;
            PurityNode n = (PurityNode)escaping.next();
            if(!n.isParam())
            {
                mu.put(n, n);
                nodes.add(n);
            }
        } while(true);
        for(escaping = g.edges.keySet().iterator(); escaping.hasNext();)
        {
            PurityNode n1 = (PurityNode)escaping.next();
            Iterator iterator5 = g.edges.get(n1).iterator();
            while(iterator5.hasNext()) 
            {
                PurityEdge e12 = (PurityEdge)iterator5.next();
                String f = e12.getField();
                PurityNode n2 = e12.getTarget();
                Iterator iterator12 = mu.get(n1).iterator();
                while(iterator12.hasNext()) 
                {
                    PurityNode mu1 = (PurityNode)iterator12.next();
                    if(e12.isInside())
                    {
                        Iterator iterator16 = mu.get(n2).iterator();
                        while(iterator16.hasNext()) 
                        {
                            PurityNode mu2 = (PurityNode)iterator16.next();
                            PurityEdge edge = cacheEdge(new PurityEdge(mu1, f, mu2, true));
                            edges.put(mu1, edge);
                            backEdges.put(mu2, edge);
                        }
                    } else
                    {
                        PurityEdge edge = cacheEdge(new PurityEdge(mu1, f, n2, false));
                        edges.put(mu1, edge);
                        backEdges.put(n2, edge);
                    }
                }
            }
        }

        if(left != null)
        {
            localsRemove(left);
            PurityNode next;
            for(escaping = g.ret.iterator(); escaping.hasNext(); localsPutAll(left, mu.get(next)))
                next = (PurityNode)escaping.next();

        }
        PurityNode next;
        for(escaping = g.globEscape.iterator(); escaping.hasNext(); globEscape.addAll(mu.get(next)))
            next = (PurityNode)escaping.next();

        escaping = getEscaping();
        for(Iterator iterator3 = (new ArrayList(nodes)).iterator(); iterator3.hasNext();)
        {
            PurityNode n = (PurityNode)iterator3.next();
            if(!escaping.contains(n))
                if(n.isLoad())
                {
                    removeNode(n);
                } else
                {
                    Iterator iterator8 = (new ArrayList(edges.get(n))).iterator();
                    while(iterator8.hasNext()) 
                    {
                        PurityEdge e = (PurityEdge)iterator8.next();
                        if(!e.isInside())
                        {
                            edges.remove(n, e);
                            backEdges.remove(e.getTarget(), e);
                        }
                    }
                }
        }

        for(Iterator iterator4 = g.mutated.keySet().iterator(); iterator4.hasNext();)
        {
            PurityNode n = (PurityNode)iterator4.next();
            Iterator iterator9 = mu.get(n).iterator();
            while(iterator9.hasNext()) 
            {
                PurityNode nn = (PurityNode)iterator9.next();
                if(nodes.contains(nn) && !nn.isInside())
                {
                    Iterator iterator11 = g.mutated.get(n).iterator();
                    while(iterator11.hasNext()) 
                    {
                        String next = (String)iterator11.next();
                        mutated.put(nn, next);
                    }
                }
            }
        }

    }

    void fillDotGraph(String prefix, DotGraph out)
    {
        Map nodeId = new HashMap();
        int id = 0;
        for(Iterator iterator = nodes.iterator(); iterator.hasNext();)
        {
            PurityNode n = (PurityNode)iterator.next();
            String label = (new StringBuilder()).append("N").append(prefix).append("_").append(id).toString();
            DotGraphNode node = out.drawNode(label);
            node.setLabel(n.toString());
            if(!n.isInside())
            {
                node.setStyle("dashed");
                node.setAttribute("color", "gray50");
            }
            if(globEscape.contains(n))
                node.setAttribute("fontcolor", "red");
            nodeId.put(n, label);
            id++;
        }

        for(Iterator iterator1 = edges.keySet().iterator(); iterator1.hasNext();)
        {
            PurityNode src = (PurityNode)iterator1.next();
            Iterator iterator5 = edges.get(src).iterator();
            while(iterator5.hasNext()) 
            {
                PurityEdge e = (PurityEdge)iterator5.next();
                DotGraphEdge edge = out.drawEdge((String)nodeId.get(e.getSource()), (String)nodeId.get(e.getTarget()));
                edge.setLabel(e.getField());
                if(!e.isInside())
                {
                    edge.setStyle("dashed");
                    edge.setAttribute("color", "gray50");
                    edge.setAttribute("fontcolor", "gray40");
                }
            }
        }

        Iterator iterator2 = locals.keySet().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Local local = (Local)iterator2.next();
            if(!locals.get(local).isEmpty())
            {
                String label = (new StringBuilder()).append("L").append(prefix).append("_").append(id).toString();
                DotGraphNode node = out.drawNode(label);
                node.setLabel(local.toString());
                node.setShape("plaintext");
                PurityNode dst;
                for(Iterator iterator7 = locals.get(local).iterator(); iterator7.hasNext(); out.drawEdge(label, (String)nodeId.get(dst)))
                    dst = (PurityNode)iterator7.next();

                id++;
            }
        } while(true);
        if(!ret.isEmpty())
        {
            DotGraphNode node = out.drawNode((new StringBuilder()).append("ret_").append(prefix).toString());
            node.setLabel("ret");
            node.setShape("plaintext");
            PurityNode dst;
            for(Iterator iterator4 = ret.iterator(); iterator4.hasNext(); out.drawEdge((new StringBuilder()).append("ret_").append(prefix).toString(), (String)nodeId.get(dst)))
                dst = (PurityNode)iterator4.next();

        }
        for(Iterator iterator3 = mutated.keySet().iterator(); iterator3.hasNext();)
        {
            PurityNode n = (PurityNode)iterator3.next();
            Iterator iterator6 = mutated.get(n).iterator();
            while(iterator6.hasNext()) 
            {
                String next = (String)iterator6.next();
                String label = (new StringBuilder()).append("M").append(prefix).append("_").append(id).toString();
                DotGraphNode node = out.drawNode(label);
                node.setLabel("");
                node.setShape("plaintext");
                DotGraphEdge edge = out.drawEdge((String)nodeId.get(n), label);
                edge.setLabel(next);
                id++;
            }
        }

    }

    private static void dumpSet(String name, Set s)
    {
        logger.debug(name);
        PurityNode next;
        for(Iterator iterator = s.iterator(); iterator.hasNext(); logger.debug((new StringBuilder()).append("  ").append(next).toString()))
            next = (PurityNode)iterator.next();

    }

    private static void dumpMultiMap(String name, MultiMap s)
    {
        logger.debug(name);
        for(Iterator iterator = s.keySet().iterator(); iterator.hasNext();)
        {
            Object key = iterator.next();
            logger.debug((new StringBuilder()).append("  ").append(key).toString());
            Iterator iterator1 = s.get(key).iterator();
            while(iterator1.hasNext()) 
            {
                Object value = iterator1.next();
                logger.debug((new StringBuilder()).append("    ").append(value).toString());
            }
        }

    }

    void dump()
    {
        dumpSet("nodes Set:", nodes);
        dumpSet("paramNodes Set:", paramNodes);
        dumpMultiMap("edges MultiMap:", edges);
        dumpMultiMap("locals MultiMap:", locals);
        dumpSet("ret Set:", ret);
        dumpSet("globEscape Set:", globEscape);
        dumpMultiMap("backEdges MultiMap:", backEdges);
        dumpMultiMap("backLocals MultiMap:", backLocals);
        dumpMultiMap("mutated MultiMap:", mutated);
        logger.debug("");
    }

    static void dumpStat()
    {
        logger.debug((new StringBuilder()).append("Stat: ").append(maxInsideNodes).append(" inNodes, ").append(maxLoadNodes).append(" loadNodes, ").append(maxInsideEdges).append(" inEdges, ").append(maxOutsideEdges).append(" outEdges, ").append(maxMutated).append(" mutated.").toString());
    }

    void updateStat()
    {
        int insideNodes = 0;
        int loadNodes = 0;
        Iterator iterator = nodes.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PurityNode n = (PurityNode)iterator.next();
            if(n.isInside())
                insideNodes++;
            else
            if(n.isLoad())
                loadNodes++;
        } while(true);
        int insideEdges = 0;
        int outsideEdges = 0;
        for(Iterator iterator1 = edges.keySet().iterator(); iterator1.hasNext();)
        {
            PurityNode next = (PurityNode)iterator1.next();
            Iterator iterator3 = edges.get(next).iterator();
            while(iterator3.hasNext()) 
            {
                PurityEdge e = (PurityEdge)iterator3.next();
                if(e.isInside())
                    insideEdges++;
                else
                    outsideEdges++;
            }
        }

        int mutatedFields = 0;
        for(Iterator iterator2 = mutated.keySet().iterator(); iterator2.hasNext();)
        {
            PurityNode next = (PurityNode)iterator2.next();
            mutatedFields += mutated.get(next).size();
        }

        boolean changed = false;
        if(insideNodes > maxInsideNodes)
        {
            maxInsideNodes = insideNodes;
            changed = true;
        }
        if(loadNodes > maxLoadNodes)
        {
            maxLoadNodes = loadNodes;
            changed = true;
        }
        if(insideEdges > maxInsideEdges)
        {
            maxInsideEdges = insideEdges;
            changed = true;
        }
        if(outsideEdges > maxOutsideEdges)
        {
            maxOutsideEdges = outsideEdges;
            changed = true;
        }
        if(mutatedFields > maxMutated)
        {
            maxMutated = mutatedFields;
            changed = true;
        }
        if(changed)
            dumpStat();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/purity/PurityGraph);
    public static final boolean doCheck = false;
    private static final Map nodeCache = new HashMap();
    private static final Map edgeCache = new HashMap();
    static final int PARAM_RW = 0;
    static final int PARAM_RO = 1;
    static final int PARAM_SAFE = 2;
    private static int maxInsideNodes = 0;
    private static int maxLoadNodes = 0;
    private static int maxInsideEdges = 0;
    private static int maxOutsideEdges = 0;
    private static int maxMutated = 0;
    protected Set nodes;
    protected Set paramNodes;
    protected MultiMap edges;
    protected MultiMap locals;
    protected Set ret;
    protected Set globEscape;
    protected MultiMap backEdges;
    protected MultiMap backLocals;
    protected MultiMap mutated;

}
