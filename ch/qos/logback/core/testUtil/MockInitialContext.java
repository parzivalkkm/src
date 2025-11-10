// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MockInitialContext.java

package ch.qos.logback.core.testUtil;

import java.util.HashMap;
import java.util.Map;
import javax.naming.InitialContext;
import javax.naming.NamingException;

public class MockInitialContext extends InitialContext
{

    public MockInitialContext()
        throws NamingException
    {
        map = new HashMap();
    }

    public Object lookup(String name)
        throws NamingException
    {
        if(name == null)
            return null;
        else
            return map.get(name);
    }

    public Map map;
}
