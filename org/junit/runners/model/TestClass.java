// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TestClass.java

package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.*;
import org.junit.*;
import org.junit.internal.MethodSorter;

// Referenced classes of package org.junit.runners.model:
//            FrameworkMethod, FrameworkField, Annotatable, FrameworkMember

public class TestClass
    implements Annotatable
{
    private static class MethodComparator
        implements Comparator
    {

        public int compare(FrameworkMethod left, FrameworkMethod right)
        {
            return MethodSorter.NAME_ASCENDING.compare(left.getMethod(), right.getMethod());
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((FrameworkMethod)x0, (FrameworkMethod)x1);
        }

        private MethodComparator()
        {
        }

    }

    private static class FieldComparator
        implements Comparator
    {

        public int compare(Field left, Field right)
        {
            return left.getName().compareTo(right.getName());
        }

        public volatile int compare(Object x0, Object x1)
        {
            return compare((Field)x0, (Field)x1);
        }

        private FieldComparator()
        {
        }

    }


    public TestClass(Class clazz)
    {
        this.clazz = clazz;
        if(clazz != null && clazz.getConstructors().length > 1)
        {
            throw new IllegalArgumentException("Test class can only have one constructor");
        } else
        {
            Map methodsForAnnotations = new LinkedHashMap();
            Map fieldsForAnnotations = new LinkedHashMap();
            scanAnnotatedMembers(methodsForAnnotations, fieldsForAnnotations);
            this.methodsForAnnotations = makeDeeplyUnmodifiable(methodsForAnnotations);
            this.fieldsForAnnotations = makeDeeplyUnmodifiable(fieldsForAnnotations);
            return;
        }
    }

    protected void scanAnnotatedMembers(Map methodsForAnnotations, Map fieldsForAnnotations)
    {
        for(Iterator i$ = getSuperClasses(clazz).iterator(); i$.hasNext();)
        {
            Class eachClass = (Class)i$.next();
            java.lang.reflect.Method arr$[] = MethodSorter.getDeclaredMethods(eachClass);
            int len$ = arr$.length;
            int i$;
            for(i$ = 0; i$ < len$; i$++)
            {
                java.lang.reflect.Method eachMethod = arr$[i$];
                addToAnnotationLists(new FrameworkMethod(eachMethod), methodsForAnnotations);
            }

            arr$ = getSortedDeclaredFields(eachClass);
            len$ = arr$.length;
            i$ = 0;
            while(i$ < len$) 
            {
                Field eachField = arr$[i$];
                addToAnnotationLists(new FrameworkField(eachField), fieldsForAnnotations);
                i$++;
            }
        }

    }

    private static Field[] getSortedDeclaredFields(Class clazz)
    {
        Field declaredFields[] = clazz.getDeclaredFields();
        Arrays.sort(declaredFields, FIELD_COMPARATOR);
        return declaredFields;
    }

    protected static void addToAnnotationLists(FrameworkMember member, Map map)
    {
        Annotation arr$[] = member.getAnnotations();
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            Annotation each = arr$[i$];
            Class type = each.annotationType();
            List members = getAnnotatedMembers(map, type, true);
            if(member.isShadowedBy(members))
                return;
            if(runsTopToBottom(type))
                members.add(0, member);
            else
                members.add(member);
        }

    }

    private static Map makeDeeplyUnmodifiable(Map source)
    {
        LinkedHashMap copy = new LinkedHashMap();
        java.util.Map.Entry entry;
        for(Iterator i$ = source.entrySet().iterator(); i$.hasNext(); copy.put(entry.getKey(), Collections.unmodifiableList((List)entry.getValue())))
            entry = (java.util.Map.Entry)i$.next();

        return Collections.unmodifiableMap(copy);
    }

    public List getAnnotatedMethods()
    {
        List methods = collectValues(methodsForAnnotations);
        Collections.sort(methods, METHOD_COMPARATOR);
        return methods;
    }

    public List getAnnotatedMethods(Class annotationClass)
    {
        return Collections.unmodifiableList(getAnnotatedMembers(methodsForAnnotations, annotationClass, false));
    }

    public List getAnnotatedFields()
    {
        return collectValues(fieldsForAnnotations);
    }

    public List getAnnotatedFields(Class annotationClass)
    {
        return Collections.unmodifiableList(getAnnotatedMembers(fieldsForAnnotations, annotationClass, false));
    }

    private List collectValues(Map map)
    {
        Set values = new LinkedHashSet();
        List additionalValues;
        for(Iterator i$ = map.values().iterator(); i$.hasNext(); values.addAll(additionalValues))
            additionalValues = (List)i$.next();

        return new ArrayList(values);
    }

    private static List getAnnotatedMembers(Map map, Class type, boolean fillIfAbsent)
    {
        if(!map.containsKey(type) && fillIfAbsent)
            map.put(type, new ArrayList());
        List members = (List)map.get(type);
        return members != null ? members : Collections.emptyList();
    }

    private static boolean runsTopToBottom(Class annotation)
    {
        return annotation.equals(org/junit/Before) || annotation.equals(org/junit/BeforeClass);
    }

    private static List getSuperClasses(Class testClass)
    {
        ArrayList results = new ArrayList();
        for(Class current = testClass; current != null; current = current.getSuperclass())
            results.add(current);

        return results;
    }

    public Class getJavaClass()
    {
        return clazz;
    }

    public String getName()
    {
        if(clazz == null)
            return "null";
        else
            return clazz.getName();
    }

    public Constructor getOnlyConstructor()
    {
        Constructor constructors[] = clazz.getConstructors();
        Assert.assertEquals(1L, constructors.length);
        return constructors[0];
    }

    public Annotation[] getAnnotations()
    {
        if(clazz == null)
            return new Annotation[0];
        else
            return clazz.getAnnotations();
    }

    public Annotation getAnnotation(Class annotationType)
    {
        if(clazz == null)
            return null;
        else
            return clazz.getAnnotation(annotationType);
    }

    public List getAnnotatedFieldValues(Object test, Class annotationClass, Class valueClass)
    {
        List results = new ArrayList();
        for(Iterator i$ = getAnnotatedFields(annotationClass).iterator(); i$.hasNext();)
        {
            FrameworkField each = (FrameworkField)i$.next();
            try
            {
                Object fieldValue = each.get(test);
                if(valueClass.isInstance(fieldValue))
                    results.add(valueClass.cast(fieldValue));
            }
            catch(IllegalAccessException e)
            {
                throw new RuntimeException("How did getFields return a field we couldn't access?", e);
            }
        }

        return results;
    }

    public List getAnnotatedMethodValues(Object test, Class annotationClass, Class valueClass)
    {
        List results;
        Iterator i$;
        results = new ArrayList();
        i$ = getAnnotatedMethods(annotationClass).iterator();
_L2:
        FrameworkMethod each;
        if(!i$.hasNext())
            break MISSING_BLOCK_LABEL_122;
        each = (FrameworkMethod)i$.next();
        if(!valueClass.isAssignableFrom(each.getReturnType())) goto _L2; else goto _L1
_L1:
        Object fieldValue = each.invokeExplosively(test, new Object[0]);
        results.add(valueClass.cast(fieldValue));
          goto _L2
        Throwable e;
        e;
        throw new RuntimeException((new StringBuilder()).append("Exception in ").append(each.getName()).toString(), e);
        return results;
    }

    public boolean isPublic()
    {
        return Modifier.isPublic(clazz.getModifiers());
    }

    public boolean isANonStaticInnerClass()
    {
        return clazz.isMemberClass() && !Modifier.isStatic(clazz.getModifiers());
    }

    public int hashCode()
    {
        return clazz != null ? clazz.hashCode() : 0;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
        {
            return false;
        } else
        {
            TestClass other = (TestClass)obj;
            return clazz == other.clazz;
        }
    }

    private static final FieldComparator FIELD_COMPARATOR = new FieldComparator();
    private static final MethodComparator METHOD_COMPARATOR = new MethodComparator();
    private final Class clazz;
    private final Map methodsForAnnotations;
    private final Map fieldsForAnnotations;

}
