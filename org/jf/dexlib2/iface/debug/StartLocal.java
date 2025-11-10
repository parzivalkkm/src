// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StartLocal.java

package org.jf.dexlib2.iface.debug;

import org.jf.dexlib2.iface.reference.StringReference;
import org.jf.dexlib2.iface.reference.TypeReference;

// Referenced classes of package org.jf.dexlib2.iface.debug:
//            DebugItem, LocalInfo

public interface StartLocal
    extends DebugItem, LocalInfo
{

    public abstract int getRegister();

    public abstract StringReference getNameReference();

    public abstract TypeReference getTypeReference();

    public abstract StringReference getSignatureReference();
}
