// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLUtil.java

package ch.qos.logback.core.joran.spi;

import ch.qos.logback.core.status.StatusManager;
import java.net.URL;

public class XMLUtil
{

    public XMLUtil()
    {
    }

    public static int checkIfWellFormed(URL url, StatusManager sm)
    {
        return 0;
    }

    public static final int ILL_FORMED = 1;
    public static final int UNRECOVERABLE_ERROR = 2;
}
