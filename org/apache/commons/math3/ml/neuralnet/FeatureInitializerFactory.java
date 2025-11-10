// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FeatureInitializerFactory.java

package org.apache.commons.math3.ml.neuralnet;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.function.Constant;
import org.apache.commons.math3.distribution.RealDistribution;
import org.apache.commons.math3.distribution.UniformRealDistribution;
import org.apache.commons.math3.random.RandomGenerator;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet:
//            FeatureInitializer

public class FeatureInitializerFactory
{

    private FeatureInitializerFactory()
    {
    }

    public static FeatureInitializer uniform(RandomGenerator rng, double min, double max)
    {
        return randomize(new UniformRealDistribution(rng, min, max), function(new Constant(0.0D), 0.0D, 0.0D));
    }

    public static FeatureInitializer uniform(double min, double max)
    {
        return randomize(new UniformRealDistribution(min, max), function(new Constant(0.0D), 0.0D, 0.0D));
    }

    public static FeatureInitializer function(UnivariateFunction f, double init, double inc)
    {
        return new FeatureInitializer(init, f, inc) {

            public double value()
            {
                double result = f.value(arg);
                arg += inc;
                return result;
            }

            private double arg;
            final double val$init;
            final UnivariateFunction val$f;
            final double val$inc;

            
            {
                init = d;
                f = univariatefunction;
                inc = d1;
                super();
                arg = init;
            }
        }
;
    }

    public static FeatureInitializer randomize(RealDistribution random, FeatureInitializer orig)
    {
        return new FeatureInitializer(orig, random) {

            public double value()
            {
                return orig.value() + random.sample();
            }

            final FeatureInitializer val$orig;
            final RealDistribution val$random;

            
            {
                orig = featureinitializer;
                random = realdistribution;
                super();
            }
        }
;
    }
}
