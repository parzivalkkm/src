// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PieLabelDistributor.java

package org.jfree.chart.plot;

import java.util.Collections;
import java.util.List;

// Referenced classes of package org.jfree.chart.plot:
//            AbstractPieLabelDistributor, PieLabelRecord

public class PieLabelDistributor extends AbstractPieLabelDistributor
{

    public PieLabelDistributor(int labelCount)
    {
        minGap = 4D;
    }

    public void distributeLabels(double minY, double height)
    {
        sort();
        if(isOverlap())
            adjustDownwards(minY, height);
        if(isOverlap())
            adjustUpwards(minY, height);
        if(isOverlap())
            spreadEvenly(minY, height);
    }

    private boolean isOverlap()
    {
        double y = 0.0D;
        for(int i = 0; i < labels.size(); i++)
        {
            PieLabelRecord plr = getPieLabelRecord(i);
            if(y > plr.getLowerY())
                return true;
            y = plr.getUpperY();
        }

        return false;
    }

    protected void adjustInwards()
    {
        int lower = 0;
        for(int upper = labels.size() - 1; upper > lower; upper--)
        {
            if(lower < upper - 1)
            {
                PieLabelRecord r0 = getPieLabelRecord(lower);
                PieLabelRecord r1 = getPieLabelRecord(lower + 1);
                if(r1.getLowerY() < r0.getUpperY())
                {
                    double adjust = (r0.getUpperY() - r1.getLowerY()) + minGap;
                    r1.setAllocatedY(r1.getAllocatedY() + adjust);
                }
            }
            PieLabelRecord r2 = getPieLabelRecord(upper - 1);
            PieLabelRecord r3 = getPieLabelRecord(upper);
            if(r2.getUpperY() > r3.getLowerY())
            {
                double adjust = (r2.getUpperY() - r3.getLowerY()) + minGap;
                r3.setAllocatedY(r3.getAllocatedY() + adjust);
            }
            lower++;
        }

    }

    protected void adjustDownwards(double minY, double height)
    {
        for(int i = 0; i < labels.size() - 1; i++)
        {
            PieLabelRecord record0 = getPieLabelRecord(i);
            PieLabelRecord record1 = getPieLabelRecord(i + 1);
            if(record1.getLowerY() < record0.getUpperY())
                record1.setAllocatedY(Math.min((minY + height) - record1.getLabelHeight() / 2D, record0.getUpperY() + minGap + record1.getLabelHeight() / 2D));
        }

    }

    protected void adjustUpwards(double minY, double height)
    {
        for(int i = labels.size() - 1; i > 0; i--)
        {
            PieLabelRecord record0 = getPieLabelRecord(i);
            PieLabelRecord record1 = getPieLabelRecord(i - 1);
            if(record1.getUpperY() > record0.getLowerY())
                record1.setAllocatedY(Math.max(minY + record1.getLabelHeight() / 2D, record0.getLowerY() - minGap - record1.getLabelHeight() / 2D));
        }

    }

    protected void spreadEvenly(double minY, double height)
    {
        double y = minY;
        double sumOfLabelHeights = 0.0D;
        for(int i = 0; i < labels.size(); i++)
            sumOfLabelHeights += getPieLabelRecord(i).getLabelHeight();

        double gap = height - sumOfLabelHeights;
        if(labels.size() > 1)
            gap /= labels.size() - 1;
        for(int i = 0; i < labels.size(); i++)
        {
            PieLabelRecord record = getPieLabelRecord(i);
            y += record.getLabelHeight() / 2D;
            record.setAllocatedY(y);
            y = y + record.getLabelHeight() / 2D + gap;
        }

    }

    public void sort()
    {
        Collections.sort(labels);
    }

    public String toString()
    {
        StringBuffer result = new StringBuffer();
        for(int i = 0; i < labels.size(); i++)
            result.append(getPieLabelRecord(i).toString()).append("\n");

        return result.toString();
    }

    private double minGap;
}
