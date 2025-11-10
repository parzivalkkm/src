// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogbackClassicDefaultNestedComponentRules.java

package ch.qos.logback.classic.model.processor;

import ch.qos.logback.classic.PatternLayout;
import ch.qos.logback.classic.boolex.JaninoEventEvaluator;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.UnsynchronizedAppenderBase;
import ch.qos.logback.core.filter.EvaluatorFilter;
import ch.qos.logback.core.joran.spi.DefaultNestedComponentRegistry;
import ch.qos.logback.core.joran.util.ParentTag_Tag_Class_Tuple;
import ch.qos.logback.core.net.ssl.*;
import java.util.ArrayList;
import java.util.List;

public class LogbackClassicDefaultNestedComponentRules
{

    public LogbackClassicDefaultNestedComponentRules()
    {
    }

    public static void addDefaultNestedComponentRegistryRules(DefaultNestedComponentRegistry registry)
    {
        registry.add(ch/qos/logback/core/AppenderBase, "layout", ch/qos/logback/classic/PatternLayout);
        registry.add(ch/qos/logback/core/UnsynchronizedAppenderBase, "layout", ch/qos/logback/classic/PatternLayout);
        registry.add(ch/qos/logback/core/AppenderBase, "encoder", ch/qos/logback/classic/encoder/PatternLayoutEncoder);
        registry.add(ch/qos/logback/core/UnsynchronizedAppenderBase, "encoder", ch/qos/logback/classic/encoder/PatternLayoutEncoder);
        registry.add(ch/qos/logback/core/filter/EvaluatorFilter, "evaluator", ch/qos/logback/classic/boolex/JaninoEventEvaluator);
        SSLNestedComponentRegistryRules.addDefaultNestedComponentRegistryRules(registry);
    }

    public static List createTuplesList()
    {
        List tupleList = new ArrayList();
        tupleList.add(new ParentTag_Tag_Class_Tuple("appender", "encoder", ch/qos/logback/classic/encoder/PatternLayoutEncoder.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("appender", "layout", ch/qos/logback/classic/PatternLayout.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("receiver", "ssl", ch/qos/logback/core/net/ssl/SSLConfiguration.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("ssl", "parameters", ch/qos/logback/core/net/ssl/SSLParametersConfiguration.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("ssl", "keyStore", ch/qos/logback/core/net/ssl/KeyStoreFactoryBean.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("ssl", "trustStore", ch/qos/logback/core/net/ssl/KeyManagerFactoryFactoryBean.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("ssl", "keyManagerFactory", ch/qos/logback/core/net/ssl/SSLParametersConfiguration.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("ssl", "trustManagerFactory", ch/qos/logback/core/net/ssl/TrustManagerFactoryFactoryBean.getName()));
        tupleList.add(new ParentTag_Tag_Class_Tuple("ssl", "secureRandom", ch/qos/logback/core/net/ssl/SecureRandomFactoryBean.getName()));
        return tupleList;
    }

    public static List TUPLES_LIST = createTuplesList();

}
