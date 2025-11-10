// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractPieLabelDistributor.java

package org.jfree.chart.plot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package org.jfree.chart.plot:
//            PieLabelRecord

public abstract class AbstractPieLabelDistributor
    implements Serializable
{

    public AbstractPieLabelDistributor()
    {
        labels = new ArrayList();
    }

    public PieLabelRecord getPieLabelRecord(int index)
    {
        return (PieLabelRecord)labels.get(index);
    }

    public void addPieLabelRecord(PieLabelRecord record)
    {
        if(record == null)
        {
            throw new IllegalArgumentException("Null 'record' argument.");
        } else
        {
            labels.add(record);
            return;
        }
    }

    public int getItemCount()
    {
        return labels.size();
    }

    public void clear()
    {
        labels.clear();
    }

    public abstract void distributeLabels(double d, double d1);

    protected List labels;
}
