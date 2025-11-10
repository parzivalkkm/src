// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FullClassNameMatcher.java

package org.apache.commons.io.serialization;

import java.util.*;

// Referenced classes of package org.apache.commons.io.serialization:
//            ClassNameMatcher

final class FullClassNameMatcher
    implements ClassNameMatcher
{

    public transient FullClassNameMatcher(String classes[])
    {
        classesSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(classes)));
    }

    public boolean matches(String className)
    {
        return classesSet.contains(className);
    }

    private final Set classesSet;
}
