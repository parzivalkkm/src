// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Member.java

package org.jf.dexlib2.iface;

import java.util.Set;

// Referenced classes of package org.jf.dexlib2.iface:
//            Annotatable

public interface Member
    extends Annotatable
{

    public abstract String getDefiningClass();

    public abstract String getName();

    public abstract int getAccessFlags();

    public abstract Set getHiddenApiRestrictions();
}
