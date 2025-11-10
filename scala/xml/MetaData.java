// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MetaData.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.List$;
import scala.collection.immutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Equality, MetaData$, TopScope$, Node, 
//            Null$, Attribute, Utility$, NamespaceBinding, 
//            NodeSeq$, NodeSeq

public abstract class MetaData extends AbstractIterable
    implements Equality, Serializable
{

    public static MetaData update(MetaData metadata, NamespaceBinding namespacebinding, MetaData metadata1)
    {
        return MetaData$.MODULE$.update(metadata, namespacebinding, metadata1);
    }

    public static String getUniversalKey(MetaData metadata, NamespaceBinding namespacebinding)
    {
        return MetaData$.MODULE$.getUniversalKey(metadata, namespacebinding);
    }

    public static MetaData normalize(MetaData metadata, NamespaceBinding namespacebinding)
    {
        return MetaData$.MODULE$.normalize(metadata, namespacebinding);
    }

    public static MetaData concatenate(MetaData metadata, MetaData metadata1)
    {
        return MetaData$.MODULE$.concatenate(metadata, metadata1);
    }

    public boolean strict_$bang$eq(Equality other)
    {
        return Equality.class.strict_$bang$eq(this, other);
    }

    public int hashCode()
    {
        return Equality.class.hashCode(this);
    }

    public boolean equals(Object other)
    {
        return Equality.class.equals(this, other);
    }

    public final boolean xml_$eq$eq(Object other)
    {
        return Equality.class.xml_$eq$eq(this, other);
    }

    public final boolean xml_$bang$eq(Object other)
    {
        return Equality.class.xml_$bang$eq(this, other);
    }

    public MetaData append(MetaData updates, NamespaceBinding scope)
    {
        return MetaData$.MODULE$.update(this, scope, updates);
    }

    public NamespaceBinding append$default$2()
    {
        return TopScope$.MODULE$;
    }

    public abstract Seq apply(String s);

    public final Seq apply(String namespace_uri, Node owner, String key)
    {
        return apply(namespace_uri, owner.scope(), key);
    }

    public abstract Seq apply(String s, NamespaceBinding namespacebinding, String s1);

    public abstract MetaData copy(MetaData metadata);

    public abstract String getNamespace(Node node);

    public boolean hasNext()
    {
        Null$.MODULE$;
        MetaData metadata = next();
        if(Null$.MODULE$ != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(metadata == null) goto _L4; else goto _L3
_L2:
        metadata;
        equals();
        JVM INSTR ifeq 31;
           goto _L4 _L3
_L4:
        false;
          goto _L5
_L3:
        true;
_L5:
        return;
    }

    public int length()
    {
        return length(0);
    }

    public int length(int i)
    {
        return next().length(i + 1);
    }

    public abstract boolean isPrefixed();

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof MetaData)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public boolean strict_$eq$eq(Equality other)
    {
        Map map;
        Map map1;
        if(!(other instanceof MetaData))
            break MISSING_BLOCK_LABEL_50;
        MetaData metadata = (MetaData)other;
        map1 = asAttrMap();
        map1;
        map1;
        map = metadata.asAttrMap();
        JVM INSTR ifnonnull 33;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_25;
_L2:
        break MISSING_BLOCK_LABEL_33;
        JVM INSTR pop ;
        if(map != null)
            break MISSING_BLOCK_LABEL_44;
        break MISSING_BLOCK_LABEL_40;
        map;
        equals();
        JVM INSTR ifeq 44;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_40;
_L4:
        break MISSING_BLOCK_LABEL_44;
        flag = true;
        break MISSING_BLOCK_LABEL_53;
        boolean flag;
        flag = false;
        break MISSING_BLOCK_LABEL_53;
        flag = false;
        return flag;
    }

    public Seq basisForHashCode()
    {
        return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Map[] {
            asAttrMap()
        })));
    }

    public MetaData filter(Function1 f)
    {
        return BoxesRunTime.unboxToBoolean(f.apply(this)) ? copy(next().filter(f)) : next().filter(f);
    }

    public abstract String key();

    public abstract Seq value();

    public String prefixedKey()
    {
        String s;
label0:
        {
            if(this instanceof Attribute)
            {
                Attribute attribute = (Attribute)this;
                if(attribute.isPrefixed())
                {
                    s = (new StringBuilder()).append(attribute.pre()).append(":").append(key()).toString();
                    break label0;
                }
            }
            s = key();
        }
        return s;
    }

    public Map asAttrMap()
    {
        return iterator().map(new Serializable() {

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
).toMap(Predef$.MODULE$.conforms());
    }

    public abstract MetaData next();

    public final Option get(String key)
    {
        return Option$.MODULE$.apply(apply(key));
    }

    public final Option get(String uri, Node owner, String key)
    {
        return get(uri, owner.scope(), key);
    }

    public final Option get(String uri, NamespaceBinding scope, String key)
    {
        return Option$.MODULE$.apply(apply(uri, scope, key));
    }

    public String toString1()
    {
        return Utility$.MODULE$.sbToString(new Serializable() {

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
                if(MetaData.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MetaData.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public abstract void toString1(StringBuilder stringbuilder);

    public String toString()
    {
        return Utility$.MODULE$.sbToString(new Serializable() {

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
                if(MetaData.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MetaData.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        sb.append(' ');
        toString1(sb);
        return next().buildString(sb);
    }

    public abstract boolean wellformed(NamespaceBinding namespacebinding);

    public abstract MetaData remove(String s);

    public abstract MetaData remove(String s, NamespaceBinding namespacebinding, String s1);

    public final MetaData remove(String namespace, Node owner, String key)
    {
        return remove(namespace, owner.scope(), key);
    }

    public volatile Object filter(Function1 p)
    {
        return filter(p);
    }

    public MetaData()
    {
        Equality.class.$init$(this);
    }
}
