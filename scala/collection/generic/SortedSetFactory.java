// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SortedSetFactory.scala

package scala.collection.generic;

import scala.collection.Seq;
import scala.collection.SortedSet;
import scala.collection.mutable.Builder;
import scala.collection.mutable.SetBuilder;
import scala.math.Ordering;

// Referenced classes of package scala.collection.generic:
//            CanBuildFrom

public abstract class SortedSetFactory
{
    public class SortedSetCanBuildFrom
        implements CanBuildFrom
    {

        public Builder apply(SortedSet from)
        {
            return scala$collection$generic$SortedSetFactory$SortedSetCanBuildFrom$$$outer().newBuilder(ord);
        }

        public Builder apply()
        {
            return scala$collection$generic$SortedSetFactory$SortedSetCanBuildFrom$$$outer().newBuilder(ord);
        }

        public SortedSetFactory scala$collection$generic$SortedSetFactory$SortedSetCanBuildFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply(Object from)
        {
            return apply((SortedSet)from);
        }

        private final Ordering ord;
        public final SortedSetFactory $outer;

        public SortedSetCanBuildFrom(Ordering ord)
        {
            this.ord = ord;
            if(SortedSetFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = SortedSetFactory.this;
                super();
                return;
            }
        }
    }


    public abstract SortedSet empty(Ordering ordering);

    public SortedSet apply(Seq elems, Ordering ord)
    {
        return (SortedSet)((Builder)newBuilder(ord).$plus$plus$eq(elems)).result();
    }

    public Builder newBuilder(Ordering ord)
    {
        return new SetBuilder(empty(ord));
    }

    public CanBuildFrom newCanBuildFrom(Ordering ord)
    {
        return new SortedSetCanBuildFrom(ord);
    }

    public SortedSetFactory()
    {
    }
}
