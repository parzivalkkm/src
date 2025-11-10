// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewRuleProvider.java

package ch.qos.logback.core.joran.spi;

import ch.qos.logback.core.model.processor.DefaultProcessor;

// Referenced classes of package ch.qos.logback.core.joran.spi:
//            RuleStore

public interface NewRuleProvider
{

    public abstract void addPathActionAssociations(RuleStore rulestore);

    public abstract void addModelHandlerAssociations(DefaultProcessor defaultprocessor);

    public abstract void addModelAnalyserAssociations(DefaultProcessor defaultprocessor);
}
