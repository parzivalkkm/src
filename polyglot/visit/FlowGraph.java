// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowGraph.java

package polyglot.visit;

import java.util.*;
import polyglot.ast.Node;
import polyglot.ast.Term;
import polyglot.types.ClassType;
import polyglot.types.Type;
import polyglot.util.CollectionUtil;
import polyglot.util.IdentityKey;

// Referenced classes of package polyglot.visit:
//            DataFlow

public class FlowGraph
{
    protected static class ListKey
    {

        public int hashCode()
        {
            return list.hashCode();
        }

        public boolean equals(Object other)
        {
            if(other instanceof ListKey)
            {
                ListKey k = (ListKey)other;
                return CollectionUtil.equals(list, k.list);
            } else
            {
                return false;
            }
        }

        protected List list;

        ListKey(List list)
        {
            this.list = list;
        }
    }

    public static class Peer
    {

        public List succs()
        {
            return succs;
        }

        public List preds()
        {
            return preds;
        }

        public Term node()
        {
            return node;
        }

        public DataFlow.Item inItem()
        {
            return inItem;
        }

        public DataFlow.Item outItem(EdgeKey key)
        {
            return (DataFlow.Item)outItems.get(key);
        }

        public String toString()
        {
            return node + "[" + hashCode() + ": " + path_to_finally + "]";
        }

        public Set succEdgeKeys()
        {
            if(succEdgeKeys == null)
            {
                succEdgeKeys = new HashSet();
                Edge e;
                for(Iterator iter = succs.iterator(); iter.hasNext(); succEdgeKeys.add(e.getKey()))
                    e = (Edge)iter.next();

                if(succEdgeKeys.isEmpty())
                    succEdgeKeys.add(FlowGraph.EDGE_KEY_OTHER);
            }
            return succEdgeKeys;
        }

        protected DataFlow.Item inItem;
        protected Map outItems;
        protected Term node;
        protected List succs;
        protected List preds;
        protected List path_to_finally;
        private Set succEdgeKeys;

        public Peer(Term node, List path_to_finally)
        {
            this.node = node;
            this.path_to_finally = path_to_finally;
            inItem = null;
            outItems = null;
            succs = new ArrayList();
            preds = new ArrayList();
            succEdgeKeys = null;
        }
    }

    public static class Edge
    {

        public EdgeKey getKey()
        {
            return key;
        }

        public Peer getTarget()
        {
            return target;
        }

        public String toString()
        {
            return "(" + key + ")" + target;
        }

        protected EdgeKey key;
        protected Peer target;

        protected Edge(EdgeKey key, Peer target)
        {
            this.key = key;
            this.target = target;
        }
    }

    public static class ExceptionEdgeKey extends EdgeKey
    {

        public Type type()
        {
            return (Type)o;
        }

        public String toString()
        {
            return type().isClass() ? type().toClass().name() : type().toString();
        }

        public ExceptionEdgeKey(Type t)
        {
            super(t);
        }
    }

    public static class EdgeKey
    {

        public int hashCode()
        {
            return o.hashCode();
        }

        public boolean equals(Object other)
        {
            return (other instanceof EdgeKey) && ((EdgeKey)other).o.equals(o);
        }

        public String toString()
        {
            return o.toString();
        }

        protected Object o;

        protected EdgeKey(Object o)
        {
            this.o = o;
        }
    }


    FlowGraph(Term root, boolean forward)
    {
        this.root = root;
        this.forward = forward;
        peerMap = new HashMap();
    }

    public Term startNode()
    {
        return forward ? root.entry() : root;
    }

    public Term finishNode()
    {
        return forward ? root : root.entry();
    }

    public Term entryNode()
    {
        return root.entry();
    }

    public Term exitNode()
    {
        return root;
    }

    public Term root()
    {
        return root;
    }

    public boolean forward()
    {
        return forward;
    }

    public Collection pathMaps()
    {
        return peerMap.values();
    }

    public Map pathMap(Node n)
    {
        return (Map)peerMap.get(new IdentityKey(n));
    }

    public Collection peers()
    {
        Collection c = new ArrayList();
        for(Iterator i = peerMap.values().iterator(); i.hasNext();)
        {
            Map m = (Map)i.next();
            Iterator j = m.values().iterator();
            while(j.hasNext()) 
                c.add(j.next());
        }

        return c;
    }

    public Peer peer(Term n, DataFlow df)
    {
        return peer(n, Collections.EMPTY_LIST, df);
    }

    public Collection peers(Term n)
    {
        IdentityKey k = new IdentityKey(n);
        Map pathMap = (Map)peerMap.get(k);
        if(pathMap == null)
            return Collections.EMPTY_LIST;
        else
            return pathMap.values();
    }

    public Peer peer(Term n, List path_to_finally, DataFlow df)
    {
        IdentityKey k = new IdentityKey(n);
        Map pathMap = (Map)peerMap.get(k);
        if(pathMap == null)
        {
            pathMap = new HashMap();
            peerMap.put(k, pathMap);
        }
        ListKey lk = new ListKey(path_to_finally);
        Peer p = (Peer)pathMap.get(lk);
        if(p == null)
        {
            p = new Peer(n, path_to_finally);
            pathMap.put(lk, p);
        }
        return p;
    }

    public String toString()
    {
        StringBuffer sb = new StringBuffer();
        Set todo = new HashSet(peers());
        LinkedList queue = new LinkedList(peers(startNode()));
        do
        {
            if(queue.isEmpty())
                break;
            Peer p = (Peer)queue.removeFirst();
            todo.remove(p);
            sb.append(p.node + " (" + p.node.position() + ")\n");
            Iterator i = p.succs.iterator();
            do
            {
                if(!i.hasNext())
                    break;
                Edge e = (Edge)i.next();
                Peer q = e.getTarget();
                sb.append("    -> " + q.node + " (" + q.node.position() + ")\n");
                if(todo.contains(q) && !queue.contains(q))
                    queue.addLast(q);
            } while(true);
            if(queue.isEmpty() && !todo.isEmpty())
            {
                sb.append("\n\n***UNREACHABLE***\n");
                queue.addAll(todo);
                todo = Collections.EMPTY_SET;
            }
        } while(true);
        return sb.toString();
    }

    protected Map peerMap;
    protected Term root;
    protected boolean forward;
    public static final EdgeKey EDGE_KEY_TRUE = new EdgeKey("true");
    public static final EdgeKey EDGE_KEY_FALSE = new EdgeKey("false");
    public static final EdgeKey EDGE_KEY_OTHER = new EdgeKey("");

}
