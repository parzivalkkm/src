// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BufferLike.scala

package scala.collection.mutable;

import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.script.Message;
import scala.collection.script.Scriptable;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            SeqLike, Buffer

public interface BufferLike
    extends Growable, Shrinkable, Scriptable, Subtractable, SeqLike
{

    public abstract Object apply(int i);

    public abstract void update(int i, Object obj);

    public abstract int length();

    public abstract Buffer $plus$eq(Object obj);

    public abstract void clear();

    public abstract Buffer $plus$eq$colon(Object obj);

    public abstract void insertAll(int i, Traversable traversable);

    public abstract Object remove(int i);

    public abstract void remove(int i, int j);

    public abstract Buffer $minus$eq(Object obj);

    public abstract Buffer $plus$plus$eq$colon(TraversableOnce traversableonce);

    public abstract void append(Seq seq);

    public abstract void appendAll(TraversableOnce traversableonce);

    public abstract void prepend(Seq seq);

    public abstract void prependAll(TraversableOnce traversableonce);

    public abstract void insert(int i, Seq seq);

    public abstract void trimStart(int i);

    public abstract void trimEnd(int i);

    public abstract void $less$less(Message message);

    public abstract String stringPrefix();

    public abstract Seq readOnly();

    public abstract Buffer $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract Buffer $minus(Object obj);

    public abstract Buffer $minus(Object obj, Object obj1, Seq seq);

    public abstract Buffer $minus$minus(GenTraversableOnce gentraversableonce);

    public abstract Buffer clone();

    // Unreferenced inner class scala/collection/mutable/BufferLike$$anonfun$remove$1

/* anonymous class */
    public class .anonfun.remove._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(int i)
        {
            return $outer.remove(n$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(BoxesRunTime.unboxToInt(v1));
        }

        public static final long serialVersionUID = 0L;
        public final Buffer $outer;
        public final int n$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/BufferLike$$anonfun$$less$less$1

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
        private final Buffer $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
