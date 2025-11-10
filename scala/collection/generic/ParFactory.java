// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParFactory.scala

package scala.collection.generic;

import scala.collection.GenTraversable;
import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.ParIterable;

// Referenced classes of package scala.collection.generic:
//            GenTraversableFactory, GenericParCompanion, CanCombineFrom

public abstract class ParFactory extends GenTraversableFactory
    implements GenericParCompanion
{
    public class GenericCanCombineFrom extends GenTraversableFactory.GenericCanBuildFrom
        implements CanCombineFrom
    {

        public Combiner apply(ParIterable from)
        {
            return from.genericCombiner();
        }

        public Combiner apply()
        {
            return scala$collection$generic$ParFactory$GenericCanCombineFrom$$$outer().newBuilder();
        }

        public ParFactory scala$collection$generic$ParFactory$GenericCanCombineFrom$$$outer()
        {
            return (ParFactory)$outer;
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((ParIterable)from);
        }

        public volatile Combiner apply(Object from)
        {
            return apply((ParIterable)from);
        }

        public volatile Builder apply(GenTraversable from)
        {
            return apply((ParIterable)from);
        }

        public GenericCanCombineFrom()
        {
        }
    }


    public ParFactory()
    {
    }
}
