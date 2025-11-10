// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseRuleFactory.java

package org.apache.commons.math3.analysis.integration.gauss;

import java.util.Map;
import java.util.TreeMap;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.Pair;

public abstract class BaseRuleFactory
{

    public BaseRuleFactory()
    {
    }

    public Pair getRule(int numberOfPoints)
        throws NotStrictlyPositiveException, DimensionMismatchException
    {
        if(numberOfPoints <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_POINTS, Integer.valueOf(numberOfPoints));
        Pair cached = (Pair)pointsAndWeightsDouble.get(Integer.valueOf(numberOfPoints));
        if(cached == null)
        {
            Pair rule = getRuleInternal(numberOfPoints);
            cached = convertToDouble(rule);
            pointsAndWeightsDouble.put(Integer.valueOf(numberOfPoints), cached);
        }
        return new Pair(((double[])cached.getFirst()).clone(), ((double[])cached.getSecond()).clone());
    }

    protected synchronized Pair getRuleInternal(int numberOfPoints)
        throws DimensionMismatchException
    {
        Pair rule = (Pair)pointsAndWeights.get(Integer.valueOf(numberOfPoints));
        if(rule == null)
        {
            addRule(computeRule(numberOfPoints));
            return getRuleInternal(numberOfPoints);
        } else
        {
            return rule;
        }
    }

    protected void addRule(Pair rule)
        throws DimensionMismatchException
    {
        if(((Number[])rule.getFirst()).length != ((Number[])rule.getSecond()).length)
        {
            throw new DimensionMismatchException(((Number[])rule.getFirst()).length, ((Number[])rule.getSecond()).length);
        } else
        {
            pointsAndWeights.put(Integer.valueOf(((Number[])rule.getFirst()).length), rule);
            return;
        }
    }

    protected abstract Pair computeRule(int i)
        throws DimensionMismatchException;

    private static Pair convertToDouble(Pair rule)
    {
        Number pT[] = (Number[])rule.getFirst();
        Number wT[] = (Number[])rule.getSecond();
        int len = pT.length;
        double pD[] = new double[len];
        double wD[] = new double[len];
        for(int i = 0; i < len; i++)
        {
            pD[i] = pT[i].doubleValue();
            wD[i] = wT[i].doubleValue();
        }

        return new Pair(pD, wD);
    }

    private final Map pointsAndWeights = new TreeMap();
    private final Map pointsAndWeightsDouble = new TreeMap();
}
