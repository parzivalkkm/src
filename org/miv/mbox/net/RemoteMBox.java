// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemoteMBox.java

package org.miv.mbox.net;

import java.io.IOException;
import org.miv.mbox.CannotPostException;
import org.miv.mbox.MBox;

// Referenced classes of package org.miv.mbox.net:
//            Sender

public class RemoteMBox
    implements MBox
{

    public RemoteMBox(Sender sender, String remoteMBoxName)
    {
        this.sender = sender;
        this.remoteMBoxName = remoteMBoxName;
    }

    public transient void post(String from, Object data[])
        throws CannotPostException
    {
        try
        {
            sender.send(from, remoteMBoxName, data);
        }
        catch(IOException e)
        {
            throw new CannotPostException((new StringBuilder()).append("cannot post to remote mbox: ").append(e.getMessage()).toString());
        }
    }

    protected Sender sender;
    protected String remoteMBoxName;
}
