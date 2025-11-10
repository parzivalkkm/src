// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLAttributesPrinter.java

package soot;

import java.io.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.xml.TagCollector;

// Referenced classes of package soot:
//            SootClass

public class XMLAttributesPrinter
{

    private void setOutputDir(String dir)
    {
        outputDir = dir;
    }

    private String getOutputDir()
    {
        return outputDir;
    }

    public XMLAttributesPrinter(String filename, String outputDir)
    {
        streamOut = null;
        writerOut = null;
        setInFilename(filename);
        setOutputDir(outputDir);
        initAttributesDir();
        createUseFilename();
    }

    private void initFile()
    {
        try
        {
            streamOut = new FileOutputStream(getUseFilename());
            writerOut = new PrintWriter(new OutputStreamWriter(streamOut));
            writerOut.println("<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>");
            writerOut.println("<attributes>");
        }
        catch(IOException e1)
        {
            logger.debug(e1.getMessage());
        }
    }

    private void finishFile()
    {
        writerOut.println("</attributes>");
        writerOut.close();
    }

    public void printAttrs(SootClass c, TagCollector tc)
    {
        printAttrs(c, tc, false);
    }

    public void printAttrs(SootClass c)
    {
        printAttrs(c, new TagCollector(), true);
    }

    private void printAttrs(SootClass c, TagCollector tc, boolean includeBodyTags)
    {
        tc.collectKeyTags(c);
        tc.collectTags(c, includeBodyTags);
        if(tc.isEmpty())
        {
            return;
        } else
        {
            initFile();
            tc.printTags(writerOut);
            tc.printKeys(writerOut);
            finishFile();
            return;
        }
    }

    private void initAttributesDir()
    {
        String attrDir = "attributes";
        File dir = new File((new StringBuilder()).append(getOutputDir()).append(File.separatorChar).append("attributes").toString());
        if(!dir.exists())
            try
            {
                dir.mkdirs();
            }
            catch(SecurityException se)
            {
                logger.debug("Unable to create attributes");
            }
    }

    private void createUseFilename()
    {
        String tmp = getInFilename();
        tmp = tmp.substring(0, tmp.lastIndexOf('.'));
        int slash = tmp.lastIndexOf(File.separatorChar);
        if(slash != -1)
            tmp = tmp.substring(slash + 1, tmp.length());
        String attrDir = "attributes";
        StringBuilder sb = new StringBuilder();
        sb.append(getOutputDir());
        sb.append(File.separatorChar);
        sb.append("attributes");
        sb.append(File.separatorChar);
        sb.append(tmp);
        sb.append(".xml");
        setUseFilename(sb.toString());
    }

    private void setInFilename(String file)
    {
        useFilename = file;
    }

    private String getInFilename()
    {
        return useFilename;
    }

    private void setUseFilename(String file)
    {
        useFilename = file;
    }

    private String getUseFilename()
    {
        return useFilename;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/XMLAttributesPrinter);
    private String useFilename;
    private String outputDir;
    private FileOutputStream streamOut;
    private PrintWriter writerOut;

}
