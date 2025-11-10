// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Version.java

package gnu.trove;

import java.io.PrintStream;

public class Version
{

    public Version()
    {
    }

    public static void main(String args[])
    {
        System.out.println(getVersion());
    }

    public static String getVersion()
    {
        String version = gnu/trove/Version.getPackage().getImplementationVersion();
        if(version != null)
            return (new StringBuilder()).append("trove4j version ").append(version).toString();
        else
            return "Sorry no Implementation-Version manifest attribute available";
    }
}
