// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemProperties.scala

package scala.sys;

import scala.*;
import scala.collection.*;
import scala.collection.convert.DecorateAsScala;
import scala.collection.convert.Decorators;
import scala.collection.generic.GenMapFactory;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.Map;
import scala.collection.mutable.Map$;
import scala.runtime.AbstractFunction0;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.sys:
//            Prop, Prop$, BooleanProp$, BooleanProp, 
//            SystemProperties

public final class SystemProperties$
{

    private Map propertyHelp$lzycompute()
    {
        SystemProperties$ systemproperties$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 1) == 0)
        {
            propertyHelp = (Map)Map$.MODULE$.apply(Nil$.MODULE$);
            bitmap$0 = (byte)(bitmap$0 | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return propertyHelp;
        systemproperties$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private BooleanProp headless$lzycompute()
    {
        SystemProperties$ systemproperties$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 2) == 0)
        {
            headless = bool("java.awt.headless", "system should not utilize a display device");
            bitmap$0 = (byte)(bitmap$0 | 2);
        }
        this;
        JVM INSTR monitorexit ;
        return headless;
        systemproperties$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private BooleanProp preferIPv4Stack$lzycompute()
    {
        SystemProperties$ systemproperties$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 4) == 0)
        {
            preferIPv4Stack = bool("java.net.preferIPv4Stack", "system should prefer IPv4 sockets");
            bitmap$0 = (byte)(bitmap$0 | 4);
        }
        this;
        JVM INSTR monitorexit ;
        return preferIPv4Stack;
        systemproperties$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private BooleanProp preferIPv6Addresses$lzycompute()
    {
        SystemProperties$ systemproperties$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 8) == 0)
        {
            preferIPv6Addresses = bool("java.net.preferIPv6Addresses", "system should prefer IPv6 addresses");
            bitmap$0 = (byte)(bitmap$0 | 8);
        }
        this;
        JVM INSTR monitorexit ;
        return preferIPv6Addresses;
        systemproperties$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private BooleanProp noTraceSupression$lzycompute()
    {
        SystemProperties$ systemproperties$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0 & 0x10) == 0)
        {
            noTraceSupression = bool("scala.control.noTraceSuppression", "scala should not suppress any stack trace creation");
            bitmap$0 = (byte)(bitmap$0 | 0x10);
        }
        this;
        JVM INSTR monitorexit ;
        return noTraceSupression;
        systemproperties$;
        JVM INSTR monitorexit ;
        throw ;
    }

    public synchronized Object exclusively(Function0 body)
    {
        return body.apply();
    }

    public SystemProperties$ systemPropertiesToCompanion(SystemProperties p)
    {
        return this;
    }

    private Map propertyHelp()
    {
        return (byte)(bitmap$0 & 1) != 0 ? propertyHelp : propertyHelp$lzycompute();
    }

    private Prop addHelp(Prop p, String helpText)
    {
        propertyHelp().update(p.key(), helpText);
        return p;
    }

    private Prop str(String key, String helpText)
    {
        return addHelp(Prop$.MODULE$.apply(key, Prop.StringProp..MODULE$), helpText);
    }

    private BooleanProp bool(String key, String helpText)
    {
        return (BooleanProp)addHelp(key.startsWith("java.") ? ((Prop) (BooleanProp$.MODULE$.valueIsTrue(key))) : ((Prop) (BooleanProp$.MODULE$.keyExists(key))), helpText);
    }

    public String help(String key)
    {
        return (String)propertyHelp().getOrElse(key, new Serializable() {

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
);
    }

    public BooleanProp headless()
    {
        return (byte)(bitmap$0 & 2) != 0 ? headless : headless$lzycompute();
    }

    public BooleanProp preferIPv4Stack()
    {
        return (byte)(bitmap$0 & 4) != 0 ? preferIPv4Stack : preferIPv4Stack$lzycompute();
    }

    public BooleanProp preferIPv6Addresses()
    {
        return (byte)(bitmap$0 & 8) != 0 ? preferIPv6Addresses : preferIPv6Addresses$lzycompute();
    }

    public BooleanProp noTraceSupression()
    {
        return (byte)(bitmap$0 & 0x10) != 0 ? noTraceSupression : noTraceSupression$lzycompute();
    }

    private SystemProperties$()
    {
    }

    public static final SystemProperties$ MODULE$ = this;
    private Map propertyHelp;
    private BooleanProp headless;
    private BooleanProp preferIPv4Stack;
    private BooleanProp preferIPv6Addresses;
    private BooleanProp noTraceSupression;
    private volatile byte bitmap$0;

    static 
    {
        new SystemProperties$();
    }

    // Unreferenced inner class scala/sys/SystemProperties$$anonfun$get$1

/* anonymous class */
    public class anonfun.get._cls1 extends AbstractFunction0
        implements Serializable
    {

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


    // Unreferenced inner class scala/sys/SystemProperties$$anonfun$iterator$1

/* anonymous class */
    public class anonfun.iterator._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Iterator apply()
        {
            return ((MapLike)JavaConverters$.MODULE$.propertiesAsScalaMapConverter(System.getProperties()).asScala()).iterator();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/sys/SystemProperties$$anonfun$contains$1

/* anonymous class */
    public class anonfun.contains._cls1 extends scala.runtime.AbstractFunction0.mcZ.sp
        implements Serializable
    {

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
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.key$1 = key$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/sys/SystemProperties$$anonfun$$plus$eq$1

/* anonymous class */
    public class anonfun..plus.eq._cls1 extends AbstractFunction0
        implements Serializable
    {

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


    // Unreferenced inner class scala/sys/SystemProperties$$anonfun$$minus$eq$1

/* anonymous class */
    public class anonfun..minus.eq._cls1 extends AbstractFunction0
        implements Serializable
    {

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

}
