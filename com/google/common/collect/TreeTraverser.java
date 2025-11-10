// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TreeTraverser.java

package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            FluentIterable, UnmodifiableIterator, PeekingIterator, Iterables, 
//            AbstractIterator, Iterators

/**
 * @deprecated Class TreeTraverser is deprecated
 */

public abstract class TreeTraverser
{
    private final class BreadthFirstIterator extends UnmodifiableIterator
        implements PeekingIterator
    {

        public boolean hasNext()
        {
            return !queue.isEmpty();
        }

        public Object peek()
        {
            return queue.element();
        }

        public Object next()
        {
            Object result = queue.remove();
            Iterables.addAll(queue, children(result));
            return result;
        }

        private final Queue queue = new ArrayDeque();
        final TreeTraverser this$0;

        BreadthFirstIterator(Object root)
        {
            this$0 = TreeTraverser.this;
            super();
            queue.add(root);
        }
    }

    private final class PostOrderIterator extends AbstractIterator
    {

        protected Object computeNext()
        {
            while(!stack.isEmpty()) 
            {
                PostOrderNode top = (PostOrderNode)stack.getLast();
                if(top.childIterator.hasNext())
                {
                    Object child = top.childIterator.next();
                    stack.addLast(expand(child));
                } else
                {
                    stack.removeLast();
                    return top.root;
                }
            }
            return endOfData();
        }

        private PostOrderNode expand(Object t)
        {
            return new PostOrderNode(t, children(t).iterator());
        }

        private final ArrayDeque stack = new ArrayDeque();
        final TreeTraverser this$0;

        PostOrderIterator(Object root)
        {
            this$0 = TreeTraverser.this;
            super();
            stack.addLast(expand(root));
        }
    }

    private static final class PostOrderNode
    {

        final Object root;
        final Iterator childIterator;

        PostOrderNode(Object root, Iterator childIterator)
        {
            this.root = Preconditions.checkNotNull(root);
            this.childIterator = (Iterator)Preconditions.checkNotNull(childIterator);
        }
    }

    private final class PreOrderIterator extends UnmodifiableIterator
    {

        public boolean hasNext()
        {
            return !stack.isEmpty();
        }

        public Object next()
        {
            Iterator itr = (Iterator)stack.getLast();
            Object result = Preconditions.checkNotNull(itr.next());
            if(!itr.hasNext())
                stack.removeLast();
            Iterator childItr = children(result).iterator();
            if(childItr.hasNext())
                stack.addLast(childItr);
            return result;
        }

        private final Deque stack = new ArrayDeque();
        final TreeTraverser this$0;

        PreOrderIterator(Object root)
        {
            this$0 = TreeTraverser.this;
            super();
            stack.addLast(Iterators.singletonIterator(Preconditions.checkNotNull(root)));
        }
    }


    public TreeTraverser()
    {
    }

    /**
     * @deprecated Method using is deprecated
     */

    public static TreeTraverser using(Function nodeToChildrenFunction)
    {
        Preconditions.checkNotNull(nodeToChildrenFunction);
        return new TreeTraverser(nodeToChildrenFunction) {

            public Iterable children(Object root)
            {
                return (Iterable)nodeToChildrenFunction.apply(root);
            }

            final Function val$nodeToChildrenFunction;

            
            {
                nodeToChildrenFunction = function;
                super();
            }
        }
;
    }

    public abstract Iterable children(Object obj);

    /**
     * @deprecated Method preOrderTraversal is deprecated
     */

    public final FluentIterable preOrderTraversal(final Object root)
    {
        Preconditions.checkNotNull(root);
        return new FluentIterable() {

            public UnmodifiableIterator iterator()
            {
                return preOrderIterator(root);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Object val$root;
            final TreeTraverser this$0;

            
            {
                this.this$0 = TreeTraverser.this;
                root = obj;
                super();
            }
        }
;
    }

    UnmodifiableIterator preOrderIterator(Object root)
    {
        return new PreOrderIterator(root);
    }

    /**
     * @deprecated Method postOrderTraversal is deprecated
     */

    public final FluentIterable postOrderTraversal(final Object root)
    {
        Preconditions.checkNotNull(root);
        return new FluentIterable() {

            public UnmodifiableIterator iterator()
            {
                return postOrderIterator(root);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Object val$root;
            final TreeTraverser this$0;

            
            {
                this.this$0 = TreeTraverser.this;
                root = obj;
                super();
            }
        }
;
    }

    UnmodifiableIterator postOrderIterator(Object root)
    {
        return new PostOrderIterator(root);
    }

    /**
     * @deprecated Method breadthFirstTraversal is deprecated
     */

    public final FluentIterable breadthFirstTraversal(final Object root)
    {
        Preconditions.checkNotNull(root);
        return new FluentIterable() {

            public UnmodifiableIterator iterator()
            {
                return new BreadthFirstIterator(root);
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final Object val$root;
            final TreeTraverser this$0;

            
            {
                this.this$0 = TreeTraverser.this;
                root = obj;
                super();
            }
        }
;
    }
}
