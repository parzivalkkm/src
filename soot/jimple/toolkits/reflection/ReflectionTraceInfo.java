// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionTraceInfo.java

package soot.jimple.toolkits.reflection;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.tagkit.*;

public class ReflectionTraceInfo
{
    public static final class Kind extends Enum
    {

        public static Kind[] values()
        {
            return (Kind[])$VALUES.clone();
        }

        public static Kind valueOf(String name)
        {
            return (Kind)Enum.valueOf(soot/jimple/toolkits/reflection/ReflectionTraceInfo$Kind, name);
        }

        public static final Kind ClassForName;
        public static final Kind ClassNewInstance;
        public static final Kind ConstructorNewInstance;
        public static final Kind MethodInvoke;
        public static final Kind FieldSet;
        public static final Kind FieldGet;
        private static final Kind $VALUES[];

        static 
        {
            ClassForName = new Kind("ClassForName", 0);
            ClassNewInstance = new Kind("ClassNewInstance", 1);
            ConstructorNewInstance = new Kind("ConstructorNewInstance", 2);
            MethodInvoke = new Kind("MethodInvoke", 3);
            FieldSet = new Kind("FieldSet", 4);
            FieldGet = new Kind("FieldGet", 5);
            $VALUES = (new Kind[] {
                ClassForName, ClassNewInstance, ConstructorNewInstance, MethodInvoke, FieldSet, FieldGet
            });
        }

        private Kind(String s, int i)
        {
            super(s, i);
        }
    }


    public ReflectionTraceInfo(String logFile)
    {
        classForNameReceivers = new LinkedHashMap();
        classNewInstanceReceivers = new LinkedHashMap();
        constructorNewInstanceReceivers = new LinkedHashMap();
        methodInvokeReceivers = new LinkedHashMap();
        fieldSetReceivers = new LinkedHashMap();
        fieldGetReceivers = new LinkedHashMap();
        if(logFile == null)
            throw new InternalError("Trace based refection model enabled but no trace file given!?");
        BufferedReader reader;
        Throwable throwable;
        reader = new BufferedReader(new InputStreamReader(new FileInputStream(logFile)));
        throwable = null;
        try
        {
            Scene sc = Scene.v();
            Set ignoredKinds = new HashSet();
            do
            {
                String line;
                if((line = reader.readLine()) == null)
                    break;
                if(!line.isEmpty())
                {
                    String portions[] = line.split(";", -1);
                    String kind = portions[0];
                    String target = portions[1];
                    String source = portions[2];
                    int lineNumber = portions[3].length() != 0 ? Integer.parseInt(portions[3]) : -1;
                    Iterator iterator1 = inferSource(source, lineNumber).iterator();
                    while(iterator1.hasNext()) 
                    {
                        SootMethod sourceMethod = (SootMethod)iterator1.next();
                        String s = kind;
                        byte byte0 = -1;
                        switch(s.hashCode())
                        {
                        case -274276258: 
                            if(s.equals("Class.forName"))
                                byte0 = 0;
                            break;

                        case -1148571969: 
                            if(s.equals("Class.newInstance"))
                                byte0 = 1;
                            break;

                        case -1805075963: 
                            if(s.equals("Method.invoke"))
                                byte0 = 2;
                            break;

                        case -1267449279: 
                            if(s.equals("Constructor.newInstance"))
                                byte0 = 3;
                            break;

                        case -1769942884: 
                            if(s.equals("Field.set*"))
                                byte0 = 4;
                            break;

                        case -1770300376: 
                            if(s.equals("Field.get*"))
                                byte0 = 5;
                            break;
                        }
                        switch(byte0)
                        {
                        case 0: // '\0'
                        {
                            Set receiverNames = (Set)classForNameReceivers.get(sourceMethod);
                            if(receiverNames == null)
                                classForNameReceivers.put(sourceMethod, receiverNames = new LinkedHashSet());
                            receiverNames.add(target);
                            break;
                        }

                        case 1: // '\001'
                        {
                            Set receiverNames = (Set)classNewInstanceReceivers.get(sourceMethod);
                            if(receiverNames == null)
                                classNewInstanceReceivers.put(sourceMethod, receiverNames = new LinkedHashSet());
                            receiverNames.add(target);
                            break;
                        }

                        case 2: // '\002'
                        {
                            if(!sc.containsMethod(target))
                                throw new RuntimeException((new StringBuilder()).append("Unknown method for signature: ").append(target).toString());
                            Set receiverNames = (Set)methodInvokeReceivers.get(sourceMethod);
                            if(receiverNames == null)
                                methodInvokeReceivers.put(sourceMethod, receiverNames = new LinkedHashSet());
                            receiverNames.add(target);
                            break;
                        }

                        case 3: // '\003'
                        {
                            if(!sc.containsMethod(target))
                                throw new RuntimeException((new StringBuilder()).append("Unknown method for signature: ").append(target).toString());
                            Set receiverNames = (Set)constructorNewInstanceReceivers.get(sourceMethod);
                            if(receiverNames == null)
                                constructorNewInstanceReceivers.put(sourceMethod, receiverNames = new LinkedHashSet());
                            receiverNames.add(target);
                            break;
                        }

                        case 4: // '\004'
                        {
                            if(!sc.containsField(target))
                                throw new RuntimeException((new StringBuilder()).append("Unknown method for signature: ").append(target).toString());
                            Set receiverNames = (Set)fieldSetReceivers.get(sourceMethod);
                            if(receiverNames == null)
                                fieldSetReceivers.put(sourceMethod, receiverNames = new LinkedHashSet());
                            receiverNames.add(target);
                            break;
                        }

                        case 5: // '\005'
                        {
                            if(!sc.containsField(target))
                                throw new RuntimeException((new StringBuilder()).append("Unknown method for signature: ").append(target).toString());
                            Set receiverNames = (Set)fieldGetReceivers.get(sourceMethod);
                            if(receiverNames == null)
                                fieldGetReceivers.put(sourceMethod, receiverNames = new LinkedHashSet());
                            receiverNames.add(target);
                            break;
                        }

                        default:
                        {
                            ignoredKinds.add(kind);
                            break;
                        }
                        }
                    }
                }
            } while(true);
            if(!ignoredKinds.isEmpty())
            {
                logger.debug("Encountered reflective calls entries of the following kinds that\ncannot currently be handled:");
                String kind;
                for(Iterator iterator = ignoredKinds.iterator(); iterator.hasNext(); logger.debug(kind))
                    kind = (String)iterator.next();

            }
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(reader != null)
            if(throwable != null)
                try
                {
                    reader.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                reader.close();
        break MISSING_BLOCK_LABEL_1105;
        Exception exception;
        exception;
        if(reader != null)
            if(throwable != null)
                try
                {
                    reader.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                reader.close();
        throw exception;
        FileNotFoundException e;
        e;
        throw new RuntimeException("Trace file not found.", e);
        e;
        throw new RuntimeException(e);
    }

    private Set inferSource(String source, int lineNumber)
    {
        int dotIndex = source.lastIndexOf('.');
        String className = source.substring(0, dotIndex);
        String methodName = source.substring(dotIndex + 1);
        Scene scene = Scene.v();
        if(!scene.containsClass(className))
        {
            scene.addBasicClass(className, 3);
            scene.loadBasicClasses();
            if(!scene.containsClass(className))
                throw new RuntimeException((new StringBuilder()).append("Trace file refers to unknown class: ").append(className).toString());
        }
        Set methodsWithRightName = new LinkedHashSet();
        Iterator iterator = scene.getSootClass(className).getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod m = (SootMethod)iterator.next();
            if(m.isConcrete() && m.getName().equals(methodName))
                methodsWithRightName.add(m);
        } while(true);
        if(methodsWithRightName.isEmpty())
            throw new RuntimeException((new StringBuilder()).append("Trace file refers to unknown method with name ").append(methodName).append(" in Class ").append(className).toString());
        if(methodsWithRightName.size() == 1)
            return Collections.singleton(methodsWithRightName.iterator().next());
        iterator = methodsWithRightName.iterator();
        SootMethod sootMethod;
label0:
        do
            if(iterator.hasNext())
            {
                sootMethod = (SootMethod)iterator.next();
                if(coversLineNumber(lineNumber, sootMethod))
                    return Collections.singleton(sootMethod);
                if(!sootMethod.isConcrete())
                    continue;
                if(!sootMethod.hasActiveBody())
                    sootMethod.retrieveActiveBody();
                Body body = sootMethod.getActiveBody();
                if(coversLineNumber(lineNumber, body))
                    return Collections.singleton(sootMethod);
                Iterator iterator1 = body.getUnits().iterator();
                Unit u;
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    u = (Unit)iterator1.next();
                } while(!coversLineNumber(lineNumber, u));
                break;
            } else
            {
                return methodsWithRightName;
            }
        while(true);
        return Collections.singleton(sootMethod);
    }

    private boolean coversLineNumber(int lineNumber, Host host)
    {
        SourceLnPosTag tag = (SourceLnPosTag)host.getTag("SourceLnPosTag");
        if(tag != null && tag.startLn() <= lineNumber && tag.endLn() >= lineNumber)
            return true;
        tag = (LineNumberTag)host.getTag("LineNumberTag");
        return tag != null && tag.getLineNumber() == lineNumber;
    }

    public Set classForNameClassNames(SootMethod container)
    {
        Set ret = (Set)classForNameReceivers.get(container);
        return ret == null ? Collections.emptySet() : ret;
    }

    public Set classForNameClasses(SootMethod container)
    {
        Set result = new LinkedHashSet();
        String className;
        for(Iterator iterator = classForNameClassNames(container).iterator(); iterator.hasNext(); result.add(Scene.v().getSootClass(className)))
            className = (String)iterator.next();

        return result;
    }

    public Set classNewInstanceClassNames(SootMethod container)
    {
        Set ret = (Set)classNewInstanceReceivers.get(container);
        return ret == null ? Collections.emptySet() : ret;
    }

    public Set classNewInstanceClasses(SootMethod container)
    {
        Set result = new LinkedHashSet();
        String className;
        for(Iterator iterator = classNewInstanceClassNames(container).iterator(); iterator.hasNext(); result.add(Scene.v().getSootClass(className)))
            className = (String)iterator.next();

        return result;
    }

    public Set constructorNewInstanceSignatures(SootMethod container)
    {
        Set ret = (Set)constructorNewInstanceReceivers.get(container);
        return ret == null ? Collections.emptySet() : ret;
    }

    public Set constructorNewInstanceConstructors(SootMethod container)
    {
        Set result = new LinkedHashSet();
        String signature;
        for(Iterator iterator = constructorNewInstanceSignatures(container).iterator(); iterator.hasNext(); result.add(Scene.v().getMethod(signature)))
            signature = (String)iterator.next();

        return result;
    }

    public Set methodInvokeSignatures(SootMethod container)
    {
        Set ret = (Set)methodInvokeReceivers.get(container);
        return ret == null ? Collections.emptySet() : ret;
    }

    public Set methodInvokeMethods(SootMethod container)
    {
        Set result = new LinkedHashSet();
        String signature;
        for(Iterator iterator = methodInvokeSignatures(container).iterator(); iterator.hasNext(); result.add(Scene.v().getMethod(signature)))
            signature = (String)iterator.next();

        return result;
    }

    public Set methodsContainingReflectiveCalls()
    {
        Set res = new LinkedHashSet();
        res.addAll(classForNameReceivers.keySet());
        res.addAll(classNewInstanceReceivers.keySet());
        res.addAll(constructorNewInstanceReceivers.keySet());
        res.addAll(methodInvokeReceivers.keySet());
        return res;
    }

    public Set fieldSetSignatures(SootMethod container)
    {
        Set ret = (Set)fieldSetReceivers.get(container);
        return ret == null ? Collections.emptySet() : ret;
    }

    public Set fieldGetSignatures(SootMethod container)
    {
        Set ret = (Set)fieldGetReceivers.get(container);
        return ret == null ? Collections.emptySet() : ret;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/reflection/ReflectionTraceInfo);
    protected final Map classForNameReceivers;
    protected final Map classNewInstanceReceivers;
    protected final Map constructorNewInstanceReceivers;
    protected final Map methodInvokeReceivers;
    protected final Map fieldSetReceivers;
    protected final Map fieldGetReceivers;

}
