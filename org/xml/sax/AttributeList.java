// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax;


/**
 * @deprecated Interface AttributeList is deprecated
 */

public interface AttributeList
{

    public abstract int getLength();

    public abstract String getName(int i);

    public abstract String getType(int i);

    public abstract String getValue(int i);

    public abstract String getType(String s);

    public abstract String getValue(String s);
}
