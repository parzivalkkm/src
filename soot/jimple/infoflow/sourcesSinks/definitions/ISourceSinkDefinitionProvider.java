// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ISourceSinkDefinitionProvider.java

package soot.jimple.infoflow.sourcesSinks.definitions;

import java.util.Collection;

public interface ISourceSinkDefinitionProvider
{

    public abstract Collection getSources();

    public abstract Collection getSinks();

    public abstract Collection getAllMethods();
}
