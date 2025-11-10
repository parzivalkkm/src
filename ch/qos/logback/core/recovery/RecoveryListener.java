// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RecoveryListener.java

package ch.qos.logback.core.recovery;

import java.io.IOException;

public interface RecoveryListener
{

    public abstract void newFailure(IOException ioexception);

    public abstract void recoveryOccured();
}
