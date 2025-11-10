// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TransformInputOutput.java

package com.sun.xml.fastinfoset.tools;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import org.xml.sax.*;

public abstract class TransformInputOutput
{

    public TransformInputOutput()
    {
    }

    public void parse(String args[])
        throws Exception
    {
        InputStream in = null;
        OutputStream out = null;
        if(args.length == 0)
        {
            in = new BufferedInputStream(System.in);
            out = new BufferedOutputStream(System.out);
        } else
        if(args.length == 1)
        {
            in = new BufferedInputStream(new FileInputStream(args[0]));
            out = new BufferedOutputStream(System.out);
        } else
        if(args.length == 2)
        {
            in = new BufferedInputStream(new FileInputStream(args[0]));
            out = new BufferedOutputStream(new FileOutputStream(args[1]));
        } else
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.optinalFileNotSpecified"));
        }
        parse(in, out);
    }

    public abstract void parse(InputStream inputstream, OutputStream outputstream)
        throws Exception;

    public void parse(InputStream in, OutputStream out, String workingDirectory)
        throws Exception
    {
        throw new UnsupportedOperationException();
    }

    protected static EntityResolver createRelativePathResolver(final String workingDirectory)
    {
        return new EntityResolver() {

            public InputSource resolveEntity(String publicId, String systemId)
                throws SAXException, IOException
            {
                if(systemId != null && systemId.startsWith("file:/"))
                {
                    URI workingDirectoryURI = (new File(workingDirectory)).toURI();
                    try
                    {
                        URI workingFile = TransformInputOutput.convertToNewWorkingDirectory(TransformInputOutput.currentJavaWorkingDirectory, workingDirectoryURI, (new File(new URI(systemId))).toURI());
                        return new InputSource(workingFile.toString());
                    }
                    catch(URISyntaxException urisyntaxexception) { }
                }
                return null;
            }

            final String val$workingDirectory;

            
            {
                workingDirectory = s;
                super();
            }
        }
;
    }

    private static URI convertToNewWorkingDirectory(URI oldwd, URI newwd, URI file)
        throws IOException, URISyntaxException
    {
        String oldwdStr = oldwd.toString();
        String newwdStr = newwd.toString();
        String fileStr = file.toString();
        String cmpStr = null;
        if(fileStr.startsWith(oldwdStr) && (cmpStr = fileStr.substring(oldwdStr.length())).indexOf('/') == -1)
            return new URI((new StringBuilder()).append(newwdStr).append('/').append(cmpStr).toString());
        String oldwdSplit[] = oldwdStr.split("/");
        String newwdSplit[] = newwdStr.split("/");
        String fileSplit[] = fileStr.split("/");
        int diff;
        for(diff = 0; diff < oldwdSplit.length && diff < fileSplit.length && oldwdSplit[diff].equals(fileSplit[diff]); diff++);
        int diffNew;
        for(diffNew = 0; diffNew < newwdSplit.length && diffNew < fileSplit.length && newwdSplit[diffNew].equals(fileSplit[diffNew]); diffNew++);
        if(diffNew > diff)
            return file;
        int elemsToSub = oldwdSplit.length - diff;
        StringBuffer resultStr = new StringBuffer(100);
        for(int i = 0; i < newwdSplit.length - elemsToSub; i++)
        {
            resultStr.append(newwdSplit[i]);
            resultStr.append('/');
        }

        for(int i = diff; i < fileSplit.length; i++)
        {
            resultStr.append(fileSplit[i]);
            if(i < fileSplit.length - 1)
                resultStr.append('/');
        }

        return new URI(resultStr.toString());
    }

    private static URI currentJavaWorkingDirectory = (new File(System.getProperty("user.dir"))).toURI();



}
