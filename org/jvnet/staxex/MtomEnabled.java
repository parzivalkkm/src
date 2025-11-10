// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MtomEnabled.java

package org.jvnet.staxex;

import javax.activation.DataHandler;

// Referenced classes of package org.jvnet.staxex:
//            BinaryText

public interface MtomEnabled
{

    public abstract BinaryText addBinaryText(byte abyte0[]);

    public abstract BinaryText addBinaryText(String s, byte abyte0[]);

    public abstract BinaryText addBinaryText(String s, DataHandler datahandler);
}
