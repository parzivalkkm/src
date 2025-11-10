// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChildLoader.java

package com.sun.xml.bind.v2.runtime.unmarshaller;


// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, Receiver

public final class ChildLoader
{

    public ChildLoader(Loader loader, Receiver receiver)
    {
        if(!$assertionsDisabled && loader == null)
        {
            throw new AssertionError();
        } else
        {
            this.loader = loader;
            this.receiver = receiver;
            return;
        }
    }

    public final Loader loader;
    public final Receiver receiver;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/ChildLoader.desiredAssertionStatus();

}
