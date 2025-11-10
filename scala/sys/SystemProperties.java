// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemProperties.scala

package scala.sys;

import java.security.AccessControlException;
import scala.Function0;
import scala.None$;
import scala.Option;
import scala.Option$;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.Iterator;
import scala.collection.Iterator$;
import scala.collection.JavaConverters$;
import scala.collection.Map;
import scala.collection.convert.DecorateAsScala;
import scala.collection.convert.Decorators;
import scala.collection.generic.Growable;
import scala.collection.generic.Shrinkable;
import scala.collection.mutable.AbstractMap;
import scala.collection.mutable.Builder;
import scala.collection.mutable.MapLike;
import scala.runtime.AbstractFunction0;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.sys:
//            SystemProperties$, BooleanProp

public class SystemProperties extends AbstractMap
{

    public static BooleanProp noTraceSupression()
    {
        return SystemProperties$.MODULE$.noTraceSupression();
    }

    public static BooleanProp preferIPv6Addresses()
    {
        return SystemProperties$.MODULE$.preferIPv6Addresses();
    }

    public static BooleanProp preferIPv4Stack()
    {
        return SystemProperties$.MODULE$.preferIPv4Stack();
    }

    public static BooleanProp headless()
    {
        return SystemProperties$.MODULE$.headless();
    }

    public static String help(String s)
    {
        return SystemProperties$.MODULE$.help(s);
    }

    public static SystemProperties$ systemPropertiesToCompanion(SystemProperties systemproperties)
    {
        return SystemProperties$.MODULE$.systemPropertiesToCompanion(systemproperties);
    }

    public static Object exclusively(Function0 function0)
    {
        return SystemProperties$.MODULE$.exclusively(function0);
    }

    public boolean scala$sys$SystemProperties$$super$contains(String key)
    {
        return scala.collection.MapLike.class.contains(this, key);
    }

    public SystemProperties empty()
    {
        return new SystemProperties();
    }

    public String _mthdefault(String key)
    {
        return null;
    }

    public Iterator iterator()
    {
        Option option;
        return (Iterator)((option = wrapAccess(new Serializable() {

            public final Iterator apply()
            {
                return ((scala.collection.MapLike)JavaConverters$.MODULE$.propertiesAsScalaMapConverter(System.getProperties()).asScala()).iterator();
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
)).isEmpty() ? Iterator$.MODULE$.empty() : option.get());
    }

    public Option get(String key)
    {
        Option option;
        return ((Option) ((option = wrapAccess(new Serializable(key) {

            public final Option apply()
            {
                return Option$.MODULE$.apply(System.getProperty(key$2));
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final String key$2;

            public 
            {
                this.key$2 = key$2;
                super();
            }
        }
)).isEmpty() ? None$.MODULE$ : (Option)(Option)option.get()));
    }

    public boolean contains(String key)
    {
        Option option;
        return !(option = wrapAccess(new Serializable(key) {

            public final boolean apply()
            {
                return $outer.scala$sys$SystemProperties$$super$contains(key$1);
            }

            public boolean apply$mcZ$sp()
            {
                return $outer.scala$sys$SystemProperties$$super$contains(key$1);
            }

            public final volatile Object apply()
            {
                return BoxesRunTime.boxToBoolean(apply());
            }

            public static final long serialVersionUID = 0L;
            public final SystemProperties $outer;
            public final String key$1;

            public 
            {
                if(SystemProperties.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = SystemProperties.this;
                    this.key$1 = key$1;
                    super();
                    return;
                }
            }
        }
)).isEmpty() && BoxesRunTime.unboxToBoolean(option.get());
    }

    public SystemProperties $minus$eq(String key)
    {
        wrapAccess(new Serializable(key) {

            public final String apply()
            {
                return System.clearProperty(key$3);
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final String key$3;

            public 
            {
                this.key$3 = key$3;
                super();
            }
        }
);
        return this;
    }

    public SystemProperties $plus$eq(Tuple2 kv)
    {
        wrapAccess(new Serializable(kv) {

            public final String apply()
            {
                return System.setProperty((String)kv$1._1(), (String)kv$1._2());
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;
            private final Tuple2 kv$1;

            public 
            {
                this.kv$1 = kv$1;
                super();
            }
        }
);
        return this;
    }

    public Option wrapAccess(Function0 body)
    {
        new Some(body.apply());
          goto _L1
        JVM INSTR pop ;
        None$.MODULE$;
_L1:
        return;
    }

    public volatile Growable $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile Builder $plus$eq(Object elem)
    {
        return $plus$eq((Tuple2)elem);
    }

    public volatile MapLike $plus$eq(Tuple2 kv)
    {
        return $plus$eq(kv);
    }

    public volatile Shrinkable $minus$eq(Object elem)
    {
        return $minus$eq((String)elem);
    }

    public volatile MapLike $minus$eq(Object key)
    {
        return $minus$eq((String)key);
    }

    public volatile boolean contains(Object key)
    {
        return contains((String)key);
    }

    public volatile Option get(Object key)
    {
        return get((String)key);
    }

    public volatile Object _mthdefault(Object key)
    {
        return _mthdefault((String)key);
    }

    public volatile Map empty()
    {
        return empty();
    }

    public volatile scala.collection.mutable.Map empty()
    {
        return empty();
    }

    public SystemProperties()
    {
    }

    // Unreferenced inner class scala/sys/SystemProperties$$anonfun$help$1

/* anonymous class */
    public static class .anonfun.help._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final String apply()
        {
            return "";
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }

}
