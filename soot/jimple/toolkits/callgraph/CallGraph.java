// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallGraph.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge

public class CallGraph
    implements Iterable
{
    class CallersOfMethodIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(position.getTgt() != m)
                return false;
            else
                return position.kind() != Kind.INVALID;
        }

        public Edge next()
        {
            Edge ret = position;
            position = position.nextByTgt();
            return ret;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final MethodOrMethodContext m;
        private Edge position;
        final CallGraph this$0;

        CallersOfMethodIterator(MethodOrMethodContext m)
        {
            this.this$0 = CallGraph.this;
            super();
            this.m = m;
            if(m == null)
                throw new RuntimeException();
            position = (Edge)tgtToEdge.get(m);
            if(position == null)
                position = dummy;
        }
    }

    class TargetsOfMethodIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(position.getSrc() != m)
                return false;
            else
                return position.kind() != Kind.INVALID;
        }

        public Edge next()
        {
            Edge ret = position;
            position = position.nextBySrc();
            return ret;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final MethodOrMethodContext m;
        private Edge position;
        final CallGraph this$0;

        TargetsOfMethodIterator(MethodOrMethodContext m)
        {
            this.this$0 = CallGraph.this;
            super();
            this.m = m;
            if(m == null)
                throw new RuntimeException();
            position = (Edge)srcMethodToEdge.get(m);
            if(position == null)
                position = dummy;
        }
    }

    class TargetsOfUnitIterator
        implements Iterator
    {

        public boolean hasNext()
        {
            if(position.srcUnit() != u)
                return false;
            else
                return position.kind() != Kind.INVALID;
        }

        public Edge next()
        {
            Edge ret = position;
            position = position.nextByUnit();
            return ret;
        }

        public void remove()
        {
            throw new UnsupportedOperationException();
        }

        public volatile Object next()
        {
            return next();
        }

        private final Unit u;
        private Edge position;
        final CallGraph this$0;

        TargetsOfUnitIterator(Unit u)
        {
            this.this$0 = CallGraph.this;
            super();
            this.u = u;
            if(u == null)
                throw new RuntimeException();
            position = (Edge)srcUnitToEdge.get(u);
            if(position == null)
                position = dummy;
        }
    }


    public CallGraph()
    {
        edges = new LinkedHashSet();
        stream = new ChunkedQueue();
        reader = stream.reader();
        srcMethodToEdge = new LinkedHashMap();
        srcUnitToEdge = new LinkedHashMap();
        tgtToEdge = new LinkedHashMap();
        dummy = new Edge(null, null, null, Kind.INVALID);
    }

    public boolean addEdge(Edge e)
    {
        if(!edges.add(e))
            return false;
        stream.add(e);
        Edge position = (Edge)srcUnitToEdge.get(e.srcUnit());
        if(position == null)
        {
            srcUnitToEdge.put(e.srcUnit(), e);
            position = dummy;
        }
        e.insertAfterByUnit(position);
        position = (Edge)srcMethodToEdge.get(e.getSrc());
        if(position == null)
        {
            srcMethodToEdge.put(e.getSrc(), e);
            position = dummy;
        }
        e.insertAfterBySrc(position);
        position = (Edge)tgtToEdge.get(e.getTgt());
        if(position == null)
        {
            tgtToEdge.put(e.getTgt(), e);
            position = dummy;
        }
        e.insertAfterByTgt(position);
        return true;
    }

    public boolean removeAllEdgesOutOf(Unit u)
    {
        boolean hasRemoved = false;
        Set edgesToRemove = new HashSet();
        QueueReader edgeRdr = listener();
        do
        {
            if(!edgeRdr.hasNext())
                break;
            Edge e = (Edge)edgeRdr.next();
            if(e.srcUnit() == u)
            {
                e.remove();
                removeEdge(e, false);
                edgesToRemove.add(e);
                hasRemoved = true;
            }
        } while(true);
        if(hasRemoved)
            reader.remove(edgesToRemove);
        return hasRemoved;
    }

    public boolean swapEdgesOutOf(Stmt out, Stmt in)
    {
        boolean hasSwapped = false;
        for(Iterator edgeRdr = edgesOutOf(out); edgeRdr.hasNext();)
        {
            Edge e = (Edge)edgeRdr.next();
            MethodOrMethodContext src = e.getSrc();
            MethodOrMethodContext tgt = e.getTgt();
            removeEdge(e);
            e.remove();
            addEdge(new Edge(src, in, tgt));
            hasSwapped = true;
        }

        return hasSwapped;
    }

    public boolean removeEdge(Edge e)
    {
        return removeEdge(e, true);
    }

    public boolean removeEdge(Edge e, boolean removeInEdgeList)
    {
        if(!edges.remove(e))
            return false;
        e.remove();
        if(srcUnitToEdge.get(e.srcUnit()) == e)
            if(e.nextByUnit().srcUnit() == e.srcUnit())
                srcUnitToEdge.put(e.srcUnit(), e.nextByUnit());
            else
                srcUnitToEdge.remove(e.srcUnit());
        if(srcMethodToEdge.get(e.getSrc()) == e)
            if(e.nextBySrc().getSrc() == e.getSrc())
                srcMethodToEdge.put(e.getSrc(), e.nextBySrc());
            else
                srcMethodToEdge.remove(e.getSrc());
        if(tgtToEdge.get(e.getTgt()) == e)
            if(e.nextByTgt().getTgt() == e.getTgt())
                tgtToEdge.put(e.getTgt(), e.nextByTgt());
            else
                tgtToEdge.remove(e.getTgt());
        if(removeInEdgeList)
            reader.remove(e);
        return true;
    }

    public boolean removeEdges(Collection edges)
    {
        if(!this.edges.removeAll(edges))
            return false;
        Edge e;
        for(Iterator iterator1 = edges.iterator(); iterator1.hasNext(); removeEdge(e, false))
            e = (Edge)iterator1.next();

        reader.remove(edges);
        return true;
    }

    public boolean isEntryMethod(SootMethod method)
    {
        return !tgtToEdge.containsKey(method);
    }

    public Edge findEdge(Unit u, SootMethod callee)
    {
        Edge e = (Edge)srcUnitToEdge.get(u);
        if(e != null)
            for(; e.srcUnit() == u && e.kind() != Kind.INVALID; e = e.nextByUnit())
                if(e.tgt() == callee)
                    return e;

        return null;
    }

    public Iterator sourceMethods()
    {
        return srcMethodToEdge.keySet().iterator();
    }

    public Iterator edgesOutOf(Unit u)
    {
        return new TargetsOfUnitIterator(u);
    }

    public Iterator edgesOutOf(MethodOrMethodContext m)
    {
        return new TargetsOfMethodIterator(m);
    }

    public Iterator edgesInto(MethodOrMethodContext m)
    {
        return new CallersOfMethodIterator(m);
    }

    public QueueReader listener()
    {
        return reader.clone();
    }

    public QueueReader newListener()
    {
        return stream.reader();
    }

    public String toString()
    {
        StringBuilder out = new StringBuilder();
        Edge e;
        for(QueueReader reader = listener(); reader.hasNext(); out.append(e.toString()).append('\n'))
            e = (Edge)reader.next();

        return out.toString();
    }

    public int size()
    {
        return edges.size();
    }

    public Iterator iterator()
    {
        return edges.iterator();
    }

    protected Set edges;
    protected ChunkedQueue stream;
    protected QueueReader reader;
    protected Map srcMethodToEdge;
    protected Map srcUnitToEdge;
    protected Map tgtToEdge;
    protected Edge dummy;
}
