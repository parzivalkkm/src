// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attribute.scala

package scala.xml;

import scala.Serializable;
import scala.collection.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.xml:
//            MetaData, NamespaceBinding, Node

public interface Attribute
{

    public abstract String pre();

    public abstract String key();

    public abstract Seq value();

    public abstract MetaData next();

    public abstract Seq apply(String s);

    public abstract Seq apply(String s, NamespaceBinding namespacebinding, String s1);

    public abstract Attribute copy(MetaData metadata);

    public abstract MetaData remove(String s);

    public abstract MetaData remove(String s, NamespaceBinding namespacebinding, String s1);

    public abstract boolean isPrefixed();

    public abstract String getNamespace(Node node);

    public abstract boolean wellformed(NamespaceBinding namespacebinding);

    public abstract Iterator iterator();

    public abstract int size();

    public abstract void toString1(StringBuilder stringbuilder);

    // Unreferenced inner class scala/xml/Attribute$$anonfun$iterator$1

/* anonymous class */
    public class .anonfun.iterator._cls1 extends AbstractFunction0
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
                if(Attribute.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Attribute.this;
                    super();
                    return;
                }
            }
    }

}
