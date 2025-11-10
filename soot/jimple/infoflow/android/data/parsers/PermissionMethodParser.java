// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PermissionMethodParser.java

package soot.jimple.infoflow.android.data.parsers;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.jimple.infoflow.android.data.AndroidMethod;
import soot.jimple.infoflow.data.SootFieldAndClass;
import soot.jimple.infoflow.sourcesSinks.definitions.*;

public class PermissionMethodParser
    implements ISourceSinkDefinitionProvider
{

    public static PermissionMethodParser fromFile(String fileName)
        throws IOException
    {
        PermissionMethodParser pmp = new PermissionMethodParser();
        pmp.readFile(fileName);
        return pmp;
    }

    public static PermissionMethodParser fromStream(InputStream input)
        throws IOException
    {
        PermissionMethodParser pmp = new PermissionMethodParser();
        pmp.readReader(new InputStreamReader(input));
        return pmp;
    }

    public static PermissionMethodParser fromStringList(List data)
        throws IOException
    {
        PermissionMethodParser pmp = new PermissionMethodParser(data);
        return pmp;
    }

    private PermissionMethodParser()
    {
        logger = LoggerFactory.getLogger(getClass());
        methods = null;
        fields = null;
        sourceList = null;
        sinkList = null;
        neitherList = null;
    }

    private PermissionMethodParser(List data)
    {
        logger = LoggerFactory.getLogger(getClass());
        methods = null;
        fields = null;
        sourceList = null;
        sinkList = null;
        neitherList = null;
        this.data = data;
    }

    private void readFile(String fileName)
        throws IOException
    {
        FileReader fr = null;
        fr = new FileReader(fileName);
        readReader(fr);
        if(fr != null)
            fr.close();
        break MISSING_BLOCK_LABEL_38;
        Exception exception;
        exception;
        if(fr != null)
            fr.close();
        throw exception;
    }

    private void readReader(Reader r)
        throws IOException
    {
        BufferedReader br;
        data = new ArrayList();
        br = new BufferedReader(r);
        String line;
        while((line = br.readLine()) != null) 
            data.add(line);
        br.close();
        break MISSING_BLOCK_LABEL_59;
        Exception exception;
        exception;
        br.close();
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

    private void parse()
    {
        fields = new HashMap(10000);
        methods = new HashMap(10000);
        sourceList = new HashSet(10000);
        sinkList = new HashSet(10000);
        neitherList = new HashSet(10000);
        Pattern p = Pattern.compile("^<(.+):\\s*(.+)\\s+(.+)\\s*\\((.*)\\)>\\s*(.*?)(\\s+->\\s+(.*))?$");
        Pattern pNoRet = Pattern.compile("^<(.+):\\s*(.+)\\s*\\((.*)\\)>\\s*(.*?)?(\\s+->\\s+(.*))?$");
        Pattern fieldPattern = Pattern.compile("^<(.+):\\s*(.+)\\s+([a-zA-Z_$][a-zA-Z_$0-9]*)\\s*>\\s*(.*?)(\\s+->\\s+(.*))?$");
        Iterator iterator = data.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String line = (String)iterator.next();
            if(!line.isEmpty() && !line.startsWith("%"))
            {
                Matcher fieldMatch = fieldPattern.matcher(line);
                if(fieldMatch.find())
                {
                    createField(fieldMatch);
                } else
                {
                    Matcher m = p.matcher(line);
                    if(m.find())
                    {
                        createMethod(m);
                    } else
                    {
                        Matcher mNoRet = pNoRet.matcher(line);
                        if(mNoRet.find())
                            createMethod(mNoRet);
                        else
                            logger.warn(String.format("Line does not match: %s", new Object[] {
                                line
                            }));
                    }
                }
            }
        } while(true);
        iterator = methods.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AndroidMethod am = (AndroidMethod)iterator.next();
            MethodSourceSinkDefinition singleMethod = new MethodSourceSinkDefinition(am);
            if(am.getSourceSinkType().isSource())
                sourceList.add(singleMethod);
            if(am.getSourceSinkType().isSink())
                sinkList.add(singleMethod);
            if(am.getSourceSinkType() == SourceSinkType.Neither)
                neitherList.add(singleMethod);
        } while(true);
        iterator = fields.values().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootFieldAndClass sootField = (SootFieldAndClass)iterator.next();
            FieldSourceSinkDefinition fieldDefinition = new FieldSourceSinkDefinition(sootField.getSignature());
            if(sootField.getSourceSinkType().isSource())
                sourceList.add(fieldDefinition);
            if(sootField.getSourceSinkType().isSink())
                sinkList.add(fieldDefinition);
            if(sootField.getSourceSinkType() == SourceSinkType.Neither)
                neitherList.add(fieldDefinition);
        } while(true);
    }

    private AndroidMethod createMethod(Matcher m)
    {
        AndroidMethod am = parseMethod(m, true);
        AndroidMethod oldMethod = (AndroidMethod)methods.get(am.getSignature());
        if(oldMethod != null)
        {
            oldMethod.setSourceSinkType(oldMethod.getSourceSinkType().addType(am.getSourceSinkType()));
            return oldMethod;
        } else
        {
            methods.put(am.getSignature(), am);
            return am;
        }
    }

    private AndroidMethod parseMethod(Matcher m, boolean hasReturnType)
    {
        if(!$assertionsDisabled && (m.group(1) == null || m.group(2) == null || m.group(3) == null || m.group(4) == null))
            throw new AssertionError();
        int groupIdx = 1;
        String className = m.group(groupIdx++).trim();
        String returnType = "";
        if(hasReturnType)
            returnType = m.group(groupIdx++).trim();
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
        String classData = "";
        String permData = "";
        Set permissions = null;
        if(groupIdx < m.groupCount() && m.group(groupIdx) != null)
        {
            permData = m.group(groupIdx);
            if(permData.contains("->"))
            {
                classData = permData.replace("->", "").trim();
                permData = "";
            }
            groupIdx++;
        }
        if(!permData.isEmpty())
        {
            permissions = new HashSet();
            String as1[] = permData.split(" ");
            int k = as1.length;
            for(int i1 = 0; i1 < k; i1++)
            {
                String permission = as1[i1];
                permissions.add(permission);
            }

        }
        AndroidMethod singleMethod = new AndroidMethod(methodName, methodParameters, returnType, className, permissions);
        if(classData.isEmpty() && m.group(groupIdx) != null)
        {
            classData = m.group(groupIdx).replace("->", "").trim();
            groupIdx++;
        }
        if(!classData.isEmpty())
        {
            String as2[] = classData.split("\\s");
            int l = as2.length;
            for(int j1 = 0; j1 < l; j1++)
            {
                String target = as2[j1];
                target = target.trim();
                if(target.contains("|"))
                    target = target.substring(target.indexOf('|'));
                if(target.isEmpty() || target.startsWith("|"))
                    continue;
                if(target.equals("_SOURCE_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Source);
                    continue;
                }
                if(target.equals("_SINK_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Sink);
                    continue;
                }
                if(target.equals("_NONE_"))
                {
                    singleMethod.setSourceSinkType(SourceSinkType.Neither);
                    continue;
                }
                if(target.equals("_BOTH_"))
                    singleMethod.setSourceSinkType(SourceSinkType.Both);
                else
                    throw new RuntimeException((new StringBuilder()).append("error in target definition: ").append(target).toString());
            }

        }
        return singleMethod;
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

    private SootFieldAndClass createField(Matcher m)
    {
        SootFieldAndClass sootField = parseField(m);
        SootFieldAndClass oldField = (SootFieldAndClass)fields.get(sootField.getSignature());
        if(oldField != null)
        {
            oldField.setSourceSinkType(oldField.getSourceSinkType().addType(sootField.getSourceSinkType()));
            return oldField;
        } else
        {
            fields.put(sootField.getSignature(), sootField);
            return sootField;
        }
    }

    private SootFieldAndClass parseField(Matcher m)
    {
        if(!$assertionsDisabled && (m.group(1) == null || m.group(2) == null || m.group(3) == null || m.group(4) == null))
        {
            throw new AssertionError();
        } else
        {
            int groupIdx = 1;
            String className = m.group(groupIdx++).trim();
            String fieldType = m.group(groupIdx++).trim();
            String fieldName = m.group(groupIdx++).trim();
            String sourceSinkTypeString = m.group(groupIdx).replace("->", "").replace("_", "").trim();
            SourceSinkType sourceSinkType = SourceSinkType.fromString(sourceSinkTypeString);
            SootFieldAndClass sootFieldAndClass = new SootFieldAndClass(fieldName, className, fieldType, sourceSinkType);
            return sootFieldAndClass;
        }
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

    private final Logger logger;
    private Map methods;
    private Map fields;
    private Set sourceList;
    private Set sinkList;
    private Set neitherList;
    private static final int INITIAL_SET_SIZE = 10000;
    private List data;
    private final String regex = "^<(.+):\\s*(.+)\\s+(.+)\\s*\\((.*)\\)>\\s*(.*?)(\\s+->\\s+(.*))?$";
    private final String regexNoRet = "^<(.+):\\s*(.+)\\s*\\((.*)\\)>\\s*(.*?)?(\\s+->\\s+(.*))?$";
    private final String fieldRegex = "^<(.+):\\s*(.+)\\s+([a-zA-Z_$][a-zA-Z_$0-9]*)\\s*>\\s*(.*?)(\\s+->\\s+(.*))?$";
    static final boolean $assertionsDisabled = !soot/jimple/infoflow/android/data/parsers/PermissionMethodParser.desiredAssertionStatus();

}
