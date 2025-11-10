// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrefixedAttribute.scala

package scala.xml;

import scala.*;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml:
//            MetaData, Attribute, PrefixedAttribute$, Node, 
//            NamespaceBinding, Text$, Text

public class PrefixedAttribute extends MetaData
    implements Attribute
{

    public static Some unapply(PrefixedAttribute prefixedattribute)
    {
        return PrefixedAttribute$.MODULE$.unapply(prefixedattribute);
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

    public String pre()
    {
        return pre;
    }

    public String key()
    {
        return key;
    }

    public Seq value()
    {
        return value;
    }

    public MetaData next1()
    {
        return next1;
    }

    public MetaData next()
    {
        return next;
    }

    public PrefixedAttribute copy(MetaData next)
    {
        return new PrefixedAttribute(pre(), key(), value(), next);
    }

    public String getNamespace(Node owner)
    {
        return owner.getNamespace(pre());
    }

    public Seq apply(String key)
    {
        return next().apply(key);
    }

    public Seq apply(String namespace, NamespaceBinding scope, String key)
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
        JVM INSTR ifeq 62;
           goto _L4 _L3
_L4:
        String s1 = scope.getURI(pre());
        s1;
        if(s1 != null) goto _L6; else goto _L5
_L5:
        JVM INSTR pop ;
        if(namespace == null) goto _L7; else goto _L3
_L6:
        namespace;
        equals();
        JVM INSTR ifeq 62;
           goto _L7 _L3
_L7:
        value();
          goto _L8
_L3:
        next().apply(namespace, scope, key);
_L8:
        return;
    }

    public volatile MetaData copy(MetaData next)
    {
        return copy(next);
    }

    public volatile Attribute copy(MetaData next)
    {
        return copy(next);
    }

    public PrefixedAttribute(String pre, String key, Seq value, MetaData next1)
    {
        this.pre = pre;
        this.key = key;
        this.value = value;
        this.next1 = next1;
        super();
        Attribute.class.$init$(this);
        next = value == null ? next1.remove(key) : next1;
    }

    public PrefixedAttribute(String pre, String key, String value, MetaData next)
    {
        this(pre, key, ((Seq) (value == null ? null : ((Seq) (Text$.MODULE$.apply(value))))), next);
    }

    public PrefixedAttribute(String pre, String key, Option value, MetaData next)
    {
        scala.Predef..less.colon.less less1 = Predef$.MODULE$.conforms();
        this(pre, key, (Seq)(value.isEmpty() ? less1.apply(null) : value.get()), next);
    }

    private final String pre;
    private final String key;
    private final Seq value;
    private final MetaData next1;
    private final MetaData next;
}
