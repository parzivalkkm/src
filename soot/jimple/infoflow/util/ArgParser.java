// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArgParser.java

package soot.jimple.infoflow.util;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArgParser
{

    public ArgParser()
    {
    }

    public List parseClassArguments(String args[])
    {
        List argList = Arrays.asList(args);
        List sourceList = new ArrayList();
        List sinkList = new ArrayList();
        List pathList = new ArrayList();
        List ePointList;
        if(argList.contains(METHODKEYWORD))
        {
            ePointList = getListToAttribute(argList, METHODKEYWORD);
        } else
        {
            logger.error((new StringBuilder()).append("parameter '").append(METHODKEYWORD).append("' is missing or has not enough arguments!").toString());
            return null;
        }
        if(argList.contains(SOURCEKEYWORD))
            sourceList = getListToAttribute(argList, SOURCEKEYWORD);
        if(argList.contains(SINKKEYWORD))
            sinkList = getListToAttribute(argList, SINKKEYWORD);
        if(argList.contains(PATHKEYWORD))
            pathList = getListToAttribute(argList, PATHKEYWORD);
        List resultlist = new ArrayList();
        resultlist.add(ePointList);
        resultlist.add(sourceList);
        resultlist.add(sinkList);
        resultlist.add(pathList);
        return resultlist;
    }

    private List getListToAttribute(List argList, String attr)
    {
        List result = new ArrayList();
        if(argList.indexOf(attr) + 1 < argList.size() && !((String)argList.get(argList.indexOf(attr) + 1)).startsWith("-"))
        {
            for(int position = argList.indexOf(attr); position + 1 < argList.size() && !((String)argList.get(position + 1)).startsWith("-"); position++)
                result.add(argList.get(position + 1));

        }
        return result;
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    public static String METHODKEYWORD = "-entrypoints";
    public static String SOURCEKEYWORD = "-sources";
    public static String SINKKEYWORD = "-sinks";
    public static String PATHKEYWORD = "-path";

}
