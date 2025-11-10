// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CanBuildFrom.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;

public interface CanBuildFrom
{

    public abstract Builder apply(Object obj);

    public abstract Builder apply();
}
