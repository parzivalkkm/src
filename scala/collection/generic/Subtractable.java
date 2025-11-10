// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Subtractable.scala

package scala.collection.generic;

import scala.Serializable;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.runtime.AbstractFunction2;

public interface Subtractable
{

    public abstract Subtractable repr();

    public abstract Subtractable $minus(Object obj);

    public abstract Subtractable $minus(Object obj, Object obj1, Seq seq);

    public abstract Subtractable $minus$minus(GenTraversableOnce gentraversableonce);

    // Unreferenced inner class scala/collection/generic/Subtractable$$anonfun$$minus$minus$1

/* anonymous class */
    public class .anonfun..minus.minus._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Subtractable apply(Subtractable x$2, Object x$3)
        {
            return x$2.$minus(x$3);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((Subtractable)v1, v2);
        }

        public static final long serialVersionUID = 0L;

    }

}
