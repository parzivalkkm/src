// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvexHullGenerator.java

package org.apache.commons.math3.geometry.hull;

import java.util.Collection;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.NullArgumentException;

// Referenced classes of package org.apache.commons.math3.geometry.hull:
//            ConvexHull

public interface ConvexHullGenerator
{

    public abstract ConvexHull generate(Collection collection)
        throws NullArgumentException, ConvergenceException;
}
