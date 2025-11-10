// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NOPSiftModelHandler.java

package ch.qos.logback.core.sift;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.model.Model;
import ch.qos.logback.core.model.SiftModel;
import ch.qos.logback.core.model.processor.*;

public class NOPSiftModelHandler extends ModelHandlerBase
{

    public NOPSiftModelHandler(Context context)
    {
        super(context);
    }

    public static NOPSiftModelHandler makeInstance(Context context, ModelInterpretationContext ic)
    {
        return new NOPSiftModelHandler(context);
    }

    protected Class getSupportedModelClass()
    {
        return ch/qos/logback/core/model/SiftModel;
    }

    public void handle(ModelInterpretationContext modelinterpretationcontext, Model model1)
        throws ModelHandlerException
    {
    }
}
