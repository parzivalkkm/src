// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NaturalRanking.java

package org.apache.commons.math3.stat.ranking;

import java.util.*;
import org.apache.commons.math3.exception.MathInternalError;
import org.apache.commons.math3.exception.NotANumberException;
import org.apache.commons.math3.random.RandomDataGenerator;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.stat.ranking:
//            RankingAlgorithm, TiesStrategy, NaNStrategy

public class NaturalRanking
    implements RankingAlgorithm
{
    private static class IntDoublePair
        implements Comparable
    {

        public int compareTo(IntDoublePair other)
        {
            return Double.compare(value, other.value);
        }

        public double getValue()
        {
            return value;
        }

        public int getPosition()
        {
            return position;
        }

        public volatile int compareTo(Object x0)
        {
            return compareTo((IntDoublePair)x0);
        }

        private final double value;
        private final int position;

        public IntDoublePair(double value, int position)
        {
            this.value = value;
            this.position = position;
        }
    }


    public NaturalRanking()
    {
        tiesStrategy = DEFAULT_TIES_STRATEGY;
        nanStrategy = DEFAULT_NAN_STRATEGY;
        randomData = null;
    }

    public NaturalRanking(TiesStrategy tiesStrategy)
    {
        this.tiesStrategy = tiesStrategy;
        nanStrategy = DEFAULT_NAN_STRATEGY;
        randomData = new RandomDataGenerator();
    }

    public NaturalRanking(NaNStrategy nanStrategy)
    {
        this.nanStrategy = nanStrategy;
        tiesStrategy = DEFAULT_TIES_STRATEGY;
        randomData = null;
    }

    public NaturalRanking(NaNStrategy nanStrategy, TiesStrategy tiesStrategy)
    {
        this.nanStrategy = nanStrategy;
        this.tiesStrategy = tiesStrategy;
        randomData = new RandomDataGenerator();
    }

    public NaturalRanking(RandomGenerator randomGenerator)
    {
        tiesStrategy = TiesStrategy.RANDOM;
        nanStrategy = DEFAULT_NAN_STRATEGY;
        randomData = new RandomDataGenerator(randomGenerator);
    }

    public NaturalRanking(NaNStrategy nanStrategy, RandomGenerator randomGenerator)
    {
        this.nanStrategy = nanStrategy;
        tiesStrategy = TiesStrategy.RANDOM;
        randomData = new RandomDataGenerator(randomGenerator);
    }

    public NaNStrategy getNanStrategy()
    {
        return nanStrategy;
    }

    public TiesStrategy getTiesStrategy()
    {
        return tiesStrategy;
    }

    public double[] rank(double data[])
    {
        IntDoublePair ranks[] = new IntDoublePair[data.length];
        for(int i = 0; i < data.length; i++)
            ranks[i] = new IntDoublePair(data[i], i);

        List nanPositions = null;
        static class _cls1
        {

            static final int $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[];
            static final int $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy[];

            static 
            {
                $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy = new int[TiesStrategy.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy[TiesStrategy.AVERAGE.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy[TiesStrategy.MAXIMUM.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy[TiesStrategy.MINIMUM.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy[TiesStrategy.RANDOM.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$TiesStrategy[TiesStrategy.SEQUENTIAL.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
                $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy = new int[NaNStrategy.values().length];
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.MAXIMAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.MINIMAL.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.REMOVED.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.FIXED.ordinal()] = 4;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$apache$commons$math3$stat$ranking$NaNStrategy[NaNStrategy.FAILED.ordinal()] = 5;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.apache.commons.math3.stat.ranking.NaNStrategy[nanStrategy.ordinal()])
        {
        case 1: // '\001'
            recodeNaNs(ranks, (1.0D / 0.0D));
            break;

        case 2: // '\002'
            recodeNaNs(ranks, (-1.0D / 0.0D));
            break;

        case 3: // '\003'
            ranks = removeNaNs(ranks);
            break;

        case 4: // '\004'
            nanPositions = getNanPositions(ranks);
            break;

        case 5: // '\005'
            nanPositions = getNanPositions(ranks);
            if(nanPositions.size() > 0)
                throw new NotANumberException();
            break;

        default:
            throw new MathInternalError();
        }
        Arrays.sort(ranks);
        double out[] = new double[ranks.length];
        int pos = 1;
        out[ranks[0].getPosition()] = pos;
        List tiesTrace = new ArrayList();
        tiesTrace.add(Integer.valueOf(ranks[0].getPosition()));
        for(int i = 1; i < ranks.length; i++)
        {
            if(Double.compare(ranks[i].getValue(), ranks[i - 1].getValue()) > 0)
            {
                pos = i + 1;
                if(tiesTrace.size() > 1)
                    resolveTie(out, tiesTrace);
                tiesTrace = new ArrayList();
                tiesTrace.add(Integer.valueOf(ranks[i].getPosition()));
            } else
            {
                tiesTrace.add(Integer.valueOf(ranks[i].getPosition()));
            }
            out[ranks[i].getPosition()] = pos;
        }

        if(tiesTrace.size() > 1)
            resolveTie(out, tiesTrace);
        if(nanStrategy == NaNStrategy.FIXED)
            restoreNaNs(out, nanPositions);
        return out;
    }

    private IntDoublePair[] removeNaNs(IntDoublePair ranks[])
    {
        if(!containsNaNs(ranks))
            return ranks;
        IntDoublePair outRanks[] = new IntDoublePair[ranks.length];
        int j = 0;
        for(int i = 0; i < ranks.length; i++)
            if(Double.isNaN(ranks[i].getValue()))
            {
                for(int k = i + 1; k < ranks.length; k++)
                    ranks[k] = new IntDoublePair(ranks[k].getValue(), ranks[k].getPosition() - 1);

            } else
            {
                outRanks[j] = new IntDoublePair(ranks[i].getValue(), ranks[i].getPosition());
                j++;
            }

        IntDoublePair returnRanks[] = new IntDoublePair[j];
        System.arraycopy(outRanks, 0, returnRanks, 0, j);
        return returnRanks;
    }

    private void recodeNaNs(IntDoublePair ranks[], double value)
    {
        for(int i = 0; i < ranks.length; i++)
            if(Double.isNaN(ranks[i].getValue()))
                ranks[i] = new IntDoublePair(value, ranks[i].getPosition());

    }

    private boolean containsNaNs(IntDoublePair ranks[])
    {
        for(int i = 0; i < ranks.length; i++)
            if(Double.isNaN(ranks[i].getValue()))
                return true;

        return false;
    }

    private void resolveTie(double ranks[], List tiesTrace)
    {
        double c = ranks[((Integer)tiesTrace.get(0)).intValue()];
        int length = tiesTrace.size();
        switch(_cls1..SwitchMap.org.apache.commons.math3.stat.ranking.TiesStrategy[tiesStrategy.ordinal()])
        {
        case 1: // '\001'
        {
            fill(ranks, tiesTrace, ((2D * c + (double)length) - 1.0D) / 2D);
            break;
        }

        case 2: // '\002'
        {
            fill(ranks, tiesTrace, (c + (double)length) - 1.0D);
            break;
        }

        case 3: // '\003'
        {
            fill(ranks, tiesTrace, c);
            break;
        }

        case 4: // '\004'
        {
            Iterator iterator = tiesTrace.iterator();
            long f = FastMath.round(c);
            while(iterator.hasNext()) 
                ranks[((Integer)iterator.next()).intValue()] = randomData.nextLong(f, (f + (long)length) - 1L);
            break;
        }

        case 5: // '\005'
        {
            Iterator iterator = tiesTrace.iterator();
            long f = FastMath.round(c);
            int i = 0;
            while(iterator.hasNext()) 
                ranks[((Integer)iterator.next()).intValue()] = f + (long)(i++);
            break;
        }

        default:
        {
            throw new MathInternalError();
        }
        }
    }

    private void fill(double data[], List tiesTrace, double value)
    {
        for(Iterator iterator = tiesTrace.iterator(); iterator.hasNext();)
            data[((Integer)iterator.next()).intValue()] = value;

    }

    private void restoreNaNs(double ranks[], List nanPositions)
    {
        if(nanPositions.size() == 0)
            return;
        for(Iterator iterator = nanPositions.iterator(); iterator.hasNext();)
            ranks[((Integer)iterator.next()).intValue()] = (0.0D / 0.0D);

    }

    private List getNanPositions(IntDoublePair ranks[])
    {
        ArrayList out = new ArrayList();
        for(int i = 0; i < ranks.length; i++)
            if(Double.isNaN(ranks[i].getValue()))
                out.add(Integer.valueOf(i));

        return out;
    }

    public static final NaNStrategy DEFAULT_NAN_STRATEGY;
    public static final TiesStrategy DEFAULT_TIES_STRATEGY;
    private final NaNStrategy nanStrategy;
    private final TiesStrategy tiesStrategy;
    private final RandomDataGenerator randomData;

    static 
    {
        DEFAULT_NAN_STRATEGY = NaNStrategy.FAILED;
        DEFAULT_TIES_STRATEGY = TiesStrategy.AVERAGE;
    }
}
