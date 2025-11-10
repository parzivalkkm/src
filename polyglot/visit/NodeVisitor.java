// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NodeVisitor.java

package polyglot.visit;

import polyglot.ast.Node;
import polyglot.util.InternalCompilerError;

public abstract class NodeVisitor
{

    public NodeVisitor()
    {
    }

    public Node override(Node parent, Node n)
    {
        return override(n);
    }

    public Node override(Node n)
    {
        return null;
    }

    public NodeVisitor enter(Node parent, Node n)
    {
        return enter(n);
    }

    public NodeVisitor enter(Node n)
    {
        return this;
    }

    public Node leave(Node parent, Node old, Node n, NodeVisitor v)
    {
        return leave(old, n, v);
    }

    public Node leave(Node old, Node n, NodeVisitor v)
    {
        return n;
    }

    public NodeVisitor begin()
    {
        return this;
    }

    public void finish()
    {
    }

    public void finish(Node ast)
    {
        finish();
    }

    public String toString()
    {
        return getClass().getName();
    }

    public Node visitEdge(Node parent, Node child)
    {
        Node n = override(parent, child);
        if(n == null)
        {
            NodeVisitor v_ = enter(parent, child);
            if(v_ == null)
                throw new InternalCompilerError("NodeVisitor.enter() returned null.");
            n = child.visitChildren(v_);
            if(n == null)
                throw new InternalCompilerError("Node_c.visitChildren() returned null.");
            n = leave(parent, child, n, v_);
            if(n == null)
                throw new InternalCompilerError("NodeVisitor.leave() returned null.");
        }
        return n;
    }
}
