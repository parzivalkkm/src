// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemovalListeners.java

package com.google.common.cache;

import com.google.common.base.Preconditions;
import java.util.concurrent.Executor;

// Referenced classes of package com.google.common.cache:
//            RemovalListener, RemovalNotification

public final class RemovalListeners
{

    private RemovalListeners()
    {
    }

    public static RemovalListener asynchronous(RemovalListener listener, Executor executor)
    {
        Preconditions.checkNotNull(listener);
        Preconditions.checkNotNull(executor);
        return new RemovalListener(executor, listener) {

            public void onRemoval(final RemovalNotification notification)
            {
                executor.execute(new Runnable() {

                    public void run()
                    {
                        listener.onRemoval(notification);
                    }

                    final RemovalNotification val$notification;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        notification = removalnotification;
                        super();
                    }
                }
);
            }

            final Executor val$executor;
            final RemovalListener val$listener;

            
            {
                executor = executor1;
                listener = removallistener;
                super();
            }
        }
;
    }
}
