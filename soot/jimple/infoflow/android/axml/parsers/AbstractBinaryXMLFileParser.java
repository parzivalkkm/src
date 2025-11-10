// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBinaryXMLFileParser.java

package soot.jimple.infoflow.android.axml.parsers;

import java.util.*;
import soot.jimple.infoflow.android.axml.AXmlDocument;
import soot.jimple.infoflow.android.axml.AXmlNode;

// Referenced classes of package soot.jimple.infoflow.android.axml.parsers:
//            IBinaryXMLFileParser

public abstract class AbstractBinaryXMLFileParser
    implements IBinaryXMLFileParser
{

    public AbstractBinaryXMLFileParser()
    {
        nodesWithTag = new HashMap();
        document = new AXmlDocument();
    }

    protected void addPointer(String tag, AXmlNode node)
    {
        if(!nodesWithTag.containsKey(tag))
            nodesWithTag.put(tag, new ArrayList());
        ((ArrayList)nodesWithTag.get(tag)).add(node);
    }

    public AXmlDocument getDocument()
    {
        return document;
    }

    public List getNodesWithTag(String tag)
    {
        if(nodesWithTag.containsKey(tag))
            return new ArrayList((Collection)nodesWithTag.get(tag));
        else
            return Collections.emptyList();
    }

    protected HashMap nodesWithTag;
    protected AXmlDocument document;
}
