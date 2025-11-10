// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;


// Referenced classes of package org.bouncycastle.crypto.engines:
//            RFC3394WrapEngine, SEEDEngine

public class SEEDWrapEngine extends RFC3394WrapEngine
{

    public SEEDWrapEngine()
    {
        super(new SEEDEngine());
    }
}
