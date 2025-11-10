// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.tools;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

public class Executable
{

    public Executable()
    {
    }

    private static Process action(String s, String s1, boolean flag)
        throws IOException
    {
        Process process = null;
        if(s1.trim().length() > 0)
            s1 = " " + s1.trim();
        else
            s1 = "";
        if(acroread != null)
            process = Runtime.getRuntime().exec(acroread + s1 + " \"" + s + "\"");
        else
        if(isWindows())
        {
            if(isWindows9X())
                process = Runtime.getRuntime().exec("command.com /C start acrord32" + s1 + " \"" + s + "\"");
            else
                process = Runtime.getRuntime().exec("cmd /c start acrord32" + s1 + " \"" + s + "\"");
        } else
        if(isMac())
            if(s1.trim().length() == 0)
                process = Runtime.getRuntime().exec(new String[] {
                    "/usr/bin/open", s
                });
            else
                process = Runtime.getRuntime().exec(new String[] {
                    "/usr/bin/open", s1.trim(), s
                });
        try
        {
            if(process != null && flag)
                process.waitFor();
        }
        catch(InterruptedException interruptedexception) { }
        return process;
    }

    public static final Process openDocument(String s, boolean flag)
        throws IOException
    {
        return action(s, "", flag);
    }

    public static final Process openDocument(File file, boolean flag)
        throws IOException
    {
        return openDocument(file.getAbsolutePath(), flag);
    }

    public static final Process openDocument(String s)
        throws IOException
    {
        return openDocument(s, false);
    }

    public static final Process openDocument(File file)
        throws IOException
    {
        return openDocument(file, false);
    }

    public static final Process printDocument(String s, boolean flag)
        throws IOException
    {
        return action(s, "/p", flag);
    }

    public static final Process printDocument(File file, boolean flag)
        throws IOException
    {
        return printDocument(file.getAbsolutePath(), flag);
    }

    public static final Process printDocument(String s)
        throws IOException
    {
        return printDocument(s, false);
    }

    public static final Process printDocument(File file)
        throws IOException
    {
        return printDocument(file, false);
    }

    public static final Process printDocumentSilent(String s, boolean flag)
        throws IOException
    {
        return action(s, "/p /h", flag);
    }

    public static final Process printDocumentSilent(File file, boolean flag)
        throws IOException
    {
        return printDocumentSilent(file.getAbsolutePath(), flag);
    }

    public static final Process printDocumentSilent(String s)
        throws IOException
    {
        return printDocumentSilent(s, false);
    }

    public static final Process printDocumentSilent(File file)
        throws IOException
    {
        return printDocumentSilent(file, false);
    }

    public static final void launchBrowser(String s)
        throws IOException
    {
        try
        {
            if(isMac())
            {
                Class class1 = Class.forName("com.apple.mrj.MRJFileUtils");
                Method method = class1.getDeclaredMethod("openURL", new Class[] {
                    java.lang.String.class
                });
                method.invoke(null, new Object[] {
                    s
                });
            } else
            if(isWindows())
            {
                Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + s);
            } else
            {
                String as[] = {
                    "firefox", "opera", "konqueror", "mozilla", "netscape"
                };
                String s1 = null;
                for(int i = 0; i < as.length && s1 == null; i++)
                    if(Runtime.getRuntime().exec(new String[] {
    "which", as[i]
}).waitFor() == 0)
                        s1 = as[i];

                if(s1 == null)
                    throw new Exception("Could not find web browser.");
                Runtime.getRuntime().exec(new String[] {
                    s1, s
                });
            }
        }
        catch(Exception exception)
        {
            throw new IOException("Error attempting to launch web browser");
        }
    }

    public static boolean isWindows()
    {
        String s = System.getProperty("os.name").toLowerCase();
        return s.indexOf("windows") != -1 || s.indexOf("nt") != -1;
    }

    public static boolean isWindows9X()
    {
        String s = System.getProperty("os.name").toLowerCase();
        return s.equals("windows 95") || s.equals("windows 98");
    }

    public static boolean isMac()
    {
        String s = System.getProperty("os.name").toLowerCase();
        return s.indexOf("mac") != -1;
    }

    public static boolean isLinux()
    {
        String s = System.getProperty("os.name").toLowerCase();
        return s.indexOf("linux") != -1;
    }

    public static String acroread = null;

}
