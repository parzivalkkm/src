// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AXmlNode.java

package soot.jimple.infoflow.android.axml;

import java.util.*;

// Referenced classes of package soot.jimple.infoflow.android.axml:
//            AXmlElement, AXmlAttribute

public class AXmlNode extends AXmlElement
{

    public AXmlNode(String tag, String ns, AXmlNode parent)
    {
        this(tag, ns, parent, null);
    }

    public AXmlNode(String tag, String ns, AXmlNode parent, String text)
    {
        this(tag, ns, parent, true, text);
    }

    public AXmlNode(String tag, String ns, AXmlNode parent, boolean added, String text)
    {
        super(ns, added);
        this.parent = null;
        children = null;
        attributes = null;
        this.tag = tag;
        this.parent = parent;
        if(parent != null)
            parent.addChild(this);
        this.text = text;
    }

    public String getTag()
    {
        return tag;
    }

    public boolean addSiblingBefore(AXmlNode sibling)
    {
        if(parent != null)
        {
            parent.addChild(sibling, parent.getChildren().indexOf(this));
            return true;
        } else
        {
            return false;
        }
    }

    public boolean addSiblingAfter(AXmlNode sibling)
    {
        if(parent != null)
        {
            parent.addChild(sibling, parent.getChildren().indexOf(this) + 1);
            return true;
        } else
        {
            return false;
        }
    }

    public AXmlNode addChild(AXmlNode child)
    {
        if(children == null)
            children = new ArrayList();
        children.add(child);
        return this;
    }

    public AXmlNode addChild(AXmlNode child, int index)
    {
        if(children == null)
            children = new ArrayList();
        children.add(index, child);
        return this;
    }

    public List getChildren()
    {
        if(children == null)
            return Collections.emptyList();
        else
            return new ArrayList(children);
    }

    public List getChildrenWithTag(String tag)
    {
        if(this.children == null)
            return Collections.emptyList();
        ArrayList children = new ArrayList();
        Iterator iterator = this.children.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AXmlNode child = (AXmlNode)iterator.next();
            if(child.getTag().equals(tag))
                children.add(child);
        } while(true);
        return children;
    }

    public AXmlAttribute removeAttribute(String key)
    {
        if(attributes == null)
            return null;
        else
            return (AXmlAttribute)attributes.remove(key);
    }

    public Map getAttributes()
    {
        if(attributes == null)
            return Collections.emptyMap();
        else
            return new HashMap(attributes);
    }

    public boolean hasAttribute(String name)
    {
        if(attributes == null)
            return false;
        else
            return attributes.containsKey(name);
    }

    public AXmlAttribute getAttribute(String name)
    {
        if(attributes == null)
            return null;
        else
            return (AXmlAttribute)attributes.get(name);
    }

    public void addAttribute(AXmlAttribute attr)
    {
        if(attr == null)
            throw new NullPointerException("AXmlAttribute is null");
        if(attributes == null)
            attributes = new HashMap();
        attributes.put(attr.getName(), attr);
    }

    public void addAttribute(String key, String ns, String value)
    {
        addAttribute(new AXmlAttribute(key, value, ns));
    }

    public AXmlNode getParent()
    {
        return parent;
    }

    public void setParent(AXmlNode parent)
    {
        this.parent = parent;
    }

    public String toString()
    {
        String attributes = "";
        if(this.attributes != null)
        {
            for(Iterator iterator = this.attributes.values().iterator(); iterator.hasNext();)
            {
                AXmlAttribute attrNode = (AXmlAttribute)iterator.next();
                attributes = (new StringBuilder()).append(attributes).append(" ").append(attrNode).toString();
            }

        }
        return (new StringBuilder()).append("<").append(tag).append(attributes).append(">").toString();
    }

    public void removeChild(AXmlNode child)
    {
        children.remove(child);
    }

    public String getText()
    {
        return text;
    }

    public void setText(String text)
    {
        this.text = text;
    }

    protected String tag;
    protected String text;
    protected AXmlNode parent;
    ArrayList children;
    Map attributes;
}
