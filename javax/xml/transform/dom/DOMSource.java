// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package javax.xml.transform.dom;

import javax.xml.transform.Source;
import org.w3c.dom.Node;

public class DOMSource
    implements Source
{

    public DOMSource()
    {
    }

    public DOMSource(Node node1)
    {
        setNode(node1);
    }

    public DOMSource(Node node1, String s)
    {
        setNode(node1);
        setSystemId(s);
    }

    public void setNode(Node node1)
    {
        node = node1;
    }

    public Node getNode()
    {
        return node;
    }

    public void setSystemId(String s)
    {
        systemID = s;
    }

    public String getSystemId()
    {
        return systemID;
    }

    private Node node;
    private String systemID;
    public static final String FEATURE = "http://javax.xml.transform.dom.DOMSource/feature";
}
