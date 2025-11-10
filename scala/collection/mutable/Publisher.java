// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Publisher.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Serializable;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            HashMap, HashSet, Subscriber, MultiMap, 
//            Set

public interface Publisher
{

    public abstract void scala$collection$mutable$Publisher$_setter_$self_$eq(Publisher publisher);

    public abstract void scala$collection$mutable$Publisher$_setter_$scala$collection$mutable$Publisher$$filters_$eq(HashMap hashmap);

    public abstract void scala$collection$mutable$Publisher$_setter_$scala$collection$mutable$Publisher$$suspended_$eq(HashSet hashset);

    public abstract Publisher self();

    public abstract HashMap scala$collection$mutable$Publisher$$filters();

    public abstract HashSet scala$collection$mutable$Publisher$$suspended();

    public abstract void subscribe(Subscriber subscriber);

    public abstract void subscribe(Subscriber subscriber, Function1 function1);

    public abstract void suspendSubscription(Subscriber subscriber);

    public abstract void activateSubscription(Subscriber subscriber);

    public abstract void removeSubscription(Subscriber subscriber);

    public abstract void removeSubscriptions();

    public abstract void publish(Object obj);

    public abstract boolean equals(Object obj);

    // Unreferenced inner class scala/collection/mutable/Publisher$$anon$1

/* anonymous class */
    public class .anon._cls1 extends HashMap
        implements MultiMap
    {

        public Set makeSet()
        {
            return MultiMap.class.makeSet(this);
        }

        public MultiMap addBinding(Object key, Object value)
        {
            return MultiMap.class.addBinding(this, key, value);
        }

        public MultiMap removeBinding(Object key, Object value)
        {
            return MultiMap.class.removeBinding(this, key, value);
        }

        public boolean entryExists(Object key, Function1 p)
        {
            return MultiMap.class.entryExists(this, key, p);
        }

            public 
            {
                MultiMap.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/mutable/Publisher$$anonfun$publish$1

/* anonymous class */
    public class .anonfun.publish._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Subscriber sub)
        {
            if(!$outer.scala$collection$mutable$Publisher$$suspended().contains(sub) && ((MultiMap)$outer.scala$collection$mutable$Publisher$$filters()).entryExists(sub, new Serializable() {

        public final boolean apply(Function1 p)
        {
    public class .anonfun.publish._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Subscriber sub)
        {
            if(!$outer.scala$collection$mutable$Publisher$$suspended().contains(sub) && ((MultiMap)$outer.scala$collection$mutable$Publisher$$filters()).entryExists(sub, new Serializable()             return BoxesRunTime.unboxToBoolean(p.apply($outer._fld1));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Function1)v1));
        }

        public static final long serialVersionUID = 0L;
        private final .anonfun.publish._cls1 $outer;

                    public 
                    {
                        if(.anonfun.publish._cls1.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anonfun.publish._cls1.this;
                            super();
                            return;
                        }
                    }
    }
))
                sub.notify($outer.self(), event$1);
        }

        public final volatile Object apply(Object v1)
        {
            apply((Subscriber)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Publisher $outer;
        public final Object event$1;

            public 
            {
                if(Publisher.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Publisher.this;
                    this.event$1 = event$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/Publisher$$anonfun$subscribe$1

/* anonymous class */
    public class .anonfun.subscribe._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Object event)
        {
            return true;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(v1));
        }

        public static final long serialVersionUID = 0L;

    }

}
