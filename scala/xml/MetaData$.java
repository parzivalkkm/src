// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MetaData.scala

package scala.xml;

import scala.*;
import scala.collection.generic.GenericCompanion;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.Set;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Null$, MetaData, PrefixedAttribute, NamespaceBinding, 
//            UnprefixedAttribute, NodeSeq$, NodeSeq

public final class MetaData$
    implements Serializable
{

    public final MetaData concatenate(MetaData attribs, MetaData new_tail)
    {
        do
        {
            if(attribs == Null$.MODULE$)
                return new_tail;
            new_tail = attribs.copy(new_tail);
            attribs = attribs.next();
        } while(true);
    }

    public MetaData normalize(MetaData attribs, NamespaceBinding scope)
    {
        return iterate$1(attribs, Null$.MODULE$, (Set)Predef$.MODULE$.Set().apply(Nil$.MODULE$), scope);
    }

    public String getUniversalKey(MetaData attrib, NamespaceBinding scope)
    {
label0:
        {
            String s;
            if(attrib instanceof PrefixedAttribute)
            {
                PrefixedAttribute prefixedattribute = (PrefixedAttribute)attrib;
                s = (new StringBuilder()).append(scope.getURI(prefixedattribute.pre())).append(prefixedattribute.key()).toString();
            } else
            {
                if(!(attrib instanceof UnprefixedAttribute))
                    break label0;
                UnprefixedAttribute unprefixedattribute = (UnprefixedAttribute)attrib;
                s = unprefixedattribute.key();
            }
            return s;
        }
        throw new MatchError(attrib);
    }

    public MetaData update(MetaData attribs, NamespaceBinding scope, MetaData updates)
    {
        return normalize(concatenate(updates, attribs), scope);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private final String key$lzycompute$1(NamespaceBinding scope$1, MetaData md$1, ObjectRef key$lzy$1, VolatileByteRef bitmap$0$1)
    {
        MetaData$ metadata$ = this;
        JVM INSTR monitorenter ;
        if((byte)(bitmap$0$1.elem & 1) == 0)
        {
            key$lzy$1.elem = getUniversalKey(md$1, scope$1);
            bitmap$0$1.elem = (byte)(bitmap$0$1.elem | 1);
        }
        this;
        JVM INSTR monitorexit ;
        return (String)key$lzy$1.elem;
        metadata$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private final String key$1(NamespaceBinding scope$1, MetaData md$1, ObjectRef key$lzy$1, VolatileByteRef bitmap$0$1)
    {
        return (byte)(bitmap$0$1.elem & 1) != 0 ? (String)key$lzy$1.elem : key$lzycompute$1(scope$1, md$1, key$lzy$1, bitmap$0$1);
    }

    private final MetaData iterate$1(MetaData md, MetaData normalized_attribs, Set set, NamespaceBinding scope$1)
    {
_L5:
        ObjectRef key$lzy;
        VolatileByteRef bitmap$0;
        key$lzy = new ObjectRef(null);
        bitmap$0 = new VolatileByteRef((byte)0);
        if(md != Null$.MODULE$) goto _L2; else goto _L1
_L1:
        normalized_attribs;
          goto _L3
_L2:
        if(md.value() != null && !set.apply(key$1(scope$1, md, key$lzy, bitmap$0)))
            break; /* Loop/switch isn't completed */
        md = md.next();
        if(true) goto _L5; else goto _L4
_L4:
        md.copy(iterate$1(md.next(), normalized_attribs, (Set)set.$plus(key$1(scope$1, md, key$lzy, bitmap$0)), scope$1));
_L3:
        return;
    }

    private MetaData$()
    {
    }

    public static final MetaData$ MODULE$ = this;

    static 
    {
        new MetaData$();
    }

    // Unreferenced inner class scala/xml/MetaData$$anonfun$toString$1

/* anonymous class */
    public class anonfun.toString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            $outer.buildString(sb);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MetaData $outer;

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


    // Unreferenced inner class scala/xml/MetaData$$anonfun$asAttrMap$1

/* anonymous class */
    public class anonfun.asAttrMap._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(MetaData x)
        {
            return new Tuple2(x.prefixedKey(), NodeSeq$.MODULE$.seqToNodeSeq(x.value()).text());
        }

        public final volatile Object apply(Object v1)
        {
            return apply((MetaData)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/xml/MetaData$$anonfun$toString1$1

/* anonymous class */
    public class anonfun.toString1._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            $outer.toString1(sb);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MetaData $outer;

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
