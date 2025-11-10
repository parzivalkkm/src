// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RpcUtil.java

package com.google.protobuf;


// Referenced classes of package com.google.protobuf:
//            Message, RpcCallback

public final class RpcUtil
{
    public static final class AlreadyCalledException extends RuntimeException
    {

        private static final long serialVersionUID = 0x4be86cb6ba5b1c4aL;

        public AlreadyCalledException()
        {
            super("This RpcCallback was already called and cannot be called multiple times.");
        }
    }


    private RpcUtil()
    {
    }

    public static RpcCallback specializeCallback(RpcCallback originalCallback)
    {
        return originalCallback;
    }

    public static RpcCallback generalizeCallback(RpcCallback originalCallback, Class originalClass, Message defaultInstance)
    {
        return new RpcCallback(originalClass, defaultInstance, originalCallback) {

            public void run(Message parameter)
            {
                Message typedParameter;
                try
                {
                    typedParameter = (Message)originalClass.cast(parameter);
                }
                catch(ClassCastException ignored)
                {
                    typedParameter = RpcUtil.copyAsType(defaultInstance, parameter);
                }
                originalCallback.run(typedParameter);
            }

            public volatile void run(Object obj)
            {
                run((Message)obj);
            }

            final Class val$originalClass;
            final Message val$defaultInstance;
            final RpcCallback val$originalCallback;

            
            {
                originalClass = class1;
                defaultInstance = message;
                originalCallback = rpccallback;
                super();
            }
        }
;
    }

    private static Message copyAsType(Message typeDefaultInstance, Message source)
    {
        return typeDefaultInstance.newBuilderForType().mergeFrom(source).build();
    }

    public static RpcCallback newOneTimeCallback(RpcCallback originalCallback)
    {
        return new RpcCallback(originalCallback) {

            public void run(Object parameter)
            {
                synchronized(this)
                {
                    if(alreadyCalled)
                        throw new AlreadyCalledException();
                    alreadyCalled = true;
                }
                originalCallback.run(parameter);
            }

            private boolean alreadyCalled;
            final RpcCallback val$originalCallback;

            
            {
                originalCallback = rpccallback;
                super();
                alreadyCalled = false;
            }
        }
;
    }

}
