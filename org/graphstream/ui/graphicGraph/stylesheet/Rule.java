// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Rule.java

package org.graphstream.ui.graphicGraph.stylesheet;

import java.util.HashSet;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            Style, Selector

public class Rule
{

    protected Rule()
    {
    }

    public Rule(Selector selector)
    {
        this.selector = selector;
    }

    public Rule(Selector selector, Rule parent)
    {
        this.selector = selector;
        style = new Style(parent);
    }

    public Style getStyle()
    {
        return style;
    }

    public HashSet getGroups()
    {
        return groups;
    }

    public boolean matchId(String identifier)
    {
        String ident = selector.getId();
        if(ident != null)
            return ident.equals(identifier);
        else
            return false;
    }

    public void setStyle(Style style)
    {
        this.style = style;
    }

    public void addGroup(String groupId)
    {
        if(groups == null)
            groups = new HashSet();
        groups.add(groupId);
    }

    public void removeGroup(String groupId)
    {
        if(groups != null)
            groups.remove(groupId);
    }

    public String toString()
    {
        return toString(-1);
    }

    public String toString(int level)
    {
        StringBuilder builder = new StringBuilder();
        String prefix = "";
        if(level > 0)
        {
            for(int i = 0; i < level; i++)
                prefix = (new StringBuilder()).append(prefix).append("    ").toString();

        }
        builder.append(prefix);
        builder.append(selector.toString());
        builder.append(style.toString(level + 1));
        return builder.toString();
    }

    public Selector selector;
    public Style style;
    public HashSet groups;
}
