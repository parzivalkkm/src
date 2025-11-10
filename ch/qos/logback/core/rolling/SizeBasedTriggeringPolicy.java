// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SizeBasedTriggeringPolicy.java

package ch.qos.logback.core.rolling;

import ch.qos.logback.core.util.*;
import java.io.File;

// Referenced classes of package ch.qos.logback.core.rolling:
//            TriggeringPolicyBase

public class SizeBasedTriggeringPolicy extends TriggeringPolicyBase
{

    public SizeBasedTriggeringPolicy()
    {
        maxFileSize = new FileSize(0xa00000L);
        invocationGate = new SimpleInvocationGate();
        checkIncrement = null;
    }

    public void start()
    {
        if(checkIncrement != null)
            invocationGate = new SimpleInvocationGate(checkIncrement.intValue());
        super.start();
    }

    public boolean isTriggeringEvent(File activeFile, Object event)
    {
        long now = System.currentTimeMillis();
        if(invocationGate.isTooSoon(now))
            return false;
        else
            return activeFile.length() >= maxFileSize.getSize();
    }

    public FileSize getMaxFileSize()
    {
        return maxFileSize;
    }

    public void setMaxFileSize(FileSize aMaxFileSize)
    {
        maxFileSize = aMaxFileSize;
    }

    public Integer getCheckIncrement()
    {
        return checkIncrement;
    }

    public void setCheckIncrement(Integer checkIncrement)
    {
        this.checkIncrement = checkIncrement;
    }

    public static final String SEE_SIZE_FORMAT = "http://logback.qos.ch/codes.html#sbtp_size_format";
    public static final long DEFAULT_MAX_FILE_SIZE = 0xa00000L;
    FileSize maxFileSize;
    InvocationGate invocationGate;
    Integer checkIncrement;
}
