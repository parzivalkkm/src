// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOUtils.java

package org.jfree.io;

import java.io.*;
import java.net.URL;
import java.util.*;

public class IOUtils
{

    private IOUtils()
    {
    }

    public static IOUtils getInstance()
    {
        if(instance == null)
            instance = new IOUtils();
        return instance;
    }

    private boolean isFileStyleProtocol(URL url)
    {
        if(url.getProtocol().equals("http"))
            return true;
        if(url.getProtocol().equals("https"))
            return true;
        if(url.getProtocol().equals("ftp"))
            return true;
        if(url.getProtocol().equals("file"))
            return true;
        return url.getProtocol().equals("jar");
    }

    private List parseName(String name)
    {
        ArrayList list = new ArrayList();
        StringTokenizer strTok = new StringTokenizer(name, "/");
        do
        {
            if(!strTok.hasMoreElements())
                break;
            String s = (String)strTok.nextElement();
            if(s.length() != 0)
                list.add(s);
        } while(true);
        return list;
    }

    private String formatName(List name, String query)
    {
        StringBuffer b = new StringBuffer();
        Iterator it = name.iterator();
        do
        {
            if(!it.hasNext())
                break;
            b.append(it.next());
            if(it.hasNext())
                b.append("/");
        } while(true);
        if(query != null)
        {
            b.append('?');
            b.append(query);
        }
        return b.toString();
    }

    private int startsWithUntil(List baseName, List urlName)
    {
        int minIdx = Math.min(urlName.size(), baseName.size());
        for(int i = 0; i < minIdx; i++)
        {
            String baseToken = (String)baseName.get(i);
            String urlToken = (String)urlName.get(i);
            if(!baseToken.equals(urlToken))
                return i;
        }

        return minIdx;
    }

    private boolean isSameService(URL url, URL baseUrl)
    {
        if(!url.getProtocol().equals(baseUrl.getProtocol()))
            return false;
        if(!url.getHost().equals(baseUrl.getHost()))
            return false;
        return url.getPort() == baseUrl.getPort();
    }

    public String createRelativeURL(URL url, URL baseURL)
    {
        if(url == null)
            throw new NullPointerException("content url must not be null.");
        if(baseURL == null)
            throw new NullPointerException("baseURL must not be null.");
        if(isFileStyleProtocol(url) && isSameService(url, baseURL))
        {
            List urlName = parseName(getPath(url));
            List baseName = parseName(getPath(baseURL));
            String query = getQuery(url);
            if(!isPath(baseURL))
                baseName.remove(baseName.size() - 1);
            if(url.equals(baseURL))
                return (String)urlName.get(urlName.size() - 1);
            int commonIndex = startsWithUntil(urlName, baseName);
            if(commonIndex == 0)
                return url.toExternalForm();
            if(commonIndex == urlName.size())
                commonIndex--;
            ArrayList retval = new ArrayList();
            if(baseName.size() >= urlName.size())
            {
                int levels = baseName.size() - commonIndex;
                for(int i = 0; i < levels; i++)
                    retval.add("..");

            }
            retval.addAll(urlName.subList(commonIndex, urlName.size()));
            return formatName(retval, query);
        } else
        {
            return url.toExternalForm();
        }
    }

    private boolean isPath(URL baseURL)
    {
        File f;
        if(getPath(baseURL).endsWith("/"))
            return true;
        if(!baseURL.getProtocol().equals("file"))
            break MISSING_BLOCK_LABEL_53;
        f = new File(getPath(baseURL));
        if(f.isDirectory())
            return true;
        break MISSING_BLOCK_LABEL_53;
        SecurityException se;
        se;
        return false;
    }

    private String getQuery(URL url)
    {
        String file = url.getFile();
        int queryIndex = file.indexOf('?');
        if(queryIndex == -1)
            return null;
        else
            return file.substring(queryIndex + 1);
    }

    private String getPath(URL url)
    {
        String file = url.getFile();
        int queryIndex = file.indexOf('?');
        if(queryIndex == -1)
            return file;
        else
            return file.substring(0, queryIndex);
    }

    public void copyStreams(InputStream in, OutputStream out)
        throws IOException
    {
        copyStreams(in, out, 4096);
    }

    public void copyStreams(InputStream in, OutputStream out, int buffersize)
        throws IOException
    {
        byte bytes[] = new byte[buffersize];
        for(int bytesRead = in.read(bytes); bytesRead > -1; bytesRead = in.read(bytes))
            out.write(bytes, 0, bytesRead);

    }

    public void copyWriter(Reader in, Writer out)
        throws IOException
    {
        copyWriter(in, out, 4096);
    }

    public void copyWriter(Reader in, Writer out, int buffersize)
        throws IOException
    {
        char bytes[] = new char[buffersize];
        for(int bytesRead = in.read(bytes); bytesRead > -1; bytesRead = in.read(bytes))
            out.write(bytes, 0, bytesRead);

    }

    public String getFileName(URL url)
    {
        String file = getPath(url);
        int last = file.lastIndexOf("/");
        if(last < 0)
            return file;
        else
            return file.substring(last + 1);
    }

    public String stripFileExtension(String file)
    {
        int idx = file.lastIndexOf(".");
        if(idx < 1)
            return file;
        else
            return file.substring(0, idx);
    }

    public String getFileExtension(String file)
    {
        int idx = file.lastIndexOf(".");
        if(idx < 1)
            return "";
        else
            return file.substring(idx);
    }

    public boolean isSubDirectory(File base, File child)
        throws IOException
    {
        base = base.getCanonicalFile();
        child = child.getCanonicalFile();
        for(File parentFile = child; parentFile != null; parentFile = parentFile.getParentFile())
            if(base.equals(parentFile))
                return true;

        return false;
    }

    private static IOUtils instance;
}
