// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategorizedAndroidSourceSinkParser.java

package soot.jimple.infoflow.android.data.parsers;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.android.data.CategoryDefinition;
import soot.jimple.infoflow.sourcesSinks.definitions.MethodSourceSinkDefinition;
import soot.jimple.infoflow.sourcesSinks.definitions.SourceSinkType;

public class CategorizedAndroidSourceSinkParser
{

    public CategorizedAndroidSourceSinkParser(Set categories, String filename, SourceSinkType sourceSinkType)
    {
        this.categories = categories;
        fileName = filename;
        this.sourceSinkType = sourceSinkType;
    }

    public Set parse()
        throws IOException
    {
        Set definitions = new HashSet();
        CategoryDefinition allCats = new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.ALL);
        boolean loadAllCategories = categories.contains(allCats);
        BufferedReader rdr = readFile();
        if(rdr == null)
            throw new RuntimeException("Could not read source/sink file");
        String line = null;
        Pattern p = Pattern.compile("^<(.+):\\s*(.+)\\s+(.+)\\s*\\((.*)\\)>.+?\\((.+)\\)$");
        do
        {
            if((line = rdr.readLine()) == null)
                break;
            Matcher m = p.matcher(line);
            if(m.find())
            {
                soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY strCat = soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.valueOf(m.group(5));
                CategoryDefinition cat = new CategoryDefinition(strCat);
                if(loadAllCategories || categories.contains(cat))
                {
                    AndroidMethod method = parseMethod(m);
                    method.setSourceSinkType(sourceSinkType);
                    MethodSourceSinkDefinition def = new MethodSourceSinkDefinition(method);
                    def.setCategory(cat);
                    definitions.add(def);
                }
            }
        } while(true);
        try
        {
            if(rdr != null)
                rdr.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
        return definitions;
    }

    private BufferedReader readFile()
    {
        FileReader fr = null;
        BufferedReader br = null;
        try
        {
            fr = new FileReader(fileName);
            br = new BufferedReader(fr);
        }
        catch(FileNotFoundException ex)
        {
            ex.printStackTrace();
        }
        return br;
    }

    private AndroidMethod parseMethod(Matcher m)
    {
        if(!$assertionsDisabled && (m.group(1) == null || m.group(2) == null || m.group(3) == null || m.group(4) == null))
            throw new AssertionError();
        int groupIdx = 1;
        String className = m.group(groupIdx++).trim();
        String returnType = m.group(groupIdx++).trim();
        String methodName = m.group(groupIdx++).trim();
        List methodParameters = new ArrayList();
        String params = m.group(groupIdx++).trim();
        if(!params.isEmpty())
        {
            String as[] = params.split(",");
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String parameter = as[j];
                methodParameters.add(parameter.trim());
            }

        }
        return new AndroidMethod(methodName, methodParameters, returnType, className);
    }

    private Set categories;
    private final String fileName;
    private SourceSinkType sourceSinkType;
    private final String regex = "^<(.+):\\s*(.+)\\s+(.+)\\s*\\((.*)\\)>.+?\\((.+)\\)$";
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/android/data/parsers/CategorizedAndroidSourceSinkParser.desiredAssertionStatus();

}
