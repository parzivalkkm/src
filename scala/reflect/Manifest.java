// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Manifest.scala

package scala.reflect;

import scala.collection.immutable.List;

// Referenced classes of package scala.reflect:
//            ClassTag

public interface Manifest
    extends ClassTag
{

    public abstract List typeArguments();

    public abstract Manifest arrayManifest();

    public abstract boolean canEqual(Object obj);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();
}
