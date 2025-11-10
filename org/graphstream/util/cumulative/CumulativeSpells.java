// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CumulativeSpells.java

package org.graphstream.util.cumulative;

import java.util.LinkedList;

public class CumulativeSpells
{
    public static class Spell
    {

        public double getStartDate()
        {
            return start;
        }

        public double getEndDate()
        {
            return end;
        }

        public boolean isStartOpen()
        {
            return startOpen;
        }

        public boolean isEndOpen()
        {
            return endOpen;
        }

        public boolean isStarted()
        {
            return !Double.isNaN(start);
        }

        public boolean isEnded()
        {
            return closed;
        }

        public void setStartOpen(boolean open)
        {
            startOpen = open;
        }

        public void setEndOpen(boolean open)
        {
            endOpen = open;
        }

        public Object getAttachedData()
        {
            return data;
        }

        public void setAttachedData(Object data)
        {
            this.data = data;
        }

        public String toString()
        {
            String str = "";
            if(isStarted())
            {
                str = (new StringBuilder()).append(str).append(isStartOpen() ? "]" : "[").toString();
                str = (new StringBuilder()).append(str).append(start).append("; ").toString();
            } else
            {
                str = (new StringBuilder()).append(str).append("[...; ").toString();
            }
            if(isEnded())
            {
                str = (new StringBuilder()).append(str).append(end).toString();
                str = (new StringBuilder()).append(str).append(isEndOpen() ? "[" : "]").toString();
            } else
            {
                str = (new StringBuilder()).append(str).append("...]").toString();
            }
            return str;
        }

        private double start;
        private double end;
        private boolean startOpen;
        private boolean endOpen;
        private boolean closed;
        private Object data;




        public Spell(double start, boolean startOpen, double end, boolean endOpen)
        {
            this.start = start;
            this.startOpen = startOpen;
            this.end = end;
            this.endOpen = endOpen;
            closed = false;
        }

        public Spell(double start, double end)
        {
            this(start, false, end, false);
        }

        public Spell(double start)
        {
            this(start, false, start, false);
        }
    }


    public CumulativeSpells()
    {
        spells = new LinkedList();
        currentDate = (0.0D / 0.0D);
    }

    public Spell startSpell(double date)
    {
        Spell s = new Spell(date);
        spells.add(s);
        return s;
    }

    public void updateCurrentSpell(double date)
    {
        if(spells.size() > 0 && !Double.isNaN(currentDate))
        {
            Spell s = (Spell)spells.getLast();
            if(!s.closed)
                s.end = currentDate;
        }
        currentDate = date;
    }

    public Spell closeSpell()
    {
        if(spells.size() > 0)
        {
            Spell s = (Spell)spells.getLast();
            if(!s.closed)
            {
                s.closed = true;
                return s;
            }
        }
        return null;
    }

    public Spell getCurrentSpell()
    {
        Spell s = (Spell)spells.getLast();
        if(s == null)
            return null;
        else
            return s.closed ? null : s;
    }

    public Spell getSpell(int i)
    {
        return (Spell)spells.get(i);
    }

    public int getSpellCount()
    {
        return spells.size();
    }

    public Spell getOrCreateSpell(double date)
    {
        Spell s = getCurrentSpell();
        if(s == null)
            s = startSpell(date);
        return s;
    }

    public boolean isEternal()
    {
        return spells.size() == 1 && !((Spell)spells.get(0)).isStarted() && !((Spell)spells.get(0)).isEnded();
    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append("{");
        for(int i = 0; i < spells.size(); i++)
        {
            if(i > 0)
                buffer.append(", ");
            buffer.append(((Spell)spells.get(i)).toString());
        }

        buffer.append("}");
        return buffer.toString();
    }

    LinkedList spells;
    double currentDate;
}
