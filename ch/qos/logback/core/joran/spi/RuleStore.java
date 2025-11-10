// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuleStore.java

package ch.qos.logback.core.joran.spi;

import java.util.function.Supplier;

// Referenced classes of package ch.qos.logback.core.joran.spi:
//            ElementSelector, ElementPath

public interface RuleStore
{

    public abstract void addRule(ElementSelector elementselector, String s)
        throws ClassNotFoundException;

    public abstract void addRule(ElementSelector elementselector, Supplier supplier);

    public abstract Supplier matchActions(ElementPath elementpath);

    public abstract void addTransparentPathPart(String s);
}
