// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlDocument.java

package soot.jimple.infoflow.android.axml;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.android.axml:
//            AXmlNamespace, AXmlNode

public class AXmlDocument
{

    public AXmlDocument()
    {
        namespaces = null;
    }

    public AXmlNode getRootNode()
    {
        return rootNode;
    }

    public void setRootNode(AXmlNode rootNode)
    {
        this.rootNode = rootNode;
    }

    public void addNamespace(AXmlNamespace ns)
    {
        if(ns.getUri() == null || ns.getUri().isEmpty())
            return;
        if(namespaces == null)
            namespaces = new HashMap();
        namespaces.put(ns.getPrefix(), ns);
    }

    public Collection getNamespaces()
    {
        return namespaces.values();
    }

    private AXmlNode rootNode;
    Map namespaces;
}
