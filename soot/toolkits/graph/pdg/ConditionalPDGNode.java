// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConditionalPDGNode.java

package soot.toolkits.graph.pdg;

import java.util.List;

// Referenced classes of package soot.toolkits.graph.pdg:
//            PDGNode

public class ConditionalPDGNode extends PDGNode
{

    public ConditionalPDGNode(Object obj, PDGNode.Type t)
    {
        super(obj, t);
    }

    public ConditionalPDGNode(PDGNode node)
    {
        this(node.getNode(), node.getType());
        m_dependents.addAll(node.m_dependents);
        m_backDependents.addAll(node.m_backDependents);
        m_next = node.m_next;
        m_prev = node.m_prev;
    }
}
