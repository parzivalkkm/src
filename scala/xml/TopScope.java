// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopScope.scala

package scala.xml;

import scala.collection.Iterator;
import scala.collection.Seq;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml:
//            TopScope$, NamespaceBinding, Equality

public final class TopScope
{

    public static void buildString(StringBuilder stringbuilder, NamespaceBinding namespacebinding)
    {
        TopScope$.MODULE$.buildString(stringbuilder, namespacebinding);
    }

    public static String buildString(NamespaceBinding namespacebinding)
    {
        return TopScope$.MODULE$.buildString(namespacebinding);
    }

    public static String toString()
    {
        return TopScope$.MODULE$.toString();
    }

    public static String getPrefix(String s)
    {
        return TopScope$.MODULE$.getPrefix(s);
    }

    public static String getURI(String s)
    {
        return TopScope$.MODULE$.getURI(s);
    }

    public static boolean xml_$bang$eq(Object obj)
    {
        return TopScope$.MODULE$.xml_$bang$eq(obj);
    }

    public static boolean xml_$eq$eq(Object obj)
    {
        return TopScope$.MODULE$.xml_$eq$eq(obj);
    }

    public static boolean equals(Object obj)
    {
        return TopScope$.MODULE$.equals(obj);
    }

    public static int hashCode()
    {
        return TopScope$.MODULE$.hashCode();
    }

    public static boolean strict_$bang$eq(Equality equality)
    {
        return TopScope$.MODULE$.strict_$bang$eq(equality);
    }

    public static Iterator productIterator()
    {
        return TopScope$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return TopScope$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return TopScope$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return TopScope$.MODULE$.productPrefix();
    }

    public static NamespaceBinding copy$default$3()
    {
        return TopScope$.MODULE$.copy$default$3();
    }

    public static String copy$default$2()
    {
        return TopScope$.MODULE$.copy$default$2();
    }

    public static String copy$default$1()
    {
        return TopScope$.MODULE$.copy$default$1();
    }

    public static NamespaceBinding copy(String s, String s1, NamespaceBinding namespacebinding)
    {
        return TopScope$.MODULE$.copy(s, s1, namespacebinding);
    }

    public static Seq basisForHashCode()
    {
        return TopScope$.MODULE$.basisForHashCode();
    }

    public static boolean strict_$eq$eq(Equality equality)
    {
        return TopScope$.MODULE$.strict_$eq$eq(equality);
    }

    public static boolean canEqual(Object obj)
    {
        return TopScope$.MODULE$.canEqual(obj);
    }

    public static NamespaceBinding parent()
    {
        return TopScope$.MODULE$.parent();
    }

    public static String uri()
    {
        return TopScope$.MODULE$.uri();
    }

    public static String prefix()
    {
        return TopScope$.MODULE$.prefix();
    }
}
