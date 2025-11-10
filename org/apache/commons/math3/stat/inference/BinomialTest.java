// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinomialTest.java

package org.apache.commons.math3.stat.inference;

import org.apache.commons.math3.distribution.BinomialDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.stat.inference:
//            AlternativeHypothesis

public class BinomialTest
{

    public BinomialTest()
    {
    }

    public boolean binomialTest(int numberOfTrials, int numberOfSuccesses, double probability, AlternativeHypothesis alternativeHypothesis, double alpha)
    {
        double pValue = binomialTest(numberOfTrials, numberOfSuccesses, probability, alternativeHypothesis);
        return pValue < alpha;
    }

    public double binomialTest(int numberOfTrials, int numberOfSuccesses, double probability, AlternativeHypothesis alternativeHypothesis)
    {
        if(numberOfTrials < 0)
            throw new NotPositiveException(Integer.valueOf(numberOfTrials));
        if(numberOfSuccesses < 0)
            throw new NotPositiveException(Integer.valueOf(numberOfSuccesses));
        if(probability < 0.0D || probability > 1.0D)
            throw new OutOfRangeException(Double.valueOf(probability), Integer.valueOf(0), Integer.valueOf(1));
        if(numberOfTrials < numberOfSuccesses)
            throw new MathIllegalArgumentException(LocalizedFormats.BINOMIAL_INVALID_PARAMETERS_ORDER, new Object[] {
                Integer.valueOf(numberOfTrials), Integer.valueOf(numberOfSuccesses)
            });
        if(alternativeHypothesis == null)
            throw new NullArgumentException();
        BinomialDistribution distribution = new BinomialDistribution(null, numberOfTrials, probability);
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$stat$inference$AlternativeHypothesis[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$stat$inference$AlternativeHypothesis = new int[AlternativeHypothesis.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$inference$AlternativeHypothesis[AlternativeHypothesis.GREATER_THAN.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$inference$AlternativeHypothesis[AlternativeHypothesis.LESS_THAN.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$inference$AlternativeHypothesis[AlternativeHypothesis.TWO_SIDED.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.stat.inference.AlternativeHypothesis[alternativeHypothesis.ordinal()])
        {
        case 1: // '\001'
            return 1.0D - distribution.cumulativeProbability(numberOfSuccesses - 1);

        case 2: // '\002'
            return distribution.cumulativeProbability(numberOfSuccesses);

        case 3: // '\003'
            int criticalValueLow = 0;
            int criticalValueHigh = numberOfTrials;
            double pTotal = 0.0D;
            do
            {
                double pLow = distribution.probability(criticalValueLow);
                double pHigh = distribution.probability(criticalValueHigh);
                if(pLow == pHigh)
                {
                    pTotal += 2D * pLow;
                    criticalValueLow++;
                    criticalValueHigh--;
                } else
                if(pLow < pHigh)
                {
                    pTotal += pLow;
                    criticalValueLow++;
                } else
                {
                    pTotal += pHigh;
                    criticalValueHigh--;
                }
            } while(criticalValueLow <= numberOfSuccesses && criticalValueHigh >= numberOfSuccesses);
            return pTotal;
        }
        throw new MathInternalError(LocalizedFormats.OUT_OF_RANGE_SIMPLE, new Object[] {
            alternativeHypothesis, AlternativeHypothesis.TWO_SIDED, AlternativeHypothesis.LESS_THAN
        });
    }
}
