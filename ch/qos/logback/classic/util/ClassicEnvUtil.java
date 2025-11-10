// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassicEnvUtil.java

package ch.qos.logback.classic.util;

import ch.qos.logback.core.util.EnvUtil;
import java.util.*;

public class ClassicEnvUtil
{

    public ClassicEnvUtil()
    {
    }

    public static boolean isGroovyAvailable()
    {
        return EnvUtil.isClassAvailable(ch/qos/logback/classic/util/ClassicEnvUtil, "groovy.lang.Binding");
    }

    public static List loadFromServiceLoader(Class c, ClassLoader classLoader)
    {
        ServiceLoader loader = ServiceLoader.load(c, classLoader);
        List listOfT = new ArrayList();
        Object t;
        for(Iterator it = loader.iterator(); it.hasNext(); listOfT.add(t))
            t = it.next();

        return listOfT;
    }
}
