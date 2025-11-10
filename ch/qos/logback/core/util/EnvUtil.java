// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnvUtil.java

package ch.qos.logback.core.util;

import java.lang.module.ModuleDescriptor;
import java.util.Optional;

// Referenced classes of package ch.qos.logback.core.util:
//            Loader

public class EnvUtil
{

    private EnvUtil()
    {
    }

    public static String logbackVersion()
    {
        String moduleVersion = logbackVersionByModule();
        if(moduleVersion != null)
            return moduleVersion;
        Package pkg = ch/qos/logback/core/util/EnvUtil.getPackage();
        if(pkg == null)
            return null;
        else
            return pkg.getImplementationVersion();
    }

    private static String logbackVersionByModule()
    {
        Module module = ch/qos/logback/core/util/EnvUtil.getModule();
        if(module == null)
            return null;
        ModuleDescriptor md = module.getDescriptor();
        if(md == null)
        {
            return null;
        } else
        {
            Optional opt = md.rawVersion();
            return (String)opt.orElse(null);
        }
    }

    public static int getJDKVersion(String javaVersionStr)
    {
        int version = 0;
        char ac[] = javaVersionStr.toCharArray();
        int i = ac.length;
        for(int j = 0; j < i; j++)
        {
            char ch = ac[j];
            if(Character.isDigit(ch))
            {
                version = version * 10 + (ch - 48);
                continue;
            }
            if(version != 1)
                break;
            version = 0;
        }

        return version;
    }

    private static boolean isJDK_N_OrHigher(int n)
    {
        String javaVersionStr = System.getProperty("java.version", "");
        if(javaVersionStr.isEmpty())
        {
            return false;
        } else
        {
            int version = getJDKVersion(javaVersionStr);
            return version > 0 && n <= version;
        }
    }

    public static boolean isJDK5()
    {
        return isJDK_N_OrHigher(5);
    }

    public static boolean isJDK6OrHigher()
    {
        return isJDK_N_OrHigher(6);
    }

    public static boolean isJDK7OrHigher()
    {
        return isJDK_N_OrHigher(7);
    }

    public static boolean isJDK16OrHigher()
    {
        return isJDK_N_OrHigher(16);
    }

    public static boolean isJDK18OrHigher()
    {
        return isJDK_N_OrHigher(18);
    }

    public static boolean isJaninoAvailable()
    {
        ClassLoader classLoader = ch/qos/logback/core/util/EnvUtil.getClassLoader();
        try
        {
            Class bindingClass = classLoader.loadClass("org.codehaus.janino.ScriptEvaluator");
            return bindingClass != null;
        }
        catch(ClassNotFoundException e)
        {
            return false;
        }
    }

    public static boolean isWindows()
    {
        String os = System.getProperty("os.name");
        return os.startsWith("Windows");
    }

    public static boolean isClassAvailable(Class callerClass, String className)
    {
        ClassLoader classLoader = Loader.getClassLoaderOfClass(callerClass);
        try
        {
            Class bindingClass = classLoader.loadClass(className);
            return bindingClass != null;
        }
        catch(ClassNotFoundException e)
        {
            return false;
        }
    }
}
