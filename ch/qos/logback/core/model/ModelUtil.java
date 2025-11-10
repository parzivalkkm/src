// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelUtil.java

package ch.qos.logback.core.model;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.joran.action.ActionUtil;
import ch.qos.logback.core.model.processor.ModelInterpretationContext;
import ch.qos.logback.core.util.ContextUtil;
import ch.qos.logback.core.util.OptionHelper;
import java.util.Properties;

// Referenced classes of package ch.qos.logback.core.model:
//            Model

public class ModelUtil
{

    public ModelUtil()
    {
    }

    public static void resetForReuse(Model model)
    {
        if(model == null)
        {
            return;
        } else
        {
            model.resetForReuse();
            return;
        }
    }

    public static void setProperty(ModelInterpretationContext mic, String key, String value, ch.qos.logback.core.joran.action.ActionUtil.Scope scope)
    {
        static class _cls1
        {

            static final int $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[];

            static 
            {
                $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope = new int[ch.qos.logback.core.joran.action.ActionUtil.Scope.values().length];
                try
                {
                    $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[ch.qos.logback.core.joran.action.ActionUtil.Scope.LOCAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[ch.qos.logback.core.joran.action.ActionUtil.Scope.CONTEXT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[ch.qos.logback.core.joran.action.ActionUtil.Scope.SYSTEM.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls1..SwitchMap.ch.qos.logback.core.joran.action.ActionUtil.Scope[scope.ordinal()])
        {
        case 1: // '\001'
            mic.addSubstitutionProperty(key, value);
            break;

        case 2: // '\002'
            mic.getContext().putProperty(key, value);
            break;

        case 3: // '\003'
            OptionHelper.setSystemProperty(mic, key, value);
            break;
        }
    }

    public static void setProperties(ModelInterpretationContext ic, Properties props, ch.qos.logback.core.joran.action.ActionUtil.Scope scope)
    {
        switch(_cls1..SwitchMap.ch.qos.logback.core.joran.action.ActionUtil.Scope[scope.ordinal()])
        {
        case 1: // '\001'
            ic.addSubstitutionProperties(props);
            break;

        case 2: // '\002'
            ContextUtil cu = new ContextUtil(ic.getContext());
            cu.addProperties(props);
            break;

        case 3: // '\003'
            OptionHelper.setSystemProperties(ic, props);
            break;
        }
    }
}
