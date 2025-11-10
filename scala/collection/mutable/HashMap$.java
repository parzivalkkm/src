// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HashMap.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.*;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            HashMap, HashTable, DefaultEntry

public final class HashMap$ extends MutableMapFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public HashMap empty()
    {
        return new HashMap();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private HashMap$()
    {
    }

    public static final HashMap$ MODULE$ = this;

    static 
    {
        new HashMap$();
    }

    // Unreferenced inner class scala/collection/mutable/HashMap$$anon$1

/* anonymous class */
    public class anon._cls1 extends scala.collection.MapLike.DefaultKeySet
    {

        public void foreach(Function1 f)
        {
            $outer.foreachEntry(new Serializable(f) {

                public final Object apply(DefaultEntry e)
                {
                    return f$2.apply(e.key());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((DefaultEntry)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Function1 f$2;

                    public 
                    {
                        this.f$2 = f$2;
                        super();
                    }
            }
);
        }

        private final HashMap $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super($outer);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/HashMap$$anon$2

/* anonymous class */
    public class anon._cls2 extends scala.collection.MapLike.DefaultValuesIterable
    {

        public void foreach(Function1 f)
        {
            $outer.foreachEntry(new Serializable(f) {

                public final Object apply(DefaultEntry e)
                {
                    return f$3.apply(e.value());
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((DefaultEntry)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Function1 f$3;

                    public 
                    {
                        this.f$3 = f$3;
                        super();
                    }
            }
);
        }

        private final HashMap $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super($outer);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/HashMap$$anon$3

/* anonymous class */
    public class anon._cls3 extends AbstractIterator
    {

        private Iterator iter()
        {
            return iter;
        }

        public boolean hasNext()
        {
            return iter().hasNext();
        }

        public Object next()
        {
            return ((DefaultEntry)iter().next()).key();
        }

        private final Iterator iter;

            public 
            {
                iter = $outer.entriesIterator();
            }
    }


    // Unreferenced inner class scala/collection/mutable/HashMap$$anon$4

/* anonymous class */
    public class anon._cls4 extends AbstractIterator
    {

        private Iterator iter()
        {
            return iter;
        }

        public boolean hasNext()
        {
            return iter().hasNext();
        }

        public Object next()
        {
            return ((DefaultEntry)iter().next()).value();
        }

        private final Iterator iter;

            public 
            {
                iter = $outer.entriesIterator();
            }
    }


    // Unreferenced inner class scala/collection/mutable/HashMap$$anonfun$foreach$1

/* anonymous class */
    public class anonfun.foreach._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(DefaultEntry e)
        {
            return f$1.apply(new Tuple2(e.key(), e.value()));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((DefaultEntry)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/HashMap$$anonfun$iterator$1

/* anonymous class */
    public class anonfun.iterator._cls1 extends AbstractFunction1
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


    // Unreferenced inner class scala/collection/mutable/HashMap$$anonfun$readObject$1

/* anonymous class */
    public class anonfun.readObject._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final DefaultEntry apply()
        {
            return $outer.createNewEntry(in$1.readObject(), in$1.readObject());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final HashMap $outer;
        private final ObjectInputStream in$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.in$1 = in$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/HashMap$$anonfun$writeObject$1

/* anonymous class */
    public class anonfun.writeObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(DefaultEntry entry)
        {
            out$1.writeObject(entry.key());
            out$1.writeObject(entry.value());
        }

        public final volatile Object apply(Object v1)
        {
            apply((DefaultEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectOutputStream out$1;

            public 
            {
                this.out$1 = out$1;
                super();
            }
    }

}
