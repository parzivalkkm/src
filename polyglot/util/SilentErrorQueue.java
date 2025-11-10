// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SilentErrorQueue.java

package polyglot.util;

import java.util.ArrayList;
import java.util.List;

// Referenced classes of package polyglot.util:
//            AbstractErrorQueue, ErrorInfo

public class SilentErrorQueue extends AbstractErrorQueue
{

    public SilentErrorQueue(int limit, String name)
    {
        super(limit, name);
        errors = new ArrayList(limit);
    }

    public void displayError(ErrorInfo e)
    {
        errors.add(e);
    }

    public List getErrors()
    {
        return errors;
    }

    private List errors;
}
