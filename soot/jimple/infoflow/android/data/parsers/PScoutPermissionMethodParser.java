// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PScoutPermissionMethodParser.java

package soot.jimple.infoflow.android.data.parsers;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.android.data.CategoryDefinition;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

public class PScoutPermissionMethodParser
    implements ISourceSinkDefinitionProvider
{

    public PScoutPermissionMethodParser(String filename)
    {
        sourceList = null;
        sinkList = null;
        neitherList = null;
        categories = new HashMap();
        fileName = filename;
        initializeCategoryMap();
    }

    public PScoutPermissionMethodParser(Reader reader)
    {
        sourceList = null;
        sinkList = null;
        neitherList = null;
        categories = new HashMap();
        this.reader = reader;
        initializeCategoryMap();
    }

    private void initializeCategoryMap()
    {
        categories.put("_NO_CATEGORY_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.NO_CATEGORY));
        categories.put("_HARDWARE_INFO_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.HARDWARE_INFO));
        categories.put("_NFC_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.NFC));
        categories.put("_PHONE_CONNECTION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.PHONE_CONNECTION));
        categories.put("_INTER_APP_COMMUNICATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.INTER_APP_COMMUNICATION));
        categories.put("_VOIP_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.VOIP));
        categories.put("_CONTACT_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.CONTACT_INFORMATION));
        categories.put("_UNIQUE_IDENTIFIER_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.UNIQUE_IDENTIFIER));
        categories.put("_PHONE_STATE_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.PHONE_STATE));
        categories.put("_SYSTEM_SETTINGS_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.SYSTEM_SETTINGS));
        categories.put("_LOCATION_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.LOCATION_INFORMATION));
        categories.put("_NETWORK_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.NETWORK_INFORMATION));
        categories.put("_EMAIL_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.EMAIL));
        categories.put("_SMS_MMS_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.SMS_MMS));
        categories.put("_CALENDAR_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.CALENDAR_INFORMATION));
        categories.put("_ACCOUNT_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.ACCOUNT_INFORMATION));
        categories.put("_BLUETOOTH_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.BLUETOOTH));
        categories.put("_ACCOUNT_SETTINGS_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.ACCOUNT_SETTINGS));
        categories.put("_VIDEO_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.VIDEO));
        categories.put("_AUDIO_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.AUDIO));
        categories.put("_SYNCHRONIZATION_DATA_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.SYNCHRONIZATION_DATA));
        categories.put("_NETWORK_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.NETWORK));
        categories.put("_EMAIL_SETTINGS_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.EMAIL_SETTINGS));
        categories.put("_EMAIL_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.EMAIL_INFORMATION));
        categories.put("_IMAGE_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.IMAGE));
        categories.put("_FILE_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.FILE_INFORMATION));
        categories.put("_BLUETOOTH_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.BLUETOOTH_INFORMATION));
        categories.put("_BROWSER_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.BROWSER_INFORMATION));
        categories.put("_FILE_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.FILE));
        categories.put("_VOIP_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.VOIP_INFORMATION));
        categories.put("_DATABASE_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.DATABASE_INFORMATION));
        categories.put("_PHONE_INFORMATION_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.PHONE_INFORMATION));
        categories.put("_LOG_", new CategoryDefinition(soot.jimple.infoflow.android.data.CategoryDefinition.CATEGORY.LOG));
    }

    private void parse()
    {
        sourceList = new HashSet(10000);
        sinkList = new HashSet(10000);
        neitherList = new HashSet(10000);
        BufferedReader rdr = readFile();
        String line = null;
        Pattern p = Pattern.compile("^<(.+):\\s*(.+)\\s+(.+)\\s*\\((.*)\\)>.+?(->.+)?$");
        String currentPermission = null;
        try
        {
            do
            {
                if((line = rdr.readLine()) == null)
                    break;
                if(line.startsWith("Permission:"))
                {
                    currentPermission = line.substring(11);
                } else
                {
                    Matcher m = p.matcher(line);
                    if(m.find())
                        parseMethod(m, currentPermission);
                }
            } while(true);
            if(rdr != null)
                rdr.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    private void addToList(Set sourceList, MethodSourceSinkDefinition def, String currentPermission)
    {
label0:
        {
            if(sourceList.add(def))
                break label0;
            Iterator iterator = sourceList.iterator();
            MethodSourceSinkDefinition mssdef;
            SootMethodAndClass singleMethod;
            do
            {
                ISourceSinkDefinition ssdef;
                do
                {
                    if(!iterator.hasNext())
                        break label0;
                    ssdef = (ISourceSinkDefinition)iterator.next();
                } while(!(ssdef instanceof MethodSourceSinkDefinition));
                mssdef = (MethodSourceSinkDefinition)ssdef;
                singleMethod = def.getMethod();
            } while(!(singleMethod instanceof AndroidMethod) || !mssdef.getMethod().equals(singleMethod));
            ((AndroidMethod)singleMethod).addPermission(currentPermission);
        }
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

    private BufferedReader readFile()
    {
        Reader r = null;
        BufferedReader br = null;
        try
        {
            if(reader != null)
                r = reader;
            else
                r = new FileReader(fileName);
            br = new BufferedReader(r);
        }
        catch(FileNotFoundException ex)
        {
            ex.printStackTrace();
        }
        return br;
    }

    private MethodSourceSinkDefinition parseMethod(Matcher m, String currentPermission)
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
        Set permissions = null;
        if(currentPermission != null)
        {
            permissions = new HashSet();
            permissions.add(currentPermission);
        }
        AndroidMethod singleMethod = new AndroidMethod(methodName, methodParameters, returnType, className, permissions);
        MethodSourceSinkDefinition sourceSinkDef = new MethodSourceSinkDefinition(singleMethod);
        if(m.group(5) != null)
        {
            String targets = m.group(5).substring(3);
            String as1[] = targets.split(" ");
            int k = as1.length;
            for(int l = 0; l < k; l++)
            {
                String target = as1[l];
                if(target.startsWith("_SOURCE_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Source);
                    if(target.contains("|"))
                    {
                        String cat = target.substring(target.indexOf('|') + 1);
                        sourceSinkDef.setCategory(returnCorrectCategory(cat));
                    }
                    continue;
                }
                if(target.startsWith("_SINK_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Sink);
                    if(target.contains("|"))
                    {
                        String cat = target.substring(target.indexOf('|') + 1);
                        sourceSinkDef.setCategory(returnCorrectCategory(cat));
                    }
                    continue;
                }
                if(target.equals("_NONE_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Neither);
                    continue;
                }
                if(target.startsWith("_IMPSOURCE_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Neither);
                    continue;
                }
                if(target.startsWith("_INDSINK_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Neither);
                    continue;
                }
                if(target.equals("_IGNORE_"))
                    return null;
                if(target.startsWith("-"))
                {
                    String cat = target.substring(target.indexOf('|') + 1);
                    sourceSinkDef.setCategory(returnCorrectCategory(cat));
                } else
                {
                    throw new RuntimeException("error in target definition");
                }
            }

        }
        if(singleMethod != null)
            if(singleMethod.getSourceSinkType().isSource())
                addToList(sourceList, sourceSinkDef, currentPermission);
            else
            if(singleMethod.getSourceSinkType().isSink())
                addToList(sinkList, sourceSinkDef, currentPermission);
            else
            if(singleMethod.getSourceSinkType() == SourceSinkType.Neither)
                addToList(neitherList, sourceSinkDef, currentPermission);
        return sourceSinkDef;
    }

    private CategoryDefinition returnCorrectCategory(String category)
    {
        CategoryDefinition def = (CategoryDefinition)categories.get(category);
        if(def == null)
            throw new RuntimeException((new StringBuilder()).append("The category -").append(category).append("- is not supported!").toString());
        else
            return def;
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

    private static final int INITIAL_SET_SIZE = 10000;
    private Set sourceList;
    private Set sinkList;
    private Set neitherList;
    private Map categories;
    private String fileName;
    private final String regex = "^<(.+):\\s*(.+)\\s+(.+)\\s*\\((.*)\\)>.+?(->.+)?$";
    private final boolean SET_IMPLICIT_SOURCE_TO_SOURCE = false;
    private final boolean SET_INDIRECT_SINK_TO_SINK = false;
    private Reader reader;
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/android/data/parsers/PScoutPermissionMethodParser.desiredAssertionStatus();

}
