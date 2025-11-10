// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppenderRefDependencyAnalyser.java

package ch.qos.logback.core.model.processor;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.AppenderRefModel;
import ch.qos.logback.core.model.Model;

// Referenced classes of package ch.qos.logback.core.model.processor:
//            ModelHandlerBase, ModelInterpretationContext, DependencyDefinition, ModelHandlerException

public class AppenderRefDependencyAnalyser extends ModelHandlerBase
{

    public AppenderRefDependencyAnalyser(Context context)
    {
        super(context);
    }

    protected Class getSupportedModelClass()
    {
        return ch/qos/logback/core/model/AppenderRefModel;
    }

    public void handle(ModelInterpretationContext mic, Model model)
        throws ModelHandlerException
    {
        AppenderRefModel appenderRefModel = (AppenderRefModel)model;
        String ref = mic.subst(appenderRefModel.getRef());
        Model depender;
        if(mic.isModelStackEmpty())
        {
            depender = appenderRefModel;
        } else
        {
            Model parentModel = mic.peekModel();
            depender = parentModel;
        }
        DependencyDefinition dd = new DependencyDefinition(depender, ref);
        mic.addDependencyDefinition(dd);
    }
}
