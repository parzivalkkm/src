// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterestCallback.java

package heros.fieldsens;


// Referenced classes of package heros.fieldsens:
//            PerAccessPathMethodAnalyzer, Resolver

public interface InterestCallback
{

    public abstract void interest(PerAccessPathMethodAnalyzer peraccesspathmethodanalyzer, Resolver resolver);

    public abstract void canBeResolvedEmpty();
}
