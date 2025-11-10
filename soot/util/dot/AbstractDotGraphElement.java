// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDotGraphElement.java

package soot.util.dot;

import java.util.*;

// Referenced classes of package soot.util.dot:
//            DotGraphAttribute, DotGraphUtility

public abstract class AbstractDotGraphElement
{

    public AbstractDotGraphElement()
    {
    }

    public void setAttribute(String id, String value)
    {
        setAttribute(new DotGraphAttribute(id, value));
    }

    public void setAttribute(DotGraphAttribute attr)
    {
        LinkedHashMap attrs = attributes;
        if(attrs == null)
            attributes = attrs = new LinkedHashMap();
        attrs.put(attr.getID(), attr);
    }

    public Collection getAttributes()
    {
        LinkedHashMap attrs = attributes;
        return ((Collection) (attrs != null ? Collections.unmodifiableCollection(attrs.values()) : Collections.emptyList()));
    }

    public DotGraphAttribute getAttribute(String id)
    {
        LinkedHashMap attrs = attributes;
        return attrs != null ? (DotGraphAttribute)attrs.get(id) : null;
    }

    public String getAttributeValue(String id)
    {
        DotGraphAttribute attr = getAttribute(id);
        return attr != null ? attr.getValue() : null;
    }

    public void removeAttribute(String id)
    {
        LinkedHashMap attrs = attributes;
        if(attrs != null)
            attrs.remove(id);
    }

    public void removeAttribute(DotGraphAttribute attr)
    {
        LinkedHashMap attrs = attributes;
        if(attrs != null)
            attrs.remove(attr.getID(), attr);
    }

    public void removeAllAttributes()
    {
        attributes = null;
    }

    public void setLabel(String label)
    {
        label = DotGraphUtility.replaceQuotes(label);
        label = DotGraphUtility.replaceReturns(label);
        setAttribute("label", (new StringBuilder()).append("\"").append(label).append("\"").toString());
    }

    public String getLabel()
    {
        return getAttributeValue("label");
    }

    private LinkedHashMap attributes;
}
