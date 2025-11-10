// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SetLike.scala

package scala.collection.mutable;

import scala.Function1;
import scala.Serializable;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.collection.generic.Shrinkable;
import scala.collection.parallel.Combiner;
import scala.collection.script.Message;
import scala.collection.script.Scriptable;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.collection.mutable:
//            Builder, Cloneable, Set

public interface SetLike
    extends scala.collection.SetLike, Scriptable, Builder, Shrinkable, Cloneable
{

    public abstract Builder newBuilder();

    public abstract Combiner parCombiner();

    public abstract boolean add(Object obj);

    public abstract boolean remove(Object obj);

    public abstract void update(Object obj, boolean flag);

    public abstract SetLike $plus$eq(Object obj);

    public abstract SetLike $minus$eq(Object obj);

    public abstract void retain(Function1 function1);

    public abstract void clear();

    public abstract Set clone();

    public abstract Set result();

    public abstract Set $plus(Object obj);

    public abstract Set $plus(Object obj, Object obj1, Seq seq);

    public abstract Set $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract Set $minus(Object obj);

    public abstract Set $minus(Object obj, Object obj1, Seq seq);

    public abstract Set $minus$minus(GenTraversableOnce gentraversableonce);

    public abstract void $less$less(Message message);

    // Unreferenced inner class scala/collection/mutable/SetLike$$anonfun$clear$1

/* anonymous class */
    public class .anonfun.clear._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final SetLike apply(Object elem)
        {
            return $outer.$minus$eq(elem);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final SetLike $outer;

            public 
            {
                if(SetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SetLike.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/SetLike$$anonfun$$less$less$1

/* anonymous class */
    public class .anonfun..less.less._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Message cmd)
        {
            $outer.$less$less(cmd);
        }

        public final volatile Object apply(Object v1)
        {
            apply((Message)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final SetLike $outer;

            public 
            {
                if(SetLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SetLike.this;
                    super();
                    return;
                }
            }
    }

}
