// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleMethodSource.java

package soot.shimple;

import soot.*;

// Referenced classes of package soot.shimple:
//            Shimple

public class ShimpleMethodSource
    implements MethodSource
{

    public ShimpleMethodSource(MethodSource ms)
    {
        this.ms = ms;
    }

    public Body getBody(SootMethod m, String phaseName)
    {
        Body b = ms.getBody(m, phaseName);
        return b != null ? Shimple.v().newBody(b) : null;
    }

    MethodSource ms;
}
