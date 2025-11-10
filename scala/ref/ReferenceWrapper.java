// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceWrapper.scala

package scala.ref;

import java.lang.ref.Reference;
import scala.Option;
import scala.Proxy;

// Referenced classes of package scala.ref:
//            Reference

public interface ReferenceWrapper
    extends scala.ref.Reference, Proxy
{

    public abstract Reference underlying();

    public abstract Option get();

    public abstract Object apply();

    public abstract void clear();

    public abstract boolean enqueue();

    public abstract boolean isEnqueued();

    public abstract Reference self();
}
