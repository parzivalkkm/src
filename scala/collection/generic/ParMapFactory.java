// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParMapFactory.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.collection.parallel.Combiner;
import scala.collection.parallel.ParMap;

// Referenced classes of package scala.collection.generic:
//            GenMapFactory, GenericParMapCompanion, CanCombineFrom

public abstract class ParMapFactory extends GenMapFactory
    implements GenericParMapCompanion
{
    public class CanCombineFromMap
        implements CanCombineFrom
    {

        public Combiner apply(ParMap from)
        {
            return from.genericMapCombiner();
        }

        public Combiner apply()
        {
            return scala$collection$generic$ParMapFactory$CanCombineFromMap$$$outer().newCombiner();
        }

        public ParMapFactory scala$collection$generic$ParMapFactory$CanCombineFromMap$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply()
        {
            return apply();
        }

        public volatile Builder apply(Object from)
        {
            return apply((ParMap)from);
        }

        public volatile Combiner apply(Object from)
        {
            return apply((ParMap)from);
        }

        public final ParMapFactory $outer;

        public CanCombineFromMap()
        {
            if(ParMapFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ParMapFactory.this;
                super();
                return;
            }
        }
    }


    public Builder newBuilder()
    {
        return newCombiner();
    }

    public abstract Combiner newCombiner();

    public ParMapFactory()
    {
    }
}
