// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSetFactory.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.ParSet;

// Referenced classes of package scala.collection.generic:
//            GenSetFactory, GenericParCompanion, CanCombineFrom

public abstract class ParSetFactory extends GenSetFactory
    implements GenericParCompanion
{
    public class GenericCanCombineFrom
        implements CanCombineFrom
    {

        public Combiner apply(ParSet from)
        {
            return from.genericCombiner();
        }

        public Combiner apply()
        {
            return scala$collection$generic$ParSetFactory$GenericCanCombineFrom$$$outer().newCombiner();
        }

        public ParSetFactory scala$collection$generic$ParSetFactory$GenericCanCombineFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((ParSet)from);
        }

        public volatile Combiner apply(Object from)
        {
            return apply((ParSet)from);
        }

        public final ParSetFactory $outer;

        public GenericCanCombineFrom()
        {
            if(ParSetFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParSetFactory.this;
                super();
                return;
            }
        }
    }


    public Combiner newBuilder()
    {
        return newCombiner();
    }

    public abstract Combiner newCombiner();

    public volatile Builder newBuilder()
    {
        return newBuilder();
    }

    public ParSetFactory()
    {
    }
}
