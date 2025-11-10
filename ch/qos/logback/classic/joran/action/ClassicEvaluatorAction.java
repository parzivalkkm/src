// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassicEvaluatorAction.java

package ch.qos.logback.classic.joran.action;

import ch.qos.logback.classic.boolex.JaninoEventEvaluator;
import ch.qos.logback.core.joran.action.EventEvaluatorAction;

public class ClassicEvaluatorAction extends EventEvaluatorAction
{

    public ClassicEvaluatorAction()
    {
    }

    protected String defaultClassName()
    {
        return ch/qos/logback/classic/boolex/JaninoEventEvaluator.getName();
    }
}
