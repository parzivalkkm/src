// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Frequency.java

package org.apache.commons.math3.stat;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.*;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathUtils;

public class Frequency
    implements Serializable
{
    private static class NaturalComparator
        implements Comparator, Serializable
    {

        public int compare(Comparable o1, Comparable o2)
        {
            return o1.compareTo(o2);
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Comparable)x0, (Comparable)x1);
        }

        private static final long serialVersionUID = 0xca8a423a4905a434L;

        private NaturalComparator()
        {
        }

    }


    public Frequency()
    {
        freqTable = new TreeMap();
    }

    public Frequency(Comparator comparator)
    {
        freqTable = new TreeMap(comparator);
    }

    public String toString()
    {
        NumberFormat nf = NumberFormat.getPercentInstance();
        StringBuilder outBuffer = new StringBuilder();
        outBuffer.append("Value \t Freq. \t Pct. \t Cum Pct. \n");
        for(Iterator iter = freqTable.keySet().iterator(); iter.hasNext(); outBuffer.append('\n'))
        {
            Comparable value = (Comparable)iter.next();
            outBuffer.append(value);
            outBuffer.append('\t');
            outBuffer.append(getCount(value));
            outBuffer.append('\t');
            outBuffer.append(nf.format(getPct(value)));
            outBuffer.append('\t');
            outBuffer.append(nf.format(getCumPct(value)));
        }

        return outBuffer.toString();
    }

    public void addValue(Comparable v)
        throws MathIllegalArgumentException
    {
        incrementValue(v, 1L);
    }

    public void addValue(int v)
        throws MathIllegalArgumentException
    {
        addValue(((Comparable) (Long.valueOf(v))));
    }

    public void addValue(long v)
        throws MathIllegalArgumentException
    {
        addValue(((Comparable) (Long.valueOf(v))));
    }

    public void addValue(char v)
        throws MathIllegalArgumentException
    {
        addValue(((Comparable) (Character.valueOf(v))));
    }

    public void incrementValue(Comparable v, long increment)
        throws MathIllegalArgumentException
    {
        Comparable obj = v;
        if(v instanceof Integer)
            obj = Long.valueOf(((Integer)v).longValue());
        try
        {
            Long count = (Long)freqTable.get(obj);
            if(count == null)
                freqTable.put(obj, Long.valueOf(increment));
            else
                freqTable.put(obj, Long.valueOf(count.longValue() + increment));
        }
        catch(ClassCastException ex)
        {
            throw new MathIllegalArgumentException(LocalizedFormats.INSTANCES_NOT_COMPARABLE_TO_EXISTING_VALUES, new Object[] {
                v.getClass().getName()
            });
        }
    }

    public void incrementValue(int v, long increment)
        throws MathIllegalArgumentException
    {
        incrementValue(((Comparable) (Long.valueOf(v))), increment);
    }

    public void incrementValue(long v, long increment)
        throws MathIllegalArgumentException
    {
        incrementValue(((Comparable) (Long.valueOf(v))), increment);
    }

    public void incrementValue(char v, long increment)
        throws MathIllegalArgumentException
    {
        incrementValue(((Comparable) (Character.valueOf(v))), increment);
    }

    public void clear()
    {
        freqTable.clear();
    }

    public Iterator valuesIterator()
    {
        return freqTable.keySet().iterator();
    }

    public Iterator entrySetIterator()
    {
        return freqTable.entrySet().iterator();
    }

    public long getSumFreq()
    {
        long result = 0L;
        for(Iterator iterator = freqTable.values().iterator(); iterator.hasNext();)
            result += ((Long)iterator.next()).longValue();

        return result;
    }

    public long getCount(Comparable v)
    {
        if(v instanceof Integer)
            return getCount(((Integer)v).longValue());
        long result = 0L;
        try
        {
            Long count = (Long)freqTable.get(v);
            if(count != null)
                result = count.longValue();
        }
        catch(ClassCastException ex) { }
        return result;
    }

    public long getCount(int v)
    {
        return getCount(((Comparable) (Long.valueOf(v))));
    }

    public long getCount(long v)
    {
        return getCount(((Comparable) (Long.valueOf(v))));
    }

    public long getCount(char v)
    {
        return getCount(((Comparable) (Character.valueOf(v))));
    }

    public int getUniqueCount()
    {
        return freqTable.keySet().size();
    }

    public double getPct(Comparable v)
    {
        long sumFreq = getSumFreq();
        if(sumFreq == 0L)
            return (0.0D / 0.0D);
        else
            return (double)getCount(v) / (double)sumFreq;
    }

    public double getPct(int v)
    {
        return getPct(((Comparable) (Long.valueOf(v))));
    }

    public double getPct(long v)
    {
        return getPct(((Comparable) (Long.valueOf(v))));
    }

    public double getPct(char v)
    {
        return getPct(((Comparable) (Character.valueOf(v))));
    }

    public long getCumFreq(Comparable v)
    {
        if(getSumFreq() == 0L)
            return 0L;
        if(v instanceof Integer)
            return getCumFreq(((Integer)v).longValue());
        Comparator c = freqTable.comparator();
        if(c == null)
            c = new NaturalComparator();
        long result = 0L;
        try
        {
            Long value = (Long)freqTable.get(v);
            if(value != null)
                result = value.longValue();
        }
        catch(ClassCastException ex)
        {
            return result;
        }
        if(c.compare(v, freqTable.firstKey()) < 0)
            return 0L;
        if(c.compare(v, freqTable.lastKey()) >= 0)
            return getSumFreq();
        for(Iterator values = valuesIterator(); values.hasNext();)
        {
            Comparable nextValue = (Comparable)values.next();
            if(c.compare(v, nextValue) > 0)
                result += getCount(nextValue);
            else
                return result;
        }

        return result;
    }

    public long getCumFreq(int v)
    {
        return getCumFreq(((Comparable) (Long.valueOf(v))));
    }

    public long getCumFreq(long v)
    {
        return getCumFreq(((Comparable) (Long.valueOf(v))));
    }

    public long getCumFreq(char v)
    {
        return getCumFreq(((Comparable) (Character.valueOf(v))));
    }

    public double getCumPct(Comparable v)
    {
        long sumFreq = getSumFreq();
        if(sumFreq == 0L)
            return (0.0D / 0.0D);
        else
            return (double)getCumFreq(v) / (double)sumFreq;
    }

    public double getCumPct(int v)
    {
        return getCumPct(((Comparable) (Long.valueOf(v))));
    }

    public double getCumPct(long v)
    {
        return getCumPct(((Comparable) (Long.valueOf(v))));
    }

    public double getCumPct(char v)
    {
        return getCumPct(((Comparable) (Character.valueOf(v))));
    }

    public List getMode()
    {
        long mostPopular = 0L;
        Iterator i$ = freqTable.values().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Long l = (Long)i$.next();
            long frequency = l.longValue();
            if(frequency > mostPopular)
                mostPopular = frequency;
        } while(true);
        List modeList = new ArrayList();
        Iterator i$ = freqTable.entrySet().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            java.util.Map.Entry ent = (java.util.Map.Entry)i$.next();
            long frequency = ((Long)ent.getValue()).longValue();
            if(frequency == mostPopular)
                modeList.add(ent.getKey());
        } while(true);
        return modeList;
    }

    public void merge(Frequency other)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(other, LocalizedFormats.NULL_NOT_ALLOWED, new Object[0]);
        java.util.Map.Entry entry;
        for(Iterator iter = other.entrySetIterator(); iter.hasNext(); incrementValue((Comparable)entry.getKey(), ((Long)entry.getValue()).longValue()))
            entry = (java.util.Map.Entry)iter.next();

    }

    public void merge(Collection others)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(others, LocalizedFormats.NULL_NOT_ALLOWED, new Object[0]);
        Frequency freq;
        for(Iterator i$ = others.iterator(); i$.hasNext(); merge(freq))
            freq = (Frequency)i$.next();

    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (freqTable != null ? freqTable.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof Frequency))
            return false;
        Frequency other = (Frequency)obj;
        if(freqTable == null)
        {
            if(other.freqTable != null)
                return false;
        } else
        if(!freqTable.equals(other.freqTable))
            return false;
        return true;
    }

    private static final long serialVersionUID = 0xcaa1bb14e2cd5a31L;
    private final TreeMap freqTable;
}
