// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NOPModelHandler.java

package ch.qos.logback.core.model.processor;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.Model;

// Referenced classes of package ch.qos.logback.core.model.processor:
//            ModelHandlerBase, ModelInterpretationContext

public class NOPModelHandler extends ModelHandlerBase
{

    public NOPModelHandler(Context context)
    {
        super(context);
    }

    public static NOPModelHandler makeInstance(Context context, ModelInterpretationContext ic)
    {
        return new NOPModelHandler(context);
    }

    public void handle(ModelInterpretationContext modelinterpretationcontext, Model model1)
    {
    }
}
