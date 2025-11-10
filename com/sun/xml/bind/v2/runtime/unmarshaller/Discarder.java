// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Discarder.java

package com.sun.xml.bind.v2.runtime.unmarshaller;


// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Loader, UnmarshallingContext, TagName

public final class Discarder extends Loader
{

    private Discarder()
    {
        super(false);
    }

    public void childElement(UnmarshallingContext.State state, TagName ea)
    {
        state.setTarget(null);
        state.setLoader(this);
    }

    public static final Loader INSTANCE = new Discarder();

}
