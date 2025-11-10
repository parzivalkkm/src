// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationInstanceCreator.java

package soot.util.annotations;

import com.google.common.reflect.AbstractInvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.*;
import soot.tagkit.AnnotationElem;
import soot.tagkit.AnnotationTag;

// Referenced classes of package soot.util.annotations:
//            AnnotationElemSwitch, ClassLoaderUtils

public class AnnotationInstanceCreator
{

    public AnnotationInstanceCreator()
    {
    }

    public Object create(AnnotationTag tag)
    {
        ClassLoader cl = getClass().getClassLoader();
        try
        {
            final Class clazz = ClassLoaderUtils.loadClass(tag.getType().replace('/', '.'));
            final Map map = new HashMap();
            AnnotationElemSwitch.AnnotationElemResult result;
            for(Iterator iterator = tag.getElems().iterator(); iterator.hasNext(); map.put(result.getKey(), result.getValue()))
            {
                AnnotationElem elem = (AnnotationElem)iterator.next();
                AnnotationElemSwitch sw = new AnnotationElemSwitch();
                elem.apply(sw);
                result = (AnnotationElemSwitch.AnnotationElemResult)sw.getResult();
            }

            Object result = Proxy.newProxyInstance(cl, new Class[] {
                clazz
            }, new AbstractInvocationHandler() {

                protected Object handleInvocation(Object proxy, Method method, Object args[])
                    throws Throwable
                {
                    String name = method.getName();
                    Class retType = method.getReturnType();
                    if(name.equals("annotationType"))
                        return clazz;
                    Object result = map.get(name);
                    if(result != null)
                    {
                        if(result instanceof Object[])
                        {
                            Object oa[] = (Object[])(Object[])result;
                            return ((Object) (Arrays.copyOf(oa, oa.length, retType)));
                        }
                        if((retType.equals(Boolean.TYPE) || retType.equals(java/lang/Boolean)) && (result instanceof Integer))
                            return Boolean.valueOf(((Integer)result).intValue() != 0);
                        else
                            return result;
                    }
                    result = method.getDefaultValue();
                    if(result != null)
                        return result;
                    else
                        throw new RuntimeException((new StringBuilder()).append("No value for ").append(name).append(" declared in the annotation ").append(clazz).toString());
                }

                final Class val$clazz;
                final Map val$map;
                final AnnotationInstanceCreator this$0;

            
            {
                this.this$0 = AnnotationInstanceCreator.this;
                clazz = class1;
                map = map1;
                super();
            }
            }
);
            return result;
        }
        catch(ClassNotFoundException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Could not load class: ").append(tag.getType()).toString());
        }
    }
}
