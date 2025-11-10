// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidatingObjectInputStream.java

package org.apache.commons.io.serialization;

import java.io.*;
import java.util.*;
import java.util.regex.Pattern;

// Referenced classes of package org.apache.commons.io.serialization:
//            ClassNameMatcher, FullClassNameMatcher, WildcardClassNameMatcher, RegexpClassNameMatcher

public class ValidatingObjectInputStream extends ObjectInputStream
{

    public ValidatingObjectInputStream(InputStream input)
        throws IOException
    {
        super(input);
    }

    private void validateClassName(String name)
        throws InvalidClassException
    {
        Iterator iterator = rejectMatchers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ClassNameMatcher m = (ClassNameMatcher)iterator.next();
            if(m.matches(name))
                invalidClassNameFound(name);
        } while(true);
        boolean ok = false;
        Iterator iterator1 = acceptMatchers.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            ClassNameMatcher m = (ClassNameMatcher)iterator1.next();
            if(!m.matches(name))
                continue;
            ok = true;
            break;
        } while(true);
        if(!ok)
            invalidClassNameFound(name);
    }

    protected void invalidClassNameFound(String className)
        throws InvalidClassException
    {
        throw new InvalidClassException((new StringBuilder()).append("Class name not accepted: ").append(className).toString());
    }

    protected Class resolveClass(ObjectStreamClass osc)
        throws IOException, ClassNotFoundException
    {
        validateClassName(osc.getName());
        return super.resolveClass(osc);
    }

    public transient ValidatingObjectInputStream accept(Class classes[])
    {
        Class aclass[] = classes;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            acceptMatchers.add(new FullClassNameMatcher(new String[] {
                c.getName()
            }));
        }

        return this;
    }

    public transient ValidatingObjectInputStream reject(Class classes[])
    {
        Class aclass[] = classes;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            rejectMatchers.add(new FullClassNameMatcher(new String[] {
                c.getName()
            }));
        }

        return this;
    }

    public transient ValidatingObjectInputStream accept(String patterns[])
    {
        String as[] = patterns;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String pattern = as[j];
            acceptMatchers.add(new WildcardClassNameMatcher(pattern));
        }

        return this;
    }

    public transient ValidatingObjectInputStream reject(String patterns[])
    {
        String as[] = patterns;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String pattern = as[j];
            rejectMatchers.add(new WildcardClassNameMatcher(pattern));
        }

        return this;
    }

    public ValidatingObjectInputStream accept(Pattern pattern)
    {
        acceptMatchers.add(new RegexpClassNameMatcher(pattern));
        return this;
    }

    public ValidatingObjectInputStream reject(Pattern pattern)
    {
        rejectMatchers.add(new RegexpClassNameMatcher(pattern));
        return this;
    }

    public ValidatingObjectInputStream accept(ClassNameMatcher m)
    {
        acceptMatchers.add(m);
        return this;
    }

    public ValidatingObjectInputStream reject(ClassNameMatcher m)
    {
        rejectMatchers.add(m);
        return this;
    }

    private final List acceptMatchers = new ArrayList();
    private final List rejectMatchers = new ArrayList();
}
