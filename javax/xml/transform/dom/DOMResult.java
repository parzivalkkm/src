// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.dom;

import javax.xml.transform.Result;
import org.w3c.dom.Node;

public class DOMResult
    implements Result
{

    public DOMResult()
    {
        node = null;
        nextSibling = null;
        systemId = null;
        setNode(null);
        setNextSibling(null);
        setSystemId(null);
    }

    public DOMResult(Node node1)
    {
        node = null;
        nextSibling = null;
        systemId = null;
        setNode(node1);
        setNextSibling(null);
        setSystemId(null);
    }

    public DOMResult(Node node1, String s)
    {
        node = null;
        nextSibling = null;
        systemId = null;
        setNode(node1);
        setNextSibling(null);
        setSystemId(s);
    }

    public DOMResult(Node node1, Node node2)
    {
        node = null;
        nextSibling = null;
        systemId = null;
        if(node2 != null)
        {
            if(node1 == null)
                throw new IllegalArgumentException("Cannot create a DOMResult when the nextSibling is contained by the \"null\" node.");
            if((node1.compareDocumentPosition(node2) & 0x10) == 0)
                throw new IllegalArgumentException("Cannot create a DOMResult when the nextSibling is not contained by the node.");
        }
        setNode(node1);
        setNextSibling(node2);
        setSystemId(null);
    }

    public DOMResult(Node node1, Node node2, String s)
    {
        node = null;
        nextSibling = null;
        systemId = null;
        if(node2 != null)
        {
            if(node1 == null)
                throw new IllegalArgumentException("Cannot create a DOMResult when the nextSibling is contained by the \"null\" node.");
            if((node1.compareDocumentPosition(node2) & 0x10) == 0)
                throw new IllegalArgumentException("Cannot create a DOMResult when the nextSibling is not contained by the node.");
        }
        setNode(node1);
        setNextSibling(node2);
        setSystemId(s);
    }

    public void setNode(Node node1)
    {
        if(nextSibling != null)
        {
            if(node1 == null)
                throw new IllegalStateException("Cannot create a DOMResult when the nextSibling is contained by the \"null\" node.");
            if((node1.compareDocumentPosition(nextSibling) & 0x10) == 0)
                throw new IllegalArgumentException("Cannot create a DOMResult when the nextSibling is not contained by the node.");
        }
        node = node1;
    }

    public Node getNode()
    {
        return node;
    }

    public void setNextSibling(Node node1)
    {
        if(node1 != null)
        {
            if(node == null)
                throw new IllegalStateException("Cannot create a DOMResult when the nextSibling is contained by the \"null\" node.");
            if((node.compareDocumentPosition(node1) & 0x10) == 0)
                throw new IllegalArgumentException("Cannot create a DOMResult when the nextSibling is not contained by the node.");
        }
        nextSibling = node1;
    }

    public Node getNextSibling()
    {
        return nextSibling;
    }

    public void setSystemId(String s)
    {
        systemId = s;
    }

    public String getSystemId()
    {
        return systemId;
    }

    public static final String FEATURE = "http://javax.xml.transform.dom.DOMResult/feature";
    private Node node;
    private Node nextSibling;
    private String systemId;
}
