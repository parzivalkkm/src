// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NameBuilder.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.util.QNameMap;
import java.util.*;
import javax.xml.namespace.QName;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            Name, NameList

public final class NameBuilder
{

    public NameBuilder()
    {
        uriIndexMap = new HashMap();
        nonDefaultableNsUris = new HashSet();
        localNameIndexMap = new HashMap();
        elementQNameIndexMap = new QNameMap();
        attributeQNameIndexMap = new QNameMap();
    }

    public Name createElementName(QName name)
    {
        return createElementName(name.getNamespaceURI(), name.getLocalPart());
    }

    public Name createElementName(String nsUri, String localName)
    {
        return createName(nsUri, localName, false, elementQNameIndexMap);
    }

    public Name createAttributeName(QName name)
    {
        return createAttributeName(name.getNamespaceURI(), name.getLocalPart());
    }

    public Name createAttributeName(String nsUri, String localName)
    {
        if(!$assertionsDisabled && nsUri.intern() != nsUri)
            throw new AssertionError();
        if(!$assertionsDisabled && localName.intern() != localName)
            throw new AssertionError();
        if(nsUri.length() == 0)
        {
            return new Name(allocIndex(attributeQNameIndexMap, "", localName), -1, nsUri, allocIndex(localNameIndexMap, localName), localName, true);
        } else
        {
            nonDefaultableNsUris.add(nsUri);
            return createName(nsUri, localName, true, attributeQNameIndexMap);
        }
    }

    private Name createName(String nsUri, String localName, boolean isAttribute, QNameMap map)
    {
        if(!$assertionsDisabled && nsUri.intern() != nsUri)
            throw new AssertionError();
        if(!$assertionsDisabled && localName.intern() != localName)
            throw new AssertionError();
        else
            return new Name(allocIndex(map, nsUri, localName), allocIndex(uriIndexMap, nsUri), nsUri, allocIndex(localNameIndexMap, localName), localName, isAttribute);
    }

    private int allocIndex(Map map, String str)
    {
        Integer i = (Integer)map.get(str);
        if(i == null)
        {
            i = Integer.valueOf(map.size());
            map.put(str, i);
        }
        return i.intValue();
    }

    private int allocIndex(QNameMap map, String nsUri, String localName)
    {
        Integer i = (Integer)map.get(nsUri, localName);
        if(i == null)
        {
            i = Integer.valueOf(map.size());
            map.put(nsUri, localName, i);
        }
        return i.intValue();
    }

    public NameList conclude()
    {
        boolean nsUriCannotBeDefaulted[] = new boolean[uriIndexMap.size()];
        for(Iterator iterator = uriIndexMap.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            nsUriCannotBeDefaulted[((Integer)e.getValue()).intValue()] = nonDefaultableNsUris.contains(e.getKey());
        }

        NameList r = new NameList(list(uriIndexMap), nsUriCannotBeDefaulted, list(localNameIndexMap), elementQNameIndexMap.size(), attributeQNameIndexMap.size());
        uriIndexMap = null;
        localNameIndexMap = null;
        return r;
    }

    private String[] list(Map map)
    {
        String r[] = new String[map.size()];
        for(Iterator iterator = map.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)iterator.next();
            r[((Integer)e.getValue()).intValue()] = (String)e.getKey();
        }

        return r;
    }

    private Map uriIndexMap;
    private Set nonDefaultableNsUris;
    private Map localNameIndexMap;
    private QNameMap elementQNameIndexMap;
    private QNameMap attributeQNameIndexMap;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/NameBuilder.desiredAssertionStatus();

}
