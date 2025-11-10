// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedMapFactory.scala

package scala.collection.generic;

import scala.collection.Seq;
import scala.collection.SortedMap;
import scala.collection.mutable.Builder;
import scala.collection.mutable.MapBuilder;
import scala.math.Ordering;

// Referenced classes of package scala.collection.generic:
//            CanBuildFrom

public abstract class SortedMapFactory
{
    public class SortedMapCanBuildFrom
        implements CanBuildFrom
    {

        public Builder apply(SortedMap from)
        {
            return scala$collection$generic$SortedMapFactory$SortedMapCanBuildFrom$$$outer().newBuilder(ord);
        }

        public Builder apply()
        {
            return scala$collection$generic$SortedMapFactory$SortedMapCanBuildFrom$$$outer().newBuilder(ord);
        }

        public SortedMapFactory scala$collection$generic$SortedMapFactory$SortedMapCanBuildFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply(Object from)
        {
            return apply((SortedMap)from);
        }

        private final Ordering ord;
        public final SortedMapFactory $outer;

        public SortedMapCanBuildFrom(Ordering ord)
        {
            this.ord = ord;
            if(SortedMapFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = SortedMapFactory.this;
                super();
                return;
            }
        }
    }


    public abstract SortedMap empty(Ordering ordering);

    public SortedMap apply(Seq elems, Ordering ord)
    {
        return (SortedMap)((Builder)newBuilder(ord).$plus$plus$eq(elems)).result();
    }

    public Builder newBuilder(Ordering ord)
    {
        return new MapBuilder(empty(ord));
    }

    public SortedMapFactory()
    {
    }
}
