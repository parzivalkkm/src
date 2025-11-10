// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomInlineMethodResolver.java

package org.jf.dexlib2.analysis;

import com.google.common.io.Files;
import java.io.*;
import java.nio.charset.Charset;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jf.dexlib2.iface.ClassDef;
import org.jf.dexlib2.iface.Method;
import org.jf.dexlib2.iface.instruction.InlineIndexInstruction;
import org.jf.dexlib2.immutable.ImmutableMethod;
import org.jf.dexlib2.immutable.reference.ImmutableMethodReference;
import org.jf.dexlib2.immutable.util.ParamUtil;

// Referenced classes of package org.jf.dexlib2.analysis:
//            InlineMethodResolver, ClassProto, ClassPath, TypeProto, 
//            AnalyzedInstruction

public class CustomInlineMethodResolver extends InlineMethodResolver
{

    public CustomInlineMethodResolver(ClassPath classPath, String inlineTable)
    {
        this.classPath = classPath;
        StringReader reader = new StringReader(inlineTable);
        List lines = new ArrayList();
        BufferedReader br = new BufferedReader(reader);
        try
        {
            for(String line = br.readLine(); line != null; line = br.readLine())
                if(line.length() > 0)
                    lines.add(line);

        }
        catch(IOException ex)
        {
            throw new RuntimeException("Error while parsing inline table", ex);
        }
        inlineMethods = new Method[lines.size()];
        for(int i = 0; i < inlineMethods.length; i++)
            inlineMethods[i] = parseAndResolveInlineMethod((String)lines.get(i));

    }

    public CustomInlineMethodResolver(ClassPath classPath, File inlineTable)
        throws IOException
    {
        this(classPath, Files.toString(inlineTable, Charset.forName("UTF-8")));
    }

    public Method resolveExecuteInline(AnalyzedInstruction analyzedInstruction)
    {
        InlineIndexInstruction instruction = (InlineIndexInstruction)analyzedInstruction.instruction;
        int methodIndex = instruction.getInlineIndex();
        if(methodIndex < 0 || methodIndex >= inlineMethods.length)
            throw new RuntimeException((new StringBuilder()).append("Invalid method index: ").append(methodIndex).toString());
        else
            return inlineMethods[methodIndex];
    }

    private Method parseAndResolveInlineMethod(String inlineMethod)
    {
        String className;
        String methodName;
        Iterable methodParams;
        String methodRet;
        int accessFlags;
        boolean resolved;
label0:
        {
            Matcher m = longMethodPattern.matcher(inlineMethod);
            if(!m.matches())
                if(!$assertionsDisabled)
                    throw new AssertionError();
                else
                    throw new RuntimeException((new StringBuilder()).append("Invalid method descriptor: ").append(inlineMethod).toString());
            className = m.group(1);
            methodName = m.group(2);
            methodParams = ParamUtil.parseParamString(m.group(3));
            methodRet = m.group(4);
            ImmutableMethodReference methodRef = new ImmutableMethodReference(className, methodName, methodParams, methodRet);
            accessFlags = 0;
            resolved = false;
            TypeProto typeProto = classPath.getClass(className);
            if(!(typeProto instanceof ClassProto))
                break label0;
            ClassDef classDef = ((ClassProto)typeProto).getClassDef();
            Iterator iterator = classDef.getMethods().iterator();
            Method method;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                method = (Method)iterator.next();
            } while(!method.equals(methodRef));
            resolved = true;
            accessFlags = method.getAccessFlags();
        }
        if(!resolved)
            throw new RuntimeException((new StringBuilder()).append("Cannot resolve inline method: ").append(inlineMethod).toString());
        else
            return new ImmutableMethod(className, methodName, methodParams, methodRet, accessFlags, null, null, null);
    }

    private final ClassPath classPath;
    private final Method inlineMethods[];
    private static final Pattern longMethodPattern = Pattern.compile("(L[^;]+;)->([^(]+)\\(([^)]*)\\)(.+)");
    static final boolean $assertionsDisabled = !org/jf/dexlib2/analysis/CustomInlineMethodResolver.desiredAssertionStatus();

}
