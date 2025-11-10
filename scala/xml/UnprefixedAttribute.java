// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnprefixedAttribute.scala

package scala.xml;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.mutable.StringBuilder;
import scala.runtime.Null$;

// Referenced classes of package scala.xml:
//            MetaData, Attribute, UnprefixedAttribute$, Text$, 
//            Text, NamespaceBinding, Node

public class UnprefixedAttribute extends MetaData
    implements Attribute
{

    public static Some unapply(UnprefixedAttribute unprefixedattribute)
    {
        return UnprefixedAttribute$.MODULE$.unapply(unprefixedattribute);
    }

    public MetaData remove(String key)
    {
        return Attribute.class.remove(this, key);
    }

    public MetaData remove(String namespace, NamespaceBinding scope, String key)
    {
        return Attribute.class.remove(this, namespace, scope, key);
    }

    public boolean isPrefixed()
    {
        return Attribute.class.isPrefixed(this);
    }

    public boolean wellformed(NamespaceBinding scope)
    {
        return Attribute.class.wellformed(this, scope);
    }

    public Iterator iterator()
    {
        return Attribute.class.iterator(this);
    }

    public int size()
    {
        return Attribute.class.size(this);
    }

    public void toString1(StringBuilder sb)
    {
        Attribute.class.toString1(this, sb);
    }

    public String key()
    {
        return key;
    }

    public Seq value()
    {
        return value;
    }

    public final Null$ pre()
    {
        return null;
    }

    public MetaData next()
    {
        return next;
    }

    public UnprefixedAttribute copy(MetaData next)
    {
        return new UnprefixedAttribute(key(), value(), next);
    }

    public final String getNamespace(Node owner)
    {
        return null;
    }

    public Seq apply(String key)
    {
        key;
        String s = key();
        if(key != null) goto _L2; else goto _L1
_L1:
        JVM INSTR pop ;
        if(s == null) goto _L4; else goto _L3
_L2:
        s;
        equals();
        JVM INSTR ifeq 32;
           goto _L4 _L3
_L4:
        value();
          goto _L5
_L3:
        next().apply(key);
_L5:
        return;
    }

    public Seq apply(String namespace, NamespaceBinding scope, String key)
    {
        return next().apply(namespace, scope, key);
    }

    public volatile MetaData copy(MetaData next)
    {
        return copy(next);
    }

    public volatile Attribute copy(MetaData next)
    {
        return copy(next);
    }

    public final volatile String pre()
    {
        return null;
    }

    public UnprefixedAttribute(String key, Seq value, MetaData next1)
    {
        this.key = key;
        this.value = value;
        super();
        Attribute.class.$init$(this);
        next = value == null ? next1.remove(key) : next1;
    }

    public UnprefixedAttribute(String key, String value, MetaData next)
    {
        this(key, ((Seq) (value == null ? null : ((Seq) (Text$.MODULE$.apply(value))))), next);
    }

    public UnprefixedAttribute(String key, Option value, MetaData next)
    {
        scala.Predef..less.colon.less less1 = Predef$.MODULE$.conforms();
        this(key, (Seq)(value.isEmpty() ? less1.apply(null) : value.get()), next);
    }

    private final String key;
    private final Seq value;
    private final Null$ pre;
    private final MetaData next;
}
