// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.java

package soot.jimple.parser.node;

import java.util.*;

// Referenced classes of package soot.jimple.parser.node:
//            Switchable

public abstract class Node
    implements Switchable, Cloneable
{

    public Node()
    {
    }

    public abstract Object clone();

    public Node parent()
    {
        return parent;
    }

    void parent(Node parent)
    {
        this.parent = parent;
    }

    abstract void removeChild(Node node);

    abstract void replaceChild(Node node, Node node1);

    public void replaceBy(Node node)
    {
        parent.replaceChild(this, node);
    }

    protected String toString(Node node)
    {
        if(node != null)
            return node.toString();
        else
            return "";
    }

    protected String toString(List list)
    {
        StringBuffer s = new StringBuffer();
        for(Iterator i = list.iterator(); i.hasNext(); s.append(i.next()));
        return s.toString();
    }

    protected Node cloneNode(Node node)
    {
        if(node != null)
            return (Node)node.clone();
        else
            return null;
    }

    protected List cloneList(List list)
    {
        List clone = new LinkedList();
        Node n;
        for(Iterator iterator = list.iterator(); iterator.hasNext(); clone.add((Node)n.clone()))
            n = (Node)iterator.next();

        return clone;
    }

    private Node parent;
}
