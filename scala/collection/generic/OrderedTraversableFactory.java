// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrderedTraversableFactory.scala

package scala.collection.generic;

import scala.collection.Traversable;
import scala.collection.mutable.Builder;
import scala.math.Ordering;

// Referenced classes of package scala.collection.generic:
//            GenericOrderedCompanion, CanBuildFrom, GenericOrderedTraversableTemplate

public abstract class OrderedTraversableFactory extends GenericOrderedCompanion
{
    public class GenericCanBuildFrom
        implements CanBuildFrom
    {

        public Builder apply(Traversable from)
        {
            return ((GenericOrderedTraversableTemplate)from).genericOrderedBuilder(ord);
        }

        public Builder apply()
        {
            return scala$collection$generic$OrderedTraversableFactory$GenericCanBuildFrom$$$outer().newBuilder(ord);
        }

        public OrderedTraversableFactory scala$collection$generic$OrderedTraversableFactory$GenericCanBuildFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply(Object from)
        {
            return apply((Traversable)from);
        }

        private final Ordering ord;
        public final OrderedTraversableFactory $outer;

        public GenericCanBuildFrom(Ordering ord)
        {
            this.ord = ord;
            if(OrderedTraversableFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = OrderedTraversableFactory.this;
                super();
                return;
            }
        }
    }


    public OrderedTraversableFactory()
    {
    }
}
