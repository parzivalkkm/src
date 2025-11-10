// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConvexHullGenerator2D.java

package org.apache.commons.math3.geometry.euclidean.twod.hull;

import java.util.Collection;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.geometry.hull.ConvexHullGenerator;

// Referenced classes of package org.apache.commons.math3.geometry.euclidean.twod.hull:
//            ConvexHull2D

public interface ConvexHullGenerator2D
    extends ConvexHullGenerator
{

    public abstract ConvexHull2D generate(Collection collection)
        throws NullArgumentException, ConvergenceException;
}
