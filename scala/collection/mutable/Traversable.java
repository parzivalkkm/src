// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Traversable.scala

package scala.collection.mutable;

import scala.Mutable;
import scala.collection.generic.GenericCompanion;

public interface Traversable
    extends scala.collection.Traversable, Mutable
{

    public abstract GenericCompanion companion();

    public abstract Traversable seq();
}
