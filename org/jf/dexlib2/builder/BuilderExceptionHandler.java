// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BuilderExceptionHandler.java

package org.jf.dexlib2.builder;

import org.jf.dexlib2.base.BaseExceptionHandler;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.builder:
//            Label

public abstract class BuilderExceptionHandler extends BaseExceptionHandler
{

    private BuilderExceptionHandler(Label handler)
    {
        this.handler = handler;
    }

    public Label getHandler()
    {
        return handler;
    }

    static BuilderExceptionHandler newExceptionHandler(TypeReference exceptionType, final Label handler)
    {
        if(exceptionType == null)
            return newExceptionHandler(handler);
        else
            return new BuilderExceptionHandler(exceptionType) {

                public String getExceptionType()
                {
                    return exceptionType.getType();
                }

                public int getHandlerCodeAddress()
                {
                    return handler.getCodeAddress();
                }

                public TypeReference getExceptionTypeReference()
                {
                    return exceptionType;
                }

                final TypeReference val$exceptionType;

            
            {
                exceptionType = typereference;
                super(handler, null);
            }
            }
;
    }

    static BuilderExceptionHandler newExceptionHandler(Label handler)
    {
        return new BuilderExceptionHandler(handler) {

            public String getExceptionType()
            {
                return null;
            }

            public int getHandlerCodeAddress()
            {
                return handler.getCodeAddress();
            }

        }
;
    }

    static BuilderExceptionHandler newExceptionHandler(String exceptionType, final Label handler)
    {
        if(exceptionType == null)
            return newExceptionHandler(handler);
        else
            return new BuilderExceptionHandler(exceptionType) {

                public String getExceptionType()
                {
                    return exceptionType;
                }

                public int getHandlerCodeAddress()
                {
                    return handler.getCodeAddress();
                }

                final String val$exceptionType;

            
            {
                exceptionType = s;
                super(handler, null);
            }
            }
;
    }


    protected final Label handler;
}
