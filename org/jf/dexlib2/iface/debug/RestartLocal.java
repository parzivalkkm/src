// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RestartLocal.java

package org.jf.dexlib2.iface.debug;


// Referenced classes of package org.jf.dexlib2.iface.debug:
//            DebugItem, LocalInfo

public interface RestartLocal
    extends DebugItem, LocalInfo
{

    public abstract int getRegister();
}
