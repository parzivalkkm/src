// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultMapModel.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.collection.mutable:
//            Map, DefaultEntry

public interface DefaultMapModel
    extends Map
{

    public abstract DefaultEntry findEntry(Object obj);

    public abstract void addEntry(DefaultEntry defaultentry);

    public abstract Iterator entries();

    public abstract Option get(Object obj);

    public abstract Option put(Object obj, Object obj1);

    public abstract DefaultMapModel $plus$eq(Tuple2 tuple2);

    public abstract Iterator iterator();

    // Unreferenced inner class scala/collection/mutable/DefaultMapModel$$anonfun$iterator$1

/* anonymous class */
    public class .anonfun.iterator._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(DefaultEntry e)
        {
            return new Tuple2(e.key(), e.value());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((DefaultEntry)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
