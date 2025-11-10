// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConfigurationModelHandler.java

package ch.qos.logback.classic.model.processor;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.model.ConfigurationModel;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.ModelConstants;
import ch.qos.logback.core.model.processor.ModelHandlerBase;
import ch.qos.logback.core.model.processor.ModelInterpretationContext;
import ch.qos.logback.core.status.OnConsoleStatusListener;
import ch.qos.logback.core.util.*;

public class ConfigurationModelHandler extends ModelHandlerBase
{

    public ConfigurationModelHandler(Context context)
    {
        super(context);
    }

    public static ModelHandlerBase makeInstance(Context context, ModelInterpretationContext mic)
    {
        return new ConfigurationModelHandler(context);
    }

    protected Class getSupportedModelClass()
    {
        return ch/qos/logback/classic/model/ConfigurationModel;
    }

    public void handle(ModelInterpretationContext mic, Model model)
    {
        ConfigurationModel configurationModel = (ConfigurationModel)model;
        String debugAttrib = OptionHelper.getSystemProperty("logback.debug", null);
        if(debugAttrib == null)
            debugAttrib = mic.subst(configurationModel.getDebugStr());
        if(!OptionHelper.isNullOrEmpty(debugAttrib) && !debugAttrib.equalsIgnoreCase(Boolean.FALSE.toString()) && !debugAttrib.equalsIgnoreCase("null"))
            StatusListenerConfigHelper.addOnConsoleListenerInstance(context, new OnConsoleStatusListener());
        processScanAttrib(mic, configurationModel);
        LoggerContext lc = (LoggerContext)context;
        boolean packagingData = OptionHelper.toBoolean(mic.subst(configurationModel.getPackagingDataStr()), false);
        lc.setPackagingDataEnabled(packagingData);
        ContextUtil contextUtil = new ContextUtil(context);
        contextUtil.addGroovyPackages(lc.getFrameworkPackages());
    }

    protected void processScanAttrib(ModelInterpretationContext mic, ConfigurationModel configurationModel)
    {
        String scanStr = mic.subst(configurationModel.getScanStr());
        if(!OptionHelper.isNullOrEmpty(scanStr) && !"false".equalsIgnoreCase(scanStr))
            addInfo("Skipping ReconfigureOnChangeTask registration");
    }

    static final Duration SCAN_PERIOD_DEFAULT = Duration.buildByMinutes(1.0D);

}
