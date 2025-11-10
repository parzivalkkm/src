// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommandObject.java

package javax.activation;

import java.io.IOException;

// Referenced classes of package javax.activation:
//            DataHandler

public interface CommandObject
{

    public abstract void setCommandContext(String s, DataHandler datahandler)
        throws IOException;
}
