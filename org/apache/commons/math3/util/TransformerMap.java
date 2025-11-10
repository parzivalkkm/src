// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformerMap.java

package org.apache.commons.math3.util;

import java.io.Serializable;
import java.util.*;
import org.apache.commons.math3.exception.MathIllegalArgumentException;

// Referenced classes of package org.apache.commons.math3.util:
//            DefaultTransformer, NumberTransformer

public class TransformerMap
    implements NumberTransformer, Serializable
{

    public TransformerMap()
    {
        defaultTransformer = null;
        map = null;
        map = new HashMap();
        defaultTransformer = new DefaultTransformer();
    }

    public boolean containsClass(Class key)
    {
        return map.containsKey(key);
    }

    public boolean containsTransformer(NumberTransformer value)
    {
        return map.containsValue(value);
    }

    public NumberTransformer getTransformer(Class key)
    {
        return (NumberTransformer)map.get(key);
    }

    public NumberTransformer putTransformer(Class key, NumberTransformer transformer)
    {
        return (NumberTransformer)map.put(key, transformer);
    }

    public NumberTransformer removeTransformer(Class key)
    {
        return (NumberTransformer)map.remove(key);
    }

    public void clear()
    {
        map.clear();
    }

    public Set classes()
    {
        return map.keySet();
    }

    public Collection transformers()
    {
        return map.values();
    }

    public double transform(Object o)
        throws MathIllegalArgumentException
    {
        double value = (0.0D / 0.0D);
        if((o instanceof Number) || (o instanceof String))
        {
            value = defaultTransformer.transform(o);
        } else
        {
            NumberTransformer trans = getTransformer(o.getClass());
            if(trans != null)
                value = trans.transform(o);
        }
        return value;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof TransformerMap)
        {
            TransformerMap rhs = (TransformerMap)other;
            if(!defaultTransformer.equals(rhs.defaultTransformer))
                return false;
            if(map.size() != rhs.map.size())
                return false;
            for(Iterator i$ = map.entrySet().iterator(); i$.hasNext();)
            {
                java.util.Map.Entry entry = (java.util.Map.Entry)i$.next();
                if(!((NumberTransformer)entry.getValue()).equals(rhs.map.get(entry.getKey())))
                    return false;
            }

            return true;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        int hash = defaultTransformer.hashCode();
        for(Iterator i$ = map.values().iterator(); i$.hasNext();)
        {
            NumberTransformer t = (NumberTransformer)i$.next();
            hash = hash * 31 + t.hashCode();
        }

        return hash;
    }

    private static final long serialVersionUID = 0x3fe9605bd703368aL;
    private NumberTransformer defaultTransformer;
    private Map map;
}
