// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParamModelHandler.java

package ch.qos.logback.core.joran;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.joran.util.PropertySetter;
import ch.qos.logback.core.joran.util.beans.BeanDescriptionCache;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.ParamModel;
import ch.qos.logback.core.model.processor.*;

public class ParamModelHandler extends ModelHandlerBase
{

    public ParamModelHandler(Context context, BeanDescriptionCache beanDescriptionCache)
    {
        super(context);
        this.beanDescriptionCache = beanDescriptionCache;
    }

    public static ModelHandlerBase makeInstance(Context context, ModelInterpretationContext ic)
    {
        return new ParamModelHandler(context, ic.getBeanDescriptionCache());
    }

    protected Class getSupportedModelClass()
    {
        return ch/qos/logback/core/model/ParamModel;
    }

    public void handle(ModelInterpretationContext intercon, Model model)
        throws ModelHandlerException
    {
        ParamModel paramModel = (ParamModel)model;
        String valueStr = intercon.subst(paramModel.getValue());
        Object o = intercon.peekObject();
        PropertySetter propSetter = new PropertySetter(beanDescriptionCache, o);
        propSetter.setContext(context);
        String finalName = intercon.subst(paramModel.getName());
        propSetter.setProperty(finalName, valueStr);
    }

    private final BeanDescriptionCache beanDescriptionCache;
}
