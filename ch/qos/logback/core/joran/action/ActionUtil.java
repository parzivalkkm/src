// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ActionUtil.java

package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.processor.ModelInterpretationContext;
import ch.qos.logback.core.util.OptionHelper;

public class ActionUtil
{
    public static final class Scope extends Enum
    {

        public static Scope[] values()
        {
            return (Scope[])$VALUES.clone();
        }

        public static Scope valueOf(String name)
        {
            return (Scope)Enum.valueOf(ch/qos/logback/core/joran/action/ActionUtil$Scope, name);
        }

        private static Scope[] $values()
        {
            return (new Scope[] {
                LOCAL, CONTEXT, SYSTEM
            });
        }

        public static final Scope LOCAL = new Scope("LOCAL", 0);
        public static final Scope CONTEXT = new Scope("CONTEXT", 1);
        public static final Scope SYSTEM = new Scope("SYSTEM", 2);
        private static final Scope $VALUES[] = $values();


        private Scope(String s, int i)
        {
            super(s, i);
        }
    }


    public ActionUtil()
    {
    }

    public static Scope stringToScope(String scopeStr)
    {
        if(Scope.SYSTEM.toString().equalsIgnoreCase(scopeStr))
            return Scope.SYSTEM;
        if(Scope.CONTEXT.toString().equalsIgnoreCase(scopeStr))
            return Scope.CONTEXT;
        else
            return Scope.LOCAL;
    }

    public static void setProperty(ModelInterpretationContext ic, String key, String value, Scope scope)
    {
        static class _cls1
        {

            static final int $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[];

            static 
            {
                $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope = new int[Scope.values().length];
                try
                {
                    $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[Scope.LOCAL.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[Scope.CONTEXT.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$ch$qos$logback$core$joran$action$ActionUtil$Scope[Scope.SYSTEM.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
            }
        }

        switch(_cls1..SwitchMap.ch.qos.logback.core.joran.action.ActionUtil.Scope[scope.ordinal()])
        {
        case 1: // '\001'
            ic.addSubstitutionProperty(key, value);
            break;

        case 2: // '\002'
            ic.getContext().putProperty(key, value);
            break;

        case 3: // '\003'
            OptionHelper.setSystemProperty(ic, key, value);
            break;
        }
    }
}
