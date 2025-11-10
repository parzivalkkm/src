// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopedPDGNode.java

package soot.toolkits.graph.pdg;


// Referenced classes of package soot.toolkits.graph.pdg:
//            PDGNode, Region

public class LoopedPDGNode extends PDGNode
{

    public LoopedPDGNode(Region obj, PDGNode.Type t, PDGNode c)
    {
        super(obj, t);
        m_header = null;
        m_body = null;
        m_header = c;
    }

    public PDGNode getHeader()
    {
        return m_header;
    }

    public void setBody(PDGNode b)
    {
        m_body = b;
    }

    public PDGNode getBody()
    {
        return m_body;
    }

    protected PDGNode m_header;
    protected PDGNode m_body;
}
