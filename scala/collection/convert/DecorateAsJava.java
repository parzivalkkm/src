// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecorateAsJava.scala

package scala.collection.convert;

import java.util.List;
import scala.Serializable;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.ConcurrentMap;
import scala.collection.mutable.Map;
import scala.collection.mutable.Seq;
import scala.collection.mutable.Set;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.convert:
//            Decorators, WrapAsJava$, WrapAsJava

public interface DecorateAsJava
{

    public abstract Decorators.AsJava asJavaIteratorConverter(Iterator iterator);

    public abstract Decorators.AsJavaEnumeration asJavaEnumerationConverter(Iterator iterator);

    public abstract Decorators.AsJava asJavaIterableConverter(Iterable iterable);

    public abstract Decorators.AsJavaCollection asJavaCollectionConverter(Iterable iterable);

    public abstract Decorators.AsJava bufferAsJavaListConverter(Buffer buffer);

    public abstract Decorators.AsJava mutableSeqAsJavaListConverter(Seq seq);

    public abstract Decorators.AsJava seqAsJavaListConverter(scala.collection.Seq seq);

    public abstract Decorators.AsJava mutableSetAsJavaSetConverter(Set set);

    public abstract Decorators.AsJava setAsJavaSetConverter(scala.collection.Set set);

    public abstract Decorators.AsJava mutableMapAsJavaMapConverter(Map map);

    public abstract Decorators.AsJavaDictionary asJavaDictionaryConverter(Map map);

    public abstract Decorators.AsJava mapAsJavaMapConverter(scala.collection.Map map);

    /**
     * @deprecated Method asJavaConcurrentMapConverter is deprecated
     */

    public abstract Decorators.AsJava asJavaConcurrentMapConverter(ConcurrentMap concurrentmap);

    public abstract Decorators.AsJava mapAsJavaConcurrentMapConverter(scala.collection.concurrent.Map map);

    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$setAsJavaSetConverter$1

/* anonymous class */
    public class .anonfun.setAsJavaSetConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.Set apply()
        {
            return WrapAsJava$.MODULE$.setAsJavaSet(s$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final scala.collection.Set s$2;

            public 
            {
                this.s$2 = s$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$mapAsJavaMapConverter$1

/* anonymous class */
    public class .anonfun.mapAsJavaMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.Map apply()
        {
            return WrapAsJava$.MODULE$.mapAsJavaMap(m$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final scala.collection.Map m$2;

            public 
            {
                this.m$2 = m$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$seqAsJavaListConverter$1

/* anonymous class */
    public class .anonfun.seqAsJavaListConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final List apply()
        {
            return WrapAsJava$.MODULE$.seqAsJavaList(b$3);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final scala.collection.Seq b$3;

            public 
            {
                this.b$3 = b$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$asJavaIteratorConverter$1

/* anonymous class */
    public class .anonfun.asJavaIteratorConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.Iterator apply()
        {
            return WrapAsJava$.MODULE$.asJavaIterator(i$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Iterator i$1;

            public 
            {
                this.i$1 = i$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$asJavaIterableConverter$1

/* anonymous class */
    public class .anonfun.asJavaIterableConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Iterable apply()
        {
            return WrapAsJava$.MODULE$.asJavaIterable(i$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Iterable i$2;

            public 
            {
                this.i$2 = i$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$bufferAsJavaListConverter$1

/* anonymous class */
    public class .anonfun.bufferAsJavaListConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final List apply()
        {
            return WrapAsJava$.MODULE$.bufferAsJavaList(b$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Buffer b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$mutableSetAsJavaSetConverter$1

/* anonymous class */
    public class .anonfun.mutableSetAsJavaSetConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.Set apply()
        {
            return WrapAsJava$.MODULE$.mutableSetAsJavaSet(s$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Set s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$mutableMapAsJavaMapConverter$1

/* anonymous class */
    public class .anonfun.mutableMapAsJavaMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.Map apply()
        {
            return WrapAsJava$.MODULE$.mutableMapAsJavaMap(m$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Map m$1;

            public 
            {
                this.m$1 = m$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$asJavaConcurrentMapConverter$1

/* anonymous class */
    public class .anonfun.asJavaConcurrentMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.concurrent.ConcurrentMap apply()
        {
            return WrapAsJava$.MODULE$.asJavaConcurrentMap(m$3);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final ConcurrentMap m$3;

            public 
            {
                this.m$3 = m$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$mutableSeqAsJavaListConverter$1

/* anonymous class */
    public class .anonfun.mutableSeqAsJavaListConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final List apply()
        {
            return WrapAsJava$.MODULE$.mutableSeqAsJavaList(b$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Seq b$2;

            public 
            {
                this.b$2 = b$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsJava$$anonfun$mapAsJavaConcurrentMapConverter$1

/* anonymous class */
    public class .anonfun.mapAsJavaConcurrentMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final java.util.concurrent.ConcurrentMap apply()
        {
            return WrapAsJava$.MODULE$.mapAsJavaConcurrentMap(m$4);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final scala.collection.concurrent.Map m$4;

            public 
            {
                this.m$4 = m$4;
                super();
            }
    }

}
