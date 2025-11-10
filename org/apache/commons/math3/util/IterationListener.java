// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterationListener.java

package org.apache.commons.math3.util;

import java.util.EventListener;

// Referenced classes of package org.apache.commons.math3.util:
//            IterationEvent

public interface IterationListener
    extends EventListener
{

    public abstract void initializationPerformed(IterationEvent iterationevent);

    public abstract void iterationPerformed(IterationEvent iterationevent);

    public abstract void iterationStarted(IterationEvent iterationevent);

    public abstract void terminationPerformed(IterationEvent iterationevent);
}
