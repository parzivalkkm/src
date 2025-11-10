// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HasNewBuilder.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;

public interface HasNewBuilder
{

    public abstract Builder newBuilder();
}
