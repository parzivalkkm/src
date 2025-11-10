// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SystemIdResolver.java

package com.sun.xml.fastinfoset.sax;

import java.io.File;

public class SystemIdResolver
{

    public SystemIdResolver()
    {
    }

    public static String getAbsoluteURIFromRelative(String localPath)
    {
        if(localPath == null || localPath.length() == 0)
            return "";
        String absolutePath = localPath;
        if(!isAbsolutePath(localPath))
            try
            {
                absolutePath = getAbsolutePathFromRelativePath(localPath);
            }
            catch(SecurityException se)
            {
                return (new StringBuilder()).append("file:").append(localPath).toString();
            }
        String urlString;
        if(null != absolutePath)
            urlString = absolutePath.startsWith(File.separator) ? (new StringBuilder()).append("file://").append(absolutePath).toString() : (new StringBuilder()).append("file:///").append(absolutePath).toString();
        else
            urlString = (new StringBuilder()).append("file:").append(localPath).toString();
        return replaceChars(urlString);
    }

    private static String getAbsolutePathFromRelativePath(String relativePath)
    {
        return (new File(relativePath)).getAbsolutePath();
    }

    public static boolean isAbsoluteURI(String systemId)
    {
        if(systemId == null)
            return false;
        if(isWindowsAbsolutePath(systemId))
            return false;
        int fragmentIndex = systemId.indexOf('#');
        int queryIndex = systemId.indexOf('?');
        int slashIndex = systemId.indexOf('/');
        int colonIndex = systemId.indexOf(':');
        int index = systemId.length() - 1;
        if(fragmentIndex > 0)
            index = fragmentIndex;
        if(queryIndex > 0 && queryIndex < index)
            index = queryIndex;
        if(slashIndex > 0 && slashIndex < index)
            index = slashIndex;
        return colonIndex > 0 && colonIndex < index;
    }

    public static boolean isAbsolutePath(String systemId)
    {
        if(systemId == null)
        {
            return false;
        } else
        {
            File file = new File(systemId);
            return file.isAbsolute();
        }
    }

    private static boolean isWindowsAbsolutePath(String systemId)
    {
        if(!isAbsolutePath(systemId))
            return false;
        return systemId.length() > 2 && systemId.charAt(1) == ':' && Character.isLetter(systemId.charAt(0)) && (systemId.charAt(2) == '\\' || systemId.charAt(2) == '/');
    }

    private static String replaceChars(String str)
    {
        StringBuffer buf = new StringBuffer(str);
        int length = buf.length();
        for(int i = 0; i < length; i++)
        {
            char currentChar = buf.charAt(i);
            if(currentChar == ' ')
            {
                buf.setCharAt(i, '%');
                buf.insert(i + 1, "20");
                length += 2;
                i += 2;
                continue;
            }
            if(currentChar == '\\')
                buf.setCharAt(i, '/');
        }

        return buf.toString();
    }

    public static String getAbsoluteURI(String systemId)
    {
        String absoluteURI = systemId;
        if(isAbsoluteURI(systemId))
        {
            if(systemId.startsWith("file:"))
            {
                String str = systemId.substring(5);
                if(str != null && str.startsWith("/"))
                {
                    if(str.startsWith("///") || !str.startsWith("//"))
                    {
                        int secondColonIndex = systemId.indexOf(':', 5);
                        if(secondColonIndex > 0)
                        {
                            String localPath = systemId.substring(secondColonIndex - 1);
                            try
                            {
                                if(!isAbsolutePath(localPath))
                                    absoluteURI = (new StringBuilder()).append(systemId.substring(0, secondColonIndex - 1)).append(getAbsolutePathFromRelativePath(localPath)).toString();
                            }
                            catch(SecurityException se)
                            {
                                return systemId;
                            }
                        }
                    }
                } else
                {
                    return getAbsoluteURIFromRelative(systemId.substring(5));
                }
                return replaceChars(absoluteURI);
            } else
            {
                return systemId;
            }
        } else
        {
            return getAbsoluteURIFromRelative(systemId);
        }
    }
}
