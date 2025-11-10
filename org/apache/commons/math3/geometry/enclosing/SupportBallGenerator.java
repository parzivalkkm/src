// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SupportBallGenerator.java

package org.apache.commons.math3.geometry.enclosing;

import java.util.List;

// Referenced classes of package org.apache.commons.math3.geometry.enclosing:
//            EnclosingBall

public interface SupportBallGenerator
{

    public abstract EnclosingBall ballOnSupport(List list);
}
