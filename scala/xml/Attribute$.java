// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attribute.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.xml:
//            PrefixedAttribute, PrefixedAttribute$, UnprefixedAttribute, UnprefixedAttribute$, 
//            Attribute, MetaData

public final class Attribute$
    implements Serializable
{

    public Option unapply(Attribute x)
    {
        Object obj;
label0:
        {
            if(x instanceof PrefixedAttribute)
            {
                PrefixedAttribute prefixedattribute = (PrefixedAttribute)x;
                Some some = PrefixedAttribute$.MODULE$.unapply(prefixedattribute);
                if(!some.isEmpty())
                {
                    obj = new Some(new Tuple3(((Tuple4)some.get())._2(), ((Tuple4)some.get())._3(), ((Tuple4)some.get())._4()));
                    break label0;
                }
            }
            if(x instanceof UnprefixedAttribute)
            {
                UnprefixedAttribute unprefixedattribute = (UnprefixedAttribute)x;
                Some some1 = UnprefixedAttribute$.MODULE$.unapply(unprefixedattribute);
                if(!some1.isEmpty())
                {
                    obj = new Some(new Tuple3(((Tuple3)some1.get())._1(), ((Tuple3)some1.get())._2(), ((Tuple3)some1.get())._3()));
                    break label0;
                }
            }
            obj = None$.MODULE$;
        }
        return ((Option) (obj));
    }

    public Attribute apply(String key, Seq value, MetaData next)
    {
        return new UnprefixedAttribute(key, value, next);
    }

    public Attribute apply(String pre, String key, String value, MetaData next)
    {
        if(pre == null) goto _L2; else goto _L1
_L1:
        pre;
        if(pre != null) goto _L4; else goto _L3
_L3:
        JVM INSTR pop ;
        if("" == null) goto _L2; else goto _L5
_L4:
        "";
        equals();
        JVM INSTR ifeq 40;
           goto _L2 _L5
_L2:
        new UnprefixedAttribute(key, value, next);
          goto _L6
_L5:
        new PrefixedAttribute(pre, key, value, next);
_L6:
        return;
    }

    public Attribute apply(String pre, String key, Seq value, MetaData next)
    {
        if(pre == null) goto _L2; else goto _L1
_L1:
        pre;
        if(pre != null) goto _L4; else goto _L3
_L3:
        JVM INSTR pop ;
        if("" == null) goto _L2; else goto _L5
_L4:
        "";
        equals();
        JVM INSTR ifeq 40;
           goto _L2 _L5
_L2:
        new UnprefixedAttribute(key, value, next);
          goto _L6
_L5:
        new PrefixedAttribute(pre, key, value, next);
_L6:
        return;
    }

    public Attribute apply(Option pre, String key, Seq value, MetaData next)
    {
        None$.MODULE$;
        if(None$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_15;
        JVM INSTR pop ;
        if(pre != null)
            break MISSING_BLOCK_LABEL_38;
        break MISSING_BLOCK_LABEL_22;
        pre;
        equals();
        JVM INSTR ifeq 38;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_22;
_L2:
        break MISSING_BLOCK_LABEL_38;
        Object obj;
        obj = new UnprefixedAttribute(key, value, next);
        break MISSING_BLOCK_LABEL_72;
        if(!(pre instanceof Some))
            break MISSING_BLOCK_LABEL_75;
        Some some = (Some)pre;
        obj = new PrefixedAttribute((String)some.x(), key, value, next);
        return ((Attribute) (obj));
        throw new MatchError(pre);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Attribute$()
    {
    }

    public static final Attribute$ MODULE$ = this;

    static 
    {
        new Attribute$();
    }

    // Unreferenced inner class scala/xml/Attribute$$anonfun$iterator$1

/* anonymous class */
    public class anonfun.iterator._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Iterator apply()
        {
            return $outer.next().iterator();
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final Attribute $outer;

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
