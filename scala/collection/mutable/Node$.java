// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AVLTree.scala

package scala.collection.mutable;

import scala.*;

// Referenced classes of package scala.collection.mutable:
//            Node, AVLTree

public final class Node$
    implements Serializable
{

    public final String toString()
    {
        return "Node";
    }

    public Node apply(Object data, AVLTree left, AVLTree right)
    {
        return new Node(data, left, right);
    }

    public Option unapply(Node x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple3(x$0.data(), x$0.left(), x$0.right())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Node$()
    {
    }

    public static final Node$ MODULE$ = this;

    static 
    {
        new Node$();
    }
}
