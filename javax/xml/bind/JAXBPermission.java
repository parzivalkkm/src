// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBPermission.java

package javax.xml.bind;

import java.security.BasicPermission;

public final class JAXBPermission extends BasicPermission
{

    public JAXBPermission(String name)
    {
        super(name);
    }

    private static final long serialVersionUID = 1L;
}
