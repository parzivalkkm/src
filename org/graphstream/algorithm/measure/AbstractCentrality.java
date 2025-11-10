// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractCentrality.java

package org.graphstream.algorithm.measure;

import org.graphstream.algorithm.Algorithm;
import org.graphstream.algorithm.NotInitializedException;
import org.graphstream.graph.Graph;
import org.graphstream.graph.Node;

public abstract class AbstractCentrality
    implements Algorithm
{
    public static final class NormalizationMode extends Enum
    {

        public static NormalizationMode[] values()
        {
            return (NormalizationMode[])$VALUES.clone();
        }

        public static NormalizationMode valueOf(String name)
        {
            return (NormalizationMode)Enum.valueOf(org/graphstream/algorithm/measure/AbstractCentrality$NormalizationMode, name);
        }

        public static final NormalizationMode NONE;
        public static final NormalizationMode SUM_IS_1;
        public static final NormalizationMode MAX_1_MIN_0;
        private static final NormalizationMode $VALUES[];

        static 
        {
            NONE = new NormalizationMode("NONE", 0);
            SUM_IS_1 = new NormalizationMode("SUM_IS_1", 1);
            MAX_1_MIN_0 = new NormalizationMode("MAX_1_MIN_0", 2);
            $VALUES = (new NormalizationMode[] {
                NONE, SUM_IS_1, MAX_1_MIN_0
            });
        }

        private NormalizationMode(String s, int i)
        {
            super(s, i);
        }
    }


    protected AbstractCentrality(String attribute, NormalizationMode normalize)
    {
        centralityAttribute = attribute;
        this.normalize = normalize;
    }

    public void init(Graph graph)
    {
        if(graph == null)
        {
            throw new NullPointerException();
        } else
        {
            this.graph = graph;
            return;
        }
    }

    public void compute()
    {
        if(graph == null)
            throw new NotInitializedException(this);
        int count = graph.getNodeCount();
        if(data == null || data.length != count)
            data = new double[count];
        computeCentrality();
        copyValuesTo(centralityAttribute, normalize);
    }

    public void copyValuesTo(String attribute)
    {
        copyValuesTo(attribute, NormalizationMode.NONE);
    }

    public void copyValuesTo(String attribute, NormalizationMode normalize)
    {
        int count = graph.getNodeCount();
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$algorithm$measure$AbstractCentrality$NormalizationMode[];

            static 
            {
                $SwitchMap$org$graphstream$algorithm$measure$AbstractCentrality$NormalizationMode = new int[NormalizationMode.values().length];
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$AbstractCentrality$NormalizationMode[NormalizationMode.SUM_IS_1.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$AbstractCentrality$NormalizationMode[NormalizationMode.MAX_1_MIN_0.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$algorithm$measure$AbstractCentrality$NormalizationMode[NormalizationMode.NONE.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.algorithm.measure.AbstractCentrality.NormalizationMode[normalize.ordinal()])
        {
        default:
            break;

        case 1: // '\001'
            double s = 0.0D;
            for(int idx = 0; idx < count; idx++)
                s += data[idx];

            for(int idx = 0; idx < count; idx++)
                graph.getNode(idx).setAttribute(attribute, new Object[] {
                    Double.valueOf(data[idx] / s)
                });

            break;

        case 2: // '\002'
            double max = data[0];
            double min = max;
            for(int idx = 1; idx < count; idx++)
            {
                max = max >= data[idx] ? max : data[idx];
                min = min <= data[idx] ? min : data[idx];
            }

            for(int idx = 0; idx < count; idx++)
                graph.getNode(idx).setAttribute(attribute, new Object[] {
                    Double.valueOf((data[idx] - min) / (max - min))
                });

            break;

        case 3: // '\003'
            for(int idx = 0; idx < count; idx++)
                graph.getNode(idx).setAttribute(attribute, new Object[] {
                    Double.valueOf(data[idx])
                });

            break;
        }
    }

    public String getCentralityAttribute()
    {
        return centralityAttribute;
    }

    public void setCentralityAttribute(String centralityAttribute)
    {
        this.centralityAttribute = centralityAttribute;
    }

    public NormalizationMode getNormalizationMode()
    {
        return normalize;
    }

    public void setNormalizationMode(NormalizationMode normalize)
    {
        this.normalize = normalize;
    }

    protected abstract void computeCentrality();

    protected String centralityAttribute;
    protected NormalizationMode normalize;
    protected double data[];
    protected Graph graph;
}
