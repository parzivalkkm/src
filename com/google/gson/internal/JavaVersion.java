// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaVersion.java

package com.google.gson.internal;


public final class JavaVersion
{

    private static int determineMajorJavaVersion()
    {
        String javaVersion = System.getProperty("java.version");
        return getMajorJavaVersion(javaVersion);
    }

    static int getMajorJavaVersion(String javaVersion)
    {
        int version = parseDotted(javaVersion);
        if(version == -1)
            version = extractBeginningInt(javaVersion);
        if(version == -1)
            return 6;
        else
            return version;
    }

    private static int parseDotted(String javaVersion)
    {
        int firstVer;
        try
        {
            String parts[] = javaVersion.split("[._]");
            firstVer = Integer.parseInt(parts[0]);
            if(firstVer == 1 && parts.length > 1)
                return Integer.parseInt(parts[1]);
        }
        catch(NumberFormatException e)
        {
            return -1;
        }
        return firstVer;
    }

    private static int extractBeginningInt(String javaVersion)
    {
        try
        {
            StringBuilder num = new StringBuilder();
            int i = 0;
            do
            {
                if(i >= javaVersion.length())
                    break;
                char c = javaVersion.charAt(i);
                if(!Character.isDigit(c))
                    break;
                num.append(c);
                i++;
            } while(true);
            return Integer.parseInt(num.toString());
        }
        catch(NumberFormatException e)
        {
            return -1;
        }
    }

    public static int getMajorJavaVersion()
    {
        return majorJavaVersion;
    }

    public static boolean isJava9OrLater()
    {
        return majorJavaVersion >= 9;
    }

    private JavaVersion()
    {
    }

    private static final int majorJavaVersion = determineMajorJavaVersion();

}
