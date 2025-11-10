// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnvUtilForTests.java

package ch.qos.logback.core.testUtil;

import java.net.InetAddress;
import java.net.UnknownHostException;

// Referenced classes of package ch.qos.logback.core.testUtil:
//            CoreTestConstants

public class EnvUtilForTests
{

    public EnvUtilForTests()
    {
    }

    public static boolean isGithubAction()
    {
        String userHome = System.getProperty("user.home");
        String localRepository = System.getProperty("localRepository");
        if(GITHUB_HOME.equals(userHome))
            return true;
        return localRepository != null && localRepository.startsWith(LOCAL_REPOSITORY_PREFIX);
    }

    public static boolean isWindows()
    {
        return System.getProperty("os.name").indexOf("Windows") != -1;
    }

    public static boolean isMac()
    {
        return System.getProperty("os.name").indexOf("Mac") != -1;
    }

    public static boolean isLinux()
    {
        return System.getProperty("os.name").indexOf("Linux") != -1;
    }

    public static boolean isRunningOnSlowJenkins()
    {
        return System.getProperty("slowJenkins") != null;
    }

    public static String getLocalHostName()
    {
        try
        {
            InetAddress localhostIA = InetAddress.getLocalHost();
            return localhostIA.getHostName();
        }
        catch(UnknownHostException e)
        {
            return null;
        }
    }

    public static boolean isLocalHostNameInList(String hostList[])
    {
        String localHostName = getLocalHostName();
        if(localHostName == null)
            return false;
        String as[] = hostList;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String host = as[j];
            if(host.equalsIgnoreCase(localHostName))
                return true;
        }

        return false;
    }

    public static String getPathToBash()
    {
        if(isLinux())
            return "bash";
        if(isLocalHostNameInList(new String[] {
    "hetz", "het"
}))
            return "c:/cygwin/bin/bash";
        else
            return null;
    }

    static String GITHUB_HOME;
    static String LOCAL_REPOSITORY_PREFIX;

    static 
    {
        GITHUB_HOME = "/home/runner";
        LOCAL_REPOSITORY_PREFIX = GITHUB_HOME;
    }
}
