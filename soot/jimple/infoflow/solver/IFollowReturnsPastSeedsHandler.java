// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IFollowReturnsPastSeedsHandler.java

package soot.jimple.infoflow.solver;

import soot.Unit;
import soot.jimple.infoflow.data.Abstraction;

public interface IFollowReturnsPastSeedsHandler
{

    public abstract void handleFollowReturnsPastSeeds(Abstraction abstraction, Unit unit, Abstraction abstraction1);
}
