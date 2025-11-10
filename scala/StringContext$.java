// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringContext.scala

package scala;

import scala.collection.Seq;
import scala.collection.immutable.StringOps$;
import scala.runtime.AbstractFunction1;
import scala.runtime.IntRef;
import scala.runtime.ObjectRef;
import scala.runtime.VolatileByteRef;

// Referenced classes of package scala:
//            Serializable, Predef$, StringContext, None$, 
//            Some, Option

public final class StringContext$
    implements Serializable
{

    public String treatEscapes(String str)
    {
        int len;
        IntRef cur;
        ObjectRef bldr$lzy;
        VolatileByteRef bitmap$0;
        IntRef start;
        IntRef idx;
        bldr$lzy = new ObjectRef(null);
        bitmap$0 = new VolatileByteRef((byte)0);
        len = str.length();
        start = new IntRef(0);
        cur = new IntRef(0);
        idx = new IntRef(0);
_L14:
        if(idx.elem >= len)
            break; /* Loop/switch isn't completed */
        cur.elem = idx.elem;
        Predef$ predef$ = Predef$.MODULE$;
        if(StringOps$.MODULE$.apply$extension(str, idx.elem) != '\\') goto _L2; else goto _L1
_L1:
        char ch;
        idx.elem = idx.elem + 1;
        if(idx.elem >= len)
            throw new StringContext.InvalidEscapeException(str, cur.elem);
        Predef$ predef$1 = Predef$.MODULE$;
        if('0' <= StringOps$.MODULE$.apply$extension(str, idx.elem))
        {
            Predef$ predef$2 = Predef$.MODULE$;
            if(StringOps$.MODULE$.apply$extension(str, idx.elem) <= '7')
            {
                Predef$ predef$3 = Predef$.MODULE$;
                char leadch = StringOps$.MODULE$.apply$extension(str, idx.elem);
                int oct = leadch - 48;
                idx.elem = idx.elem + 1;
                if(idx.elem < len)
                {
                    Predef$ predef$4 = Predef$.MODULE$;
                    if('0' <= StringOps$.MODULE$.apply$extension(str, idx.elem))
                    {
                        Predef$ predef$5 = Predef$.MODULE$;
                        if(StringOps$.MODULE$.apply$extension(str, idx.elem) <= '7')
                        {
                            Predef$ predef$6 = Predef$.MODULE$;
                            oct = (oct * 8 + StringOps$.MODULE$.apply$extension(str, idx.elem)) - 48;
                            idx.elem = idx.elem + 1;
                            if(idx.elem < len && leadch <= '3')
                            {
                                Predef$ predef$7 = Predef$.MODULE$;
                                if('0' <= StringOps$.MODULE$.apply$extension(str, idx.elem))
                                {
                                    Predef$ predef$8 = Predef$.MODULE$;
                                    if(StringOps$.MODULE$.apply$extension(str, idx.elem) <= '7')
                                    {
                                        Predef$ predef$9 = Predef$.MODULE$;
                                        oct = (oct * 8 + StringOps$.MODULE$.apply$extension(str, idx.elem)) - 48;
                                        idx.elem = idx.elem + 1;
                                    }
                                }
                            }
                        }
                    }
                }
                output$1((char)oct, str, bldr$lzy, start, cur, idx, bitmap$0);
                continue; /* Loop/switch isn't completed */
            }
        }
        Predef$ predef$10 = Predef$.MODULE$;
        ch = StringOps$.MODULE$.apply$extension(str, idx.elem);
        idx.elem = idx.elem + 1;
        this;
        ch;
        JVM INSTR lookupswitch 8: default 540
    //                   34: 564
    //                   39: 559
    //                   92: 554
    //                   98: 589
    //                   102: 574
    //                   110: 579
    //                   114: 569
    //                   116: 584;
           goto _L3 _L4 _L5 _L6 _L7 _L8 _L9 _L10 _L11
_L3:
        throw new StringContext.InvalidEscapeException(str, cur.elem);
_L6:
        '\\';
          goto _L12
_L5:
        39;
          goto _L12
_L4:
        34;
          goto _L12
_L10:
        13;
          goto _L12
_L8:
        12;
          goto _L12
_L9:
        10;
          goto _L12
_L11:
        9;
          goto _L12
_L7:
        8;
_L12:
        str;
        bldr$lzy;
        start;
        cur;
        idx;
        bitmap$0;
        output$1();
        continue; /* Loop/switch isn't completed */
_L2:
        idx.elem = idx.elem + 1;
        if(true) goto _L14; else goto _L13
_L13:
        return start.elem != 0 ? bldr$1(bldr$lzy, bitmap$0).append(str, start.elem, idx.elem).toString() : str;
    }

    public StringContext apply(Seq parts)
    {
        return new StringContext(parts);
    }

    public Option unapplySeq(StringContext x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.parts()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private final StringBuilder bldr$lzycompute$1(ObjectRef bldr$lzy$1, VolatileByteRef bitmap$0$1)
    {
        StringContext$ stringcontext$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0$1.elem & 1) == 0)
        {
            bldr$lzy$1.elem = new StringBuilder();
            bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return (StringBuilder)bldr$lzy$1.elem;
        stringcontext$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private final StringBuilder bldr$1(ObjectRef bldr$lzy$1, VolatileByteRef bitmap$0$1)
    {
        return (byte)(bitmap$0$1.elem & 1) != 0 ? (StringBuilder)bldr$lzy$1.elem : bldr$lzycompute$1(bldr$lzy$1, bitmap$0$1);
    }

    private final void output$1(char ch, String str$1, ObjectRef bldr$lzy$1, IntRef start$1, IntRef cur$1, IntRef idx$1, VolatileByteRef bitmap$0$1)
    {
        bldr$1(bldr$lzy$1, bitmap$0$1).append(str$1, start$1.elem, cur$1.elem);
        bldr$1(bldr$lzy$1, bitmap$0$1).append(ch);
        start$1.elem = idx$1.elem;
    }

    private StringContext$()
    {
    }

    public static final StringContext$ MODULE$ = this;

    static 
    {
        new StringContext$();
    }

    // Unreferenced inner class scala/StringContext$$anonfun$s$1

/* anonymous class */
    public class anonfun.s._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String str)
        {
            return StringContext$.MODULE$.treatEscapes(str);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/StringContext$$anonfun$raw$1

/* anonymous class */
    public class anonfun.raw._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(String x)
        {
            return (String)Predef$.MODULE$.identity(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
