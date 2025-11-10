// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DecorateAsScala.scala

package scala.collection.convert;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import scala.Serializable;
import scala.collection.Iterable;
import scala.collection.mutable.Buffer;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.collection.convert:
//            Decorators, WrapAsScala$, WrapAsScala

public interface DecorateAsScala
{

    public abstract Decorators.AsScala asScalaIteratorConverter(Iterator iterator);

    public abstract Decorators.AsScala enumerationAsScalaIteratorConverter(Enumeration enumeration);

    public abstract Decorators.AsScala iterableAsScalaIterableConverter(Iterable iterable);

    public abstract Decorators.AsScala collectionAsScalaIterableConverter(Collection collection);

    public abstract Decorators.AsScala asScalaBufferConverter(List list);

    public abstract Decorators.AsScala asScalaSetConverter(Set set);

    public abstract Decorators.AsScala mapAsScalaMapConverter(Map map);

    /**
     * @deprecated Method asScalaConcurrentMapConverter is deprecated
     */

    public abstract Decorators.AsScala asScalaConcurrentMapConverter(ConcurrentMap concurrentmap);

    public abstract Decorators.AsScala mapAsScalaConcurrentMapConverter(ConcurrentMap concurrentmap);

    public abstract Decorators.AsScala dictionaryAsScalaMapConverter(Dictionary dictionary);

    public abstract Decorators.AsScala propertiesAsScalaMapConverter(Properties properties);

    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$asScalaSetConverter$1

/* anonymous class */
    public class .anonfun.asScalaSetConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.mutable.Set apply()
        {
            return WrapAsScala$.MODULE$.asScalaSet(s$1);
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


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$asScalaBufferConverter$1

/* anonymous class */
    public class .anonfun.asScalaBufferConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Buffer apply()
        {
            return WrapAsScala$.MODULE$.asScalaBuffer(l$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final List l$1;

            public 
            {
                this.l$1 = l$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$mapAsScalaMapConverter$1

/* anonymous class */
    public class .anonfun.mapAsScalaMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.mutable.Map apply()
        {
            return WrapAsScala$.MODULE$.mapAsScalaMap(m$1);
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


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$asScalaIteratorConverter$1

/* anonymous class */
    public class .anonfun.asScalaIteratorConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.Iterator apply()
        {
            return WrapAsScala$.MODULE$.asScalaIterator(i$1);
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


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$asScalaConcurrentMapConverter$1

/* anonymous class */
    public class .anonfun.asScalaConcurrentMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.mutable.ConcurrentMap apply()
        {
            return WrapAsScala$.MODULE$.asScalaConcurrentMap(m$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final ConcurrentMap m$2;

            public 
            {
                this.m$2 = m$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$dictionaryAsScalaMapConverter$1

/* anonymous class */
    public class .anonfun.dictionaryAsScalaMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.mutable.Map apply()
        {
            return WrapAsScala$.MODULE$.dictionaryAsScalaMap(p$1);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Dictionary p$1;

            public 
            {
                this.p$1 = p$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$propertiesAsScalaMapConverter$1

/* anonymous class */
    public class .anonfun.propertiesAsScalaMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.mutable.Map apply()
        {
            return WrapAsScala$.MODULE$.propertiesAsScalaMap(p$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Properties p$2;

            public 
            {
                this.p$2 = p$2;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$iterableAsScalaIterableConverter$1

/* anonymous class */
    public class .anonfun.iterableAsScalaIterableConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Iterable apply()
        {
            return WrapAsScala$.MODULE$.iterableAsScalaIterable(i$3);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Iterable i$3;

            public 
            {
                this.i$3 = i$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$mapAsScalaConcurrentMapConverter$1

/* anonymous class */
    public class .anonfun.mapAsScalaConcurrentMapConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.concurrent.Map apply()
        {
            return WrapAsScala$.MODULE$.mapAsScalaConcurrentMap(m$3);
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


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$collectionAsScalaIterableConverter$1

/* anonymous class */
    public class .anonfun.collectionAsScalaIterableConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Iterable apply()
        {
            return WrapAsScala$.MODULE$.collectionAsScalaIterable(i$4);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Collection i$4;

            public 
            {
                this.i$4 = i$4;
                super();
            }
    }


    // Unreferenced inner class scala/collection/convert/DecorateAsScala$$anonfun$enumerationAsScalaIteratorConverter$1

/* anonymous class */
    public class .anonfun.enumerationAsScalaIteratorConverter._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final scala.collection.Iterator apply()
        {
            return WrapAsScala$.MODULE$.enumerationAsScalaIterator(i$2);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Enumeration i$2;

            public 
            {
                this.i$2 = i$2;
                super();
            }
    }

}
