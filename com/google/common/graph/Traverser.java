// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Traverser.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            BaseGraph, Network, SuccessorsFunction

public abstract class Traverser
{
    private static final class Order extends Enum
    {

        public static Order[] values()
        {
            return (Order[])$VALUES.clone();
        }

        public static Order valueOf(String name)
        {
            return (Order)Enum.valueOf(com/google/common/graph/Traverser$Order, name);
        }

        public static final Order PREORDER;
        public static final Order POSTORDER;
        private static final Order $VALUES[];

        static 
        {
            PREORDER = new Order("PREORDER", 0);
            POSTORDER = new Order("POSTORDER", 1);
            $VALUES = (new Order[] {
                PREORDER, POSTORDER
            });
        }

        private Order(String s, int i)
        {
            super(s, i);
        }
    }

    private static final class TreeTraverser extends Traverser
    {
        private final class DepthFirstPostOrderIterator extends AbstractIterator
        {
            private final class NodeAndChildren
            {

                final Object node;
                final Iterator childIterator;
                final DepthFirstPostOrderIterator this$1;

                NodeAndChildren(Object node, Iterable children)
                {
                    this$1 = DepthFirstPostOrderIterator.this;
                    super();
                    this.node = node;
                    childIterator = children.iterator();
                }
            }


            protected Object computeNext()
            {
                while(!stack.isEmpty()) 
                {
                    NodeAndChildren top = (NodeAndChildren)stack.getLast();
                    if(top.childIterator.hasNext())
                    {
                        Object child = top.childIterator.next();
                        stack.addLast(withChildren(child));
                    } else
                    {
                        stack.removeLast();
                        if(top.node != null)
                            return top.node;
                    }
                }
                return endOfData();
            }

            NodeAndChildren withChildren(Object node)
            {
                return new NodeAndChildren(node, tree.successors(node));
            }

            private final ArrayDeque stack = new ArrayDeque();
            final TreeTraverser this$0;

            DepthFirstPostOrderIterator(Iterable roots)
            {
                this$0 = TreeTraverser.this;
                super();
                stack.addLast(new NodeAndChildren(null, roots));
            }
        }

        private final class DepthFirstPreOrderIterator extends UnmodifiableIterator
        {

            public boolean hasNext()
            {
                return !stack.isEmpty();
            }

            public Object next()
            {
                Iterator iterator = (Iterator)stack.getLast();
                Object result = Preconditions.checkNotNull(iterator.next());
                if(!iterator.hasNext())
                    stack.removeLast();
                Iterator childIterator = tree.successors(result).iterator();
                if(childIterator.hasNext())
                    stack.addLast(childIterator);
                return result;
            }

            private final Deque stack = new ArrayDeque();
            final TreeTraverser this$0;

            DepthFirstPreOrderIterator(Iterable roots)
            {
                this$0 = TreeTraverser.this;
                super();
                stack.addLast(roots.iterator());
            }
        }

        private final class BreadthFirstIterator extends UnmodifiableIterator
        {

            public boolean hasNext()
            {
                return !queue.isEmpty();
            }

            public Object next()
            {
                Object current = queue.remove();
                Iterables.addAll(queue, tree.successors(current));
                return current;
            }

            private final Queue queue = new ArrayDeque();
            final TreeTraverser this$0;

            BreadthFirstIterator(Iterable roots)
            {
                this$0 = TreeTraverser.this;
                super();
                Object root;
                for(Iterator iterator = roots.iterator(); iterator.hasNext(); queue.add(root))
                    root = iterator.next();

            }
        }


        public Iterable breadthFirst(Object startNode)
        {
            Preconditions.checkNotNull(startNode);
            return breadthFirst(((Iterable) (ImmutableSet.of(startNode))));
        }

        public Iterable breadthFirst(final Iterable startNodes)
        {
            Preconditions.checkNotNull(startNodes);
            if(Iterables.isEmpty(startNodes))
                return ImmutableSet.of();
            Object startNode;
            for(Iterator iterator = startNodes.iterator(); iterator.hasNext(); checkThatNodeIsInTree(startNode))
                startNode = iterator.next();

            return new Iterable() {

                public Iterator iterator()
                {
                    return new BreadthFirstIterator(startNodes);
                }

                final Iterable val$startNodes;
                final TreeTraverser this$0;

                
                {
                    this.this$0 = TreeTraverser.this;
                    startNodes = iterable;
                    super();
                }
            }
;
        }

        public Iterable depthFirstPreOrder(Object startNode)
        {
            Preconditions.checkNotNull(startNode);
            return depthFirstPreOrder(((Iterable) (ImmutableSet.of(startNode))));
        }

        public Iterable depthFirstPreOrder(final Iterable startNodes)
        {
            Preconditions.checkNotNull(startNodes);
            if(Iterables.isEmpty(startNodes))
                return ImmutableSet.of();
            Object node;
            for(Iterator iterator = startNodes.iterator(); iterator.hasNext(); checkThatNodeIsInTree(node))
                node = iterator.next();

            return new Iterable() {

                public Iterator iterator()
                {
                    return new DepthFirstPreOrderIterator(startNodes);
                }

                final Iterable val$startNodes;
                final TreeTraverser this$0;

                
                {
                    this.this$0 = TreeTraverser.this;
                    startNodes = iterable;
                    super();
                }
            }
;
        }

        public Iterable depthFirstPostOrder(Object startNode)
        {
            Preconditions.checkNotNull(startNode);
            return depthFirstPostOrder(((Iterable) (ImmutableSet.of(startNode))));
        }

        public Iterable depthFirstPostOrder(final Iterable startNodes)
        {
            Preconditions.checkNotNull(startNodes);
            if(Iterables.isEmpty(startNodes))
                return ImmutableSet.of();
            Object startNode;
            for(Iterator iterator = startNodes.iterator(); iterator.hasNext(); checkThatNodeIsInTree(startNode))
                startNode = iterator.next();

            return new Iterable() {

                public Iterator iterator()
                {
                    return new DepthFirstPostOrderIterator(startNodes);
                }

                final Iterable val$startNodes;
                final TreeTraverser this$0;

                
                {
                    this.this$0 = TreeTraverser.this;
                    startNodes = iterable;
                    super();
                }
            }
;
        }

        private void checkThatNodeIsInTree(Object startNode)
        {
            tree.successors(startNode);
        }

        private final SuccessorsFunction tree;


        TreeTraverser(SuccessorsFunction tree)
        {
            this.tree = (SuccessorsFunction)Preconditions.checkNotNull(tree);
        }
    }

    private static final class GraphTraverser extends Traverser
    {
        private final class DepthFirstIterator extends AbstractIterator
        {
            private final class NodeAndSuccessors
            {

                final Object node;
                final Iterator successorIterator;
                final DepthFirstIterator this$1;

                NodeAndSuccessors(Object node, Iterable successors)
                {
                    this$1 = DepthFirstIterator.this;
                    super();
                    this.node = node;
                    successorIterator = successors.iterator();
                }
            }


            protected Object computeNext()
            {
                NodeAndSuccessors nodeAndSuccessors;
                boolean produceNode;
                do
                {
                    if(stack.isEmpty())
                        return endOfData();
                    nodeAndSuccessors = (NodeAndSuccessors)stack.getFirst();
                    boolean firstVisit = visited.add(nodeAndSuccessors.node);
                    boolean lastVisit = !nodeAndSuccessors.successorIterator.hasNext();
                    produceNode = firstVisit && order == Order.PREORDER || lastVisit && order == Order.POSTORDER;
                    if(lastVisit)
                    {
                        stack.pop();
                    } else
                    {
                        Object successor = nodeAndSuccessors.successorIterator.next();
                        if(!visited.contains(successor))
                            stack.push(withSuccessors(successor));
                    }
                } while(!produceNode || nodeAndSuccessors.node == null);
                return nodeAndSuccessors.node;
            }

            NodeAndSuccessors withSuccessors(Object node)
            {
                return new NodeAndSuccessors(node, graph.successors(node));
            }

            private final Deque stack = new ArrayDeque();
            private final Set visited = new HashSet();
            private final Order order;
            final GraphTraverser this$0;

            DepthFirstIterator(Iterable roots, Order order)
            {
                this$0 = GraphTraverser.this;
                super();
                stack.push(new NodeAndSuccessors(null, roots));
                this.order = order;
            }
        }

        private final class BreadthFirstIterator extends UnmodifiableIterator
        {

            public boolean hasNext()
            {
                return !queue.isEmpty();
            }

            public Object next()
            {
                Object current = queue.remove();
                Iterator iterator = graph.successors(current).iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Object neighbor = iterator.next();
                    if(visited.add(neighbor))
                        queue.add(neighbor);
                } while(true);
                return current;
            }

            private final Queue queue = new ArrayDeque();
            private final Set visited = new HashSet();
            final GraphTraverser this$0;

            BreadthFirstIterator(Iterable roots)
            {
                this$0 = GraphTraverser.this;
                super();
                Iterator iterator = roots.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Object root = iterator.next();
                    if(visited.add(root))
                        queue.add(root);
                } while(true);
            }
        }


        public Iterable breadthFirst(Object startNode)
        {
            Preconditions.checkNotNull(startNode);
            return breadthFirst(((Iterable) (ImmutableSet.of(startNode))));
        }

        public Iterable breadthFirst(final Iterable startNodes)
        {
            Preconditions.checkNotNull(startNodes);
            if(Iterables.isEmpty(startNodes))
                return ImmutableSet.of();
            Object startNode;
            for(Iterator iterator = startNodes.iterator(); iterator.hasNext(); checkThatNodeIsInGraph(startNode))
                startNode = iterator.next();

            return new Iterable() {

                public Iterator iterator()
                {
                    return new BreadthFirstIterator(startNodes);
                }

                final Iterable val$startNodes;
                final GraphTraverser this$0;

                
                {
                    this.this$0 = GraphTraverser.this;
                    startNodes = iterable;
                    super();
                }
            }
;
        }

        public Iterable depthFirstPreOrder(Object startNode)
        {
            Preconditions.checkNotNull(startNode);
            return depthFirstPreOrder(((Iterable) (ImmutableSet.of(startNode))));
        }

        public Iterable depthFirstPreOrder(final Iterable startNodes)
        {
            Preconditions.checkNotNull(startNodes);
            if(Iterables.isEmpty(startNodes))
                return ImmutableSet.of();
            Object startNode;
            for(Iterator iterator = startNodes.iterator(); iterator.hasNext(); checkThatNodeIsInGraph(startNode))
                startNode = iterator.next();

            return new Iterable() {

                public Iterator iterator()
                {
                    return new DepthFirstIterator(startNodes, Order.PREORDER);
                }

                final Iterable val$startNodes;
                final GraphTraverser this$0;

                
                {
                    this.this$0 = GraphTraverser.this;
                    startNodes = iterable;
                    super();
                }
            }
;
        }

        public Iterable depthFirstPostOrder(Object startNode)
        {
            Preconditions.checkNotNull(startNode);
            return depthFirstPostOrder(((Iterable) (ImmutableSet.of(startNode))));
        }

        public Iterable depthFirstPostOrder(final Iterable startNodes)
        {
            Preconditions.checkNotNull(startNodes);
            if(Iterables.isEmpty(startNodes))
                return ImmutableSet.of();
            Object startNode;
            for(Iterator iterator = startNodes.iterator(); iterator.hasNext(); checkThatNodeIsInGraph(startNode))
                startNode = iterator.next();

            return new Iterable() {

                public Iterator iterator()
                {
                    return new DepthFirstIterator(startNodes, Order.POSTORDER);
                }

                final Iterable val$startNodes;
                final GraphTraverser this$0;

                
                {
                    this.this$0 = GraphTraverser.this;
                    startNodes = iterable;
                    super();
                }
            }
;
        }

        private void checkThatNodeIsInGraph(Object startNode)
        {
            graph.successors(startNode);
        }

        private final SuccessorsFunction graph;


        GraphTraverser(SuccessorsFunction graph)
        {
            this.graph = (SuccessorsFunction)Preconditions.checkNotNull(graph);
        }
    }


    public static Traverser forGraph(SuccessorsFunction graph)
    {
        Preconditions.checkNotNull(graph);
        return new GraphTraverser(graph);
    }

    public static Traverser forTree(SuccessorsFunction tree)
    {
        Preconditions.checkNotNull(tree);
        if(tree instanceof BaseGraph)
            Preconditions.checkArgument(((BaseGraph)tree).isDirected(), "Undirected graphs can never be trees.");
        if(tree instanceof Network)
            Preconditions.checkArgument(((Network)tree).isDirected(), "Undirected networks can never be trees.");
        return new TreeTraverser(tree);
    }

    public abstract Iterable breadthFirst(Object obj);

    public abstract Iterable breadthFirst(Iterable iterable);

    public abstract Iterable depthFirstPreOrder(Object obj);

    public abstract Iterable depthFirstPreOrder(Iterable iterable);

    public abstract Iterable depthFirstPostOrder(Object obj);

    public abstract Iterable depthFirstPostOrder(Iterable iterable);

    private Traverser()
    {
    }

}
