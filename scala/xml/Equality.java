// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equality.scala

package scala.xml;

import scala.Equals;
import scala.collection.Seq;

public interface Equality
    extends Equals
{

    public abstract Seq basisForHashCode();

    public abstract boolean strict_$eq$eq(Equality equality);

    public abstract boolean strict_$bang$eq(Equality equality);

    public abstract boolean canEqual(Object obj);

    public abstract int hashCode();

    public abstract boolean equals(Object obj);

    public abstract boolean xml_$eq$eq(Object obj);

    public abstract boolean xml_$bang$eq(Object obj);
}
