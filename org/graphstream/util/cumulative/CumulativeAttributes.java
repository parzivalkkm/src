// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CumulativeAttributes.java

package org.graphstream.util.cumulative;

import java.util.*;

// Referenced classes of package org.graphstream.util.cumulative:
//            CumulativeSpells

public class CumulativeAttributes
{

    public CumulativeAttributes(double date)
    {
        data = new HashMap();
    }

    public Object get(String key)
    {
        CumulativeSpells o = (CumulativeSpells)data.get(key);
        if(o != null)
        {
            CumulativeSpells.Spell s = o.getCurrentSpell();
            return s != null ? s.getAttachedData() : null;
        } else
        {
            return null;
        }
    }

    public Object getAny(String key)
    {
        CumulativeSpells o = (CumulativeSpells)data.get(key);
        if(o != null)
        {
            CumulativeSpells.Spell s = o.getSpell(0);
            return s != null ? s.getAttachedData() : null;
        } else
        {
            return null;
        }
    }

    public Iterable getAttributes()
    {
        return data.keySet();
    }

    public Iterable getAttributeSpells(String key)
    {
        CumulativeSpells o = (CumulativeSpells)data.get(key);
        if(o != null)
            return Collections.unmodifiableList(o.spells);
        else
            return Collections.EMPTY_LIST;
    }

    public int getAttributesCount()
    {
        return data.size();
    }

    public void set(String key, Object value)
    {
        CumulativeSpells spells = (CumulativeSpells)data.get(key);
        if(spells == null)
        {
            spells = new CumulativeSpells();
            data.put(key, spells);
        }
        CumulativeSpells.Spell s = spells.closeSpell();
        if(s != null)
            s.setEndOpen(true);
        s = spells.startSpell(date);
        s.setAttachedData(value);
    }

    public void remove(String key)
    {
        CumulativeSpells spells = (CumulativeSpells)data.get(key);
        if(spells == null)
        {
            return;
        } else
        {
            spells.closeSpell();
            return;
        }
    }

    public void remove()
    {
        CumulativeSpells spells;
        for(Iterator i$ = data.values().iterator(); i$.hasNext(); spells.closeSpell())
            spells = (CumulativeSpells)i$.next();

    }

    public void updateDate(double date)
    {
        this.date = date;
        CumulativeSpells spells;
        for(Iterator i$ = data.values().iterator(); i$.hasNext(); spells.updateCurrentSpell(date))
            spells = (CumulativeSpells)i$.next();

    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("(");
        String key;
        for(Iterator i$ = data.keySet().iterator(); i$.hasNext(); buffer.append(key).append(":").append(data.get(key)))
            key = (String)i$.next();

        buffer.append(")");
        return buffer.toString();
    }

    boolean nullAttributesAreErrors;
    HashMap data;
    double date;
}
