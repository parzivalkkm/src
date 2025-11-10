// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootMethodRepresentationParser.java

package soot.jimple.infoflow.util;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import soot.jimple.infoflow.data.SootMethodAndClass;
import soot.util.HashMultiMap;
import soot.util.MultiMap;

public class SootMethodRepresentationParser
{

    private SootMethodRepresentationParser()
    {
        patternSubsigToName = null;
        patternMethodSig = null;
    }

    public static SootMethodRepresentationParser v()
    {
        return instance;
    }

    public SootMethodAndClass parseSootMethodString(String parseString)
    {
        if(parseString == null || parseString.isEmpty())
            return null;
        if(!parseString.startsWith("<") || !parseString.endsWith(">"))
            throw new IllegalArgumentException((new StringBuilder()).append("Illegal format of ").append(parseString).append(" (should use soot method representation)").toString());
        if(patternMethodSig == null)
            patternMethodSig = Pattern.compile("<(?<className>.*?): (?<returnType>.*?) (?<methodName>.*?)\\((?<parameters>.*?)\\)>");
        Matcher matcher = patternMethodSig.matcher(parseString);
        if(matcher.find())
        {
            String className = matcher.group("className");
            String returnType = matcher.group("returnType");
            String methodName = matcher.group("methodName");
            String paramList = matcher.group("parameters");
            return new SootMethodAndClass(methodName, className, returnType, paramList);
        } else
        {
            return null;
        }
    }

    public HashMap parseClassNames(Collection methods, boolean subSignature)
    {
        HashMap result = new HashMap();
        Pattern pattern = Pattern.compile("^\\s*<(.*?):\\s*(.*?)>\\s*$");
        Iterator iterator = methods.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String parseString = (String)iterator.next();
            String className = "";
            Matcher matcher = pattern.matcher(parseString);
            if(matcher.find())
            {
                className = matcher.group(1);
                String params = "";
                if(subSignature)
                    params = matcher.group(2);
                else
                    params = parseString;
                if(result.containsKey(className))
                {
                    ((Set)result.get(className)).add(params);
                } else
                {
                    Set methodList = new HashSet();
                    methodList.add(params);
                    result.put(className, methodList);
                }
            }
        } while(true);
        return result;
    }

    public MultiMap parseClassNames2(Collection methods, boolean subSignature)
    {
        MultiMap result = new HashMultiMap();
        Pattern pattern = Pattern.compile("^\\s*<(.*?):\\s*(.*?)>\\s*$");
        Iterator iterator = methods.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String parseString = (String)iterator.next();
            String className = "";
            Matcher matcher = pattern.matcher(parseString);
            if(matcher.find())
            {
                className = matcher.group(1);
                String params = "";
                if(subSignature)
                    params = matcher.group(2);
                else
                    params = parseString;
                result.put(className, params);
            }
        } while(true);
        return result;
    }

    public String getMethodNameFromSubSignature(String subSignature)
    {
        if(patternSubsigToName == null)
        {
            Pattern pattern = Pattern.compile("^\\s*(.+)\\s+(.+)\\((.*?)\\)\\s*$");
            patternSubsigToName = pattern;
        }
        Matcher matcher = patternSubsigToName.matcher(subSignature);
        if(!matcher.find())
        {
            Pattern pattern = Pattern.compile("^\\s*(.+)\\((.*?)\\)\\s*$");
            patternSubsigToName = pattern;
            return getMethodNameFromSubSignature(subSignature);
        } else
        {
            String method = matcher.group(matcher.groupCount() - 1);
            return method;
        }
    }

    public String[] getParameterTypesFromSubSignature(String subSignature)
    {
        if(patternSubsigToName == null)
        {
            Pattern pattern = Pattern.compile("^\\s*(.+)\\s+(.+)\\((.*?)\\)\\s*$");
            patternSubsigToName = pattern;
        }
        Matcher matcher = patternSubsigToName.matcher(subSignature);
        if(!matcher.find())
        {
            Pattern pattern = Pattern.compile("^\\s*(.+)\\((.*?)\\)\\s*$");
            patternSubsigToName = pattern;
            return getParameterTypesFromSubSignature(subSignature);
        }
        String params = matcher.group(matcher.groupCount());
        if(params.equals(""))
            return null;
        else
            return params.split("\\s*,\\s*");
    }

    private static final SootMethodRepresentationParser instance = new SootMethodRepresentationParser();
    private Pattern patternSubsigToName;
    private Pattern patternMethodSig;

}
