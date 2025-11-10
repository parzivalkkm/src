// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlHandler.java

package soot.jimple.infoflow.android.axml;

import java.io.*;
import java.util.*;
import pxb.android.axml.AxmlWriter;
import pxb.android.axml.NodeVisitor;
import soot.*;
import soot.jimple.infoflow.android.axml.parsers.AXML20Parser;
import soot.jimple.infoflow.android.axml.parsers.IBinaryXMLFileParser;
import soot.tagkit.IntegerConstantValueTag;
import soot.tagkit.Tag;

// Referenced classes of package soot.jimple.infoflow.android.axml:
//            AXmlNamespace, AXmlAttribute, AXmlNode, AXmlDocument

public class AXmlHandler
{

    public AXmlHandler(InputStream aXmlIs)
        throws IOException
    {
        this(aXmlIs, ((IBinaryXMLFileParser) (new AXML20Parser())));
    }

    public AXmlHandler(InputStream aXmlIs, IBinaryXMLFileParser parser)
        throws IOException
    {
        if(aXmlIs == null)
            throw new RuntimeException("NULL input stream for AXmlHandler");
        BufferedInputStream buffer = new BufferedInputStream(aXmlIs);
        List chunks = new ArrayList();
        int bytesRead = 0;
        do
        {
            if(aXmlIs.available() <= 0)
                break;
            byte nextChunk[] = new byte[aXmlIs.available()];
            int chunkSize = buffer.read(nextChunk);
            if(chunkSize < 0)
                break;
            chunks.add(nextChunk);
            bytesRead += chunkSize;
        } while(true);
        xml = new byte[bytesRead];
        int bytesCopied = 0;
        for(Iterator iterator = chunks.iterator(); iterator.hasNext();)
        {
            byte chunk[] = (byte[])iterator.next();
            int toCopy = Math.min(chunk.length, bytesRead - bytesCopied);
            System.arraycopy(chunk, 0, xml, bytesCopied, toCopy);
            bytesCopied += toCopy;
        }

        parser.parseFile(xml);
        this.parser = parser;
    }

    public AXmlDocument getDocument()
    {
        return parser.getDocument();
    }

    public List getNodesWithTag(String tag)
    {
        return parser.getNodesWithTag(tag);
    }

    public byte[] toByteArray()
    {
        try
        {
            AxmlWriter aw = new AxmlWriter();
            AXmlNamespace ns;
            for(Iterator iterator = getDocument().getNamespaces().iterator(); iterator.hasNext(); aw.ns(ns.getPrefix(), ns.getUri(), ns.getLine()))
                ns = (AXmlNamespace)iterator.next();

            writeNode(aw, getDocument().getRootNode());
            return aw.toByteArray();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        return null;
    }

    public static int getAttributeResourceId(String name)
    {
        if(name.equals("name"))
            return 0x1010003;
        if(name.equals("maxSdkVersion"))
            return 0x1010271;
        if(name.equals("minSdkVersion"))
            return 0x101020c;
        if(name.equals("onClick"))
            return 0x101026f;
        SootClass rClass = Scene.v().forceResolve("android.R$attr", 3);
        if(!rClass.declaresFieldByName(name))
            return -1;
        SootField idField = rClass.getFieldByName(name);
        for(Iterator iterator = idField.getTags().iterator(); iterator.hasNext();)
        {
            Tag t = (Tag)iterator.next();
            if(t instanceof IntegerConstantValueTag)
            {
                IntegerConstantValueTag cvt = (IntegerConstantValueTag)t;
                return cvt.getIntValue();
            }
        }

        return -1;
    }

    private void writeNode(NodeVisitor parentNodeVisitor, AXmlNode node)
    {
        NodeVisitor childNodeVisitor = parentNodeVisitor.child(node.getNamespace(), node.getTag());
        if(!node.isIncluded())
            return;
        AXmlAttribute attr;
        String namespace;
        int resourceId;
        int attrType;
        for(Iterator iterator = node.getAttributes().values().iterator(); iterator.hasNext(); childNodeVisitor.attr(namespace, attr.getName(), resourceId, attrType, attr.getValue()))
        {
            attr = (AXmlAttribute)iterator.next();
            namespace = attr.getNamespace();
            if(namespace != null && namespace.isEmpty())
                namespace = null;
            resourceId = attr.getResourceId();
            if(resourceId < 0 && !node.getTag().equals("manifest"))
                resourceId = getAttributeResourceId(attr.getName());
            attrType = attr.getAttributeType();
            if(attrType < 0)
                attrType = attr.getType();
        }

        AXmlNode child;
        for(Iterator iterator1 = node.getChildren().iterator(); iterator1.hasNext(); writeNode(childNodeVisitor, child))
            child = (AXmlNode)iterator1.next();

        childNodeVisitor.end();
    }

    public String toString()
    {
        return toString(getDocument().getRootNode(), 0);
    }

    protected String toString(AXmlNode node, int depth)
    {
        StringBuilder sb = new StringBuilder();
        StringBuilder padding = new StringBuilder();
        for(int i = 0; i < depth; i++)
            padding.append("\t");

        sb.append(padding).append(node.getTag());
        AXmlAttribute attr;
        for(Iterator iterator = node.getAttributes().values().iterator(); iterator.hasNext(); sb.append("\n").append(padding).append("- ").append(attr.getName()).append(": ").append(attr.getValue()))
            attr = (AXmlAttribute)iterator.next();

        AXmlNode n;
        for(Iterator iterator1 = node.getChildren().iterator(); iterator1.hasNext(); sb.append("\n").append(toString(n, depth + 1)))
            n = (AXmlNode)iterator1.next();

        return sb.toString();
    }

    public static final String ANDROID_NAMESPACE = "http://schemas.android.com/apk/res/android";
    protected byte xml[];
    protected final IBinaryXMLFileParser parser;
    private static final int resId_maxSdkVersion = 0x1010271;
    private static final int resId_minSdkVersion = 0x101020c;
    private static final int resId_name = 0x1010003;
    private static final int resId_onClick = 0x101026f;
}
