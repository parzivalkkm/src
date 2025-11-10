// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CSVPermissionMethodParser.java

package soot.jimple.infoflow.android.data.parsers;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

public class CSVPermissionMethodParser
    implements ISourceSinkDefinitionProvider
{

    public CSVPermissionMethodParser(String fileName)
    {
        sourceList = null;
        sinkList = null;
        neitherList = null;
        this.fileName = fileName;
    }

    public void parse()
    {
        BufferedReader rdr;
        sourceList = new HashSet(10000);
        sinkList = new HashSet(10000);
        neitherList = new HashSet(10000);
        rdr = null;
        rdr = new BufferedReader(new FileReader(fileName));
        String line = null;
        boolean firstLine = true;
        do
        {
            if((line = rdr.readLine()) == null)
                break;
            if(firstLine)
            {
                firstLine = false;
                continue;
            }
            firstLine = false;
            String fields[] = line.split("\t");
            if(fields.length < 1)
            {
                logger.warn("Found invalid line: %s", line);
                continue;
            }
            List methodParams = new ArrayList();
            Set permissions = new HashSet();
            String methodName;
            String className;
            try
            {
                if(fields[0].contains(")"))
                    methodName = fields[0].substring(0, fields[0].indexOf("("));
                else
                    methodName = fields[0];
                className = methodName.substring(0, methodName.lastIndexOf("."));
                methodName = methodName.substring(methodName.lastIndexOf(".") + 1);
                if(fields[0].contains("("))
                {
                    String parameters = fields[0].substring(fields[0].indexOf("(") + 1);
                    parameters = parameters.substring(0, parameters.indexOf(")"));
                    String as[] = parameters.split(",");
                    int i = as.length;
                    for(int k = 0; k < i; k++)
                    {
                        String p = as[k];
                        methodParams.add(p);
                    }

                }
                String perm = fields.length <= 1 ? "" : fields[1];
                perm = perm.replaceAll(" and ", " ");
                perm = perm.replaceAll(" or ", " ");
                if(perm.contains("."))
                    perm = perm.substring(perm.lastIndexOf(".") + 1);
                String as1[] = perm.split(" ");
                int j = as1.length;
                for(int l = 0; l < j; l++)
                {
                    String p = as1[l];
                    permissions.add(p);
                }

            }
            catch(StringIndexOutOfBoundsException ex)
            {
                logger.warn((new StringBuilder()).append("Could not parse line: ").append(line).toString(), ex);
                continue;
            }
            AndroidMethod method = new AndroidMethod(methodName, methodParams, "", className, permissions);
            if(method.getSourceSinkType().isSource())
                sourceList.add(new MethodSourceSinkDefinition(method));
            else
            if(method.getSourceSinkType().isSink())
                sinkList.add(new MethodSourceSinkDefinition(method));
            else
            if(method.getSourceSinkType() == SourceSinkType.Neither)
                neitherList.add(new MethodSourceSinkDefinition(method));
        } while(true);
        if(rdr != null)
            try
            {
                rdr.close();
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        break MISSING_BLOCK_LABEL_635;
        IOException ex;
        ex;
        ex.printStackTrace();
        if(rdr != null)
            try
            {
                rdr.close();
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        break MISSING_BLOCK_LABEL_635;
        Exception exception;
        exception;
        if(rdr != null)
            try
            {
                rdr.close();
            }
            catch(IOException e)
            {
                e.printStackTrace();
            }
        throw exception;
    }

    public Set getSources()
    {
        if(sourceList == null || sinkList == null)
            parse();
        return sourceList;
    }

    public Set getSinks()
    {
        if(sourceList == null || sinkList == null)
            parse();
        return sinkList;
    }

    public Set getAllMethods()
    {
        if(sourceList == null || sinkList == null)
            parse();
        Set sourcesSinks = new HashSet(sourceList.size() + sinkList.size() + neitherList.size());
        sourcesSinks.addAll(sourceList);
        sourcesSinks.addAll(sinkList);
        sourcesSinks.addAll(neitherList);
        return sourcesSinks;
    }

    public volatile Collection getAllMethods()
    {
        return getAllMethods();
    }

    public volatile Collection getSinks()
    {
        return getSinks();
    }

    public volatile Collection getSources()
    {
        return getSources();
    }

    private final Logger logger = LoggerFactory.getLogger(getClass());
    private Set sourceList;
    private Set sinkList;
    private Set neitherList;
    private static final int INITIAL_SET_SIZE = 10000;
    private final String fileName;
}
