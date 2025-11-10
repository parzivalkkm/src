// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexSection.java

package org.jf.dexlib2.writer;

import java.util.Collection;
import java.util.Map;

public interface IndexSection
{

    public abstract int getItemIndex(Object obj);

    public abstract Collection getItems();

    public abstract int getItemCount();
}
