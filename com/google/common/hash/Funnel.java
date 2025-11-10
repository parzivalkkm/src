// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Funnel.java

package com.google.common.hash;

import java.io.Serializable;

// Referenced classes of package com.google.common.hash:
//            PrimitiveSink

public interface Funnel
    extends Serializable
{

    public abstract void funnel(Object obj, PrimitiveSink primitivesink);
}
