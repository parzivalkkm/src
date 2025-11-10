// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Predicates.java

package com.google.common.base;

import java.io.Serializable;
import java.util.*;
import java.util.regex.Pattern;

// Referenced classes of package com.google.common.base:
//            Predicate, JdkPattern, Preconditions, Function, 
//            Platform, CommonPattern, CommonMatcher, Objects, 
//            MoreObjects

public final class Predicates
{
    private static class ContainsPatternFromStringPredicate extends ContainsPatternPredicate
    {

        public String toString()
        {
            return (new StringBuilder()).append("Predicates.containsPattern(").append(pattern.pattern()).append(")").toString();
        }

        private static final long serialVersionUID = 0L;

        ContainsPatternFromStringPredicate(String string)
        {
            super(Platform.compilePattern(string));
        }
    }

    private static class ContainsPatternPredicate
        implements Predicate, Serializable
    {

        public boolean apply(CharSequence t)
        {
            return pattern.matcher(t).find();
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                pattern.pattern(), Integer.valueOf(pattern.flags())
            });
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof ContainsPatternPredicate)
            {
                ContainsPatternPredicate that = (ContainsPatternPredicate)obj;
                return Objects.equal(pattern.pattern(), that.pattern.pattern()) && pattern.flags() == that.pattern.flags();
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            String patternString = MoreObjects.toStringHelper(pattern).add("pattern", pattern.pattern()).add("pattern.flags", pattern.flags()).toString();
            return (new StringBuilder()).append("Predicates.contains(").append(patternString).append(")").toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((CharSequence)obj);
        }

        final CommonPattern pattern;
        private static final long serialVersionUID = 0L;

        ContainsPatternPredicate(CommonPattern pattern)
        {
            this.pattern = (CommonPattern)Preconditions.checkNotNull(pattern);
        }
    }

    private static class CompositionPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object a)
        {
            return p.apply(f.apply(a));
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof CompositionPredicate)
            {
                CompositionPredicate that = (CompositionPredicate)obj;
                return f.equals(that.f) && p.equals(that.p);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return f.hashCode() ^ p.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(p).append("(").append(f).append(")").toString();
        }

        final Predicate p;
        final Function f;
        private static final long serialVersionUID = 0L;

        private CompositionPredicate(Predicate p, Function f)
        {
            this.p = (Predicate)Preconditions.checkNotNull(p);
            this.f = (Function)Preconditions.checkNotNull(f);
        }

    }

    private static class InPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object t)
        {
            try
            {
                return target.contains(t);
            }
            catch(RuntimeException e)
            {
                return false;
            }
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof InPredicate)
            {
                InPredicate that = (InPredicate)obj;
                return target.equals(that.target);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return target.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Predicates.in(").append(target).append(")").toString();
        }

        private final Collection target;
        private static final long serialVersionUID = 0L;

        private InPredicate(Collection target)
        {
            this.target = (Collection)Preconditions.checkNotNull(target);
        }

    }

    private static class SubtypeOfPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Class input)
        {
            return clazz.isAssignableFrom(input);
        }

        public int hashCode()
        {
            return clazz.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof SubtypeOfPredicate)
            {
                SubtypeOfPredicate that = (SubtypeOfPredicate)obj;
                return clazz == that.clazz;
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append("Predicates.subtypeOf(").append(clazz.getName()).append(")").toString();
        }

        public volatile boolean apply(Object obj)
        {
            return apply((Class)obj);
        }

        private final Class clazz;
        private static final long serialVersionUID = 0L;

        private SubtypeOfPredicate(Class clazz)
        {
            this.clazz = (Class)Preconditions.checkNotNull(clazz);
        }

    }

    private static class InstanceOfPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object o)
        {
            return clazz.isInstance(o);
        }

        public int hashCode()
        {
            return clazz.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof InstanceOfPredicate)
            {
                InstanceOfPredicate that = (InstanceOfPredicate)obj;
                return clazz == that.clazz;
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append("Predicates.instanceOf(").append(clazz.getName()).append(")").toString();
        }

        private final Class clazz;
        private static final long serialVersionUID = 0L;

        private InstanceOfPredicate(Class clazz)
        {
            this.clazz = (Class)Preconditions.checkNotNull(clazz);
        }

    }

    private static class IsEqualToPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object t)
        {
            return target.equals(t);
        }

        public int hashCode()
        {
            return target.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof IsEqualToPredicate)
            {
                IsEqualToPredicate that = (IsEqualToPredicate)obj;
                return target.equals(that.target);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append("Predicates.equalTo(").append(target).append(")").toString();
        }

        private final Object target;
        private static final long serialVersionUID = 0L;

        private IsEqualToPredicate(Object target)
        {
            this.target = target;
        }

    }

    private static class OrPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object t)
        {
            for(int i = 0; i < components.size(); i++)
                if(((Predicate)components.get(i)).apply(t))
                    return true;

            return false;
        }

        public int hashCode()
        {
            return components.hashCode() + 0x53c91cf;
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof OrPredicate)
            {
                OrPredicate that = (OrPredicate)obj;
                return components.equals(that.components);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return Predicates.toStringHelper("or", components);
        }

        private final List components;
        private static final long serialVersionUID = 0L;

        private OrPredicate(List components)
        {
            this.components = components;
        }

    }

    private static class AndPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object t)
        {
            for(int i = 0; i < components.size(); i++)
                if(!((Predicate)components.get(i)).apply(t))
                    return false;

            return true;
        }

        public int hashCode()
        {
            return components.hashCode() + 0x12472c2c;
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof AndPredicate)
            {
                AndPredicate that = (AndPredicate)obj;
                return components.equals(that.components);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return Predicates.toStringHelper("and", components);
        }

        private final List components;
        private static final long serialVersionUID = 0L;

        private AndPredicate(List components)
        {
            this.components = components;
        }

    }

    private static class NotPredicate
        implements Predicate, Serializable
    {

        public boolean apply(Object t)
        {
            return !predicate.apply(t);
        }

        public int hashCode()
        {
            return ~predicate.hashCode();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof NotPredicate)
            {
                NotPredicate that = (NotPredicate)obj;
                return predicate.equals(that.predicate);
            } else
            {
                return false;
            }
        }

        public String toString()
        {
            return (new StringBuilder()).append("Predicates.not(").append(predicate).append(")").toString();
        }

        final Predicate predicate;
        private static final long serialVersionUID = 0L;

        NotPredicate(Predicate predicate)
        {
            this.predicate = (Predicate)Preconditions.checkNotNull(predicate);
        }
    }

    static abstract class ObjectPredicate extends Enum
        implements Predicate
    {

        public static ObjectPredicate[] values()
        {
            return (ObjectPredicate[])$VALUES.clone();
        }

        public static ObjectPredicate valueOf(String name)
        {
            return (ObjectPredicate)Enum.valueOf(com/google/common/base/Predicates$ObjectPredicate, name);
        }

        Predicate withNarrowedType()
        {
            return this;
        }

        public static final ObjectPredicate ALWAYS_TRUE;
        public static final ObjectPredicate ALWAYS_FALSE;
        public static final ObjectPredicate IS_NULL;
        public static final ObjectPredicate NOT_NULL;
        private static final ObjectPredicate $VALUES[];

        static 
        {
            ALWAYS_TRUE = new ObjectPredicate("ALWAYS_TRUE", 0) {

                public boolean apply(Object o)
                {
                    return true;
                }

                public String toString()
                {
                    return "Predicates.alwaysTrue()";
                }

            }
;
            ALWAYS_FALSE = new ObjectPredicate("ALWAYS_FALSE", 1) {

                public boolean apply(Object o)
                {
                    return false;
                }

                public String toString()
                {
                    return "Predicates.alwaysFalse()";
                }

            }
;
            IS_NULL = new ObjectPredicate("IS_NULL", 2) {

                public boolean apply(Object o)
                {
                    return o == null;
                }

                public String toString()
                {
                    return "Predicates.isNull()";
                }

            }
;
            NOT_NULL = new ObjectPredicate("NOT_NULL", 3) {

                public boolean apply(Object o)
                {
                    return o != null;
                }

                public String toString()
                {
                    return "Predicates.notNull()";
                }

            }
;
            $VALUES = (new ObjectPredicate[] {
                ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL
            });
        }

        private ObjectPredicate(String s, int i)
        {
            super(s, i);
        }

    }


    private Predicates()
    {
    }

    public static Predicate alwaysTrue()
    {
        return ObjectPredicate.ALWAYS_TRUE.withNarrowedType();
    }

    public static Predicate alwaysFalse()
    {
        return ObjectPredicate.ALWAYS_FALSE.withNarrowedType();
    }

    public static Predicate isNull()
    {
        return ObjectPredicate.IS_NULL.withNarrowedType();
    }

    public static Predicate notNull()
    {
        return ObjectPredicate.NOT_NULL.withNarrowedType();
    }

    public static Predicate not(Predicate predicate)
    {
        return new NotPredicate(predicate);
    }

    public static Predicate and(Iterable components)
    {
        return new AndPredicate(defensiveCopy(components));
    }

    public static transient Predicate and(Predicate components[])
    {
        return new AndPredicate(defensiveCopy(components));
    }

    public static Predicate and(Predicate first, Predicate second)
    {
        return new AndPredicate(asList((Predicate)Preconditions.checkNotNull(first), (Predicate)Preconditions.checkNotNull(second)));
    }

    public static Predicate or(Iterable components)
    {
        return new OrPredicate(defensiveCopy(components));
    }

    public static transient Predicate or(Predicate components[])
    {
        return new OrPredicate(defensiveCopy(components));
    }

    public static Predicate or(Predicate first, Predicate second)
    {
        return new OrPredicate(asList((Predicate)Preconditions.checkNotNull(first), (Predicate)Preconditions.checkNotNull(second)));
    }

    public static Predicate equalTo(Object target)
    {
        return ((Predicate) (target != null ? new IsEqualToPredicate(target) : isNull()));
    }

    public static Predicate instanceOf(Class clazz)
    {
        return new InstanceOfPredicate(clazz);
    }

    public static Predicate subtypeOf(Class clazz)
    {
        return new SubtypeOfPredicate(clazz);
    }

    public static Predicate in(Collection target)
    {
        return new InPredicate(target);
    }

    public static Predicate compose(Predicate predicate, Function function)
    {
        return new CompositionPredicate(predicate, function);
    }

    public static Predicate containsPattern(String pattern)
    {
        return new ContainsPatternFromStringPredicate(pattern);
    }

    public static Predicate contains(Pattern pattern)
    {
        return new ContainsPatternPredicate(new JdkPattern(pattern));
    }

    private static String toStringHelper(String methodName, Iterable components)
    {
        StringBuilder builder = (new StringBuilder("Predicates.")).append(methodName).append('(');
        boolean first = true;
        for(Iterator iterator = components.iterator(); iterator.hasNext();)
        {
            Object o = iterator.next();
            if(!first)
                builder.append(',');
            builder.append(o);
            first = false;
        }

        return builder.append(')').toString();
    }

    private static List asList(Predicate first, Predicate second)
    {
        return Arrays.asList(new Predicate[] {
            first, second
        });
    }

    private static transient List defensiveCopy(Object array[])
    {
        return defensiveCopy(((Iterable) (Arrays.asList(array))));
    }

    static List defensiveCopy(Iterable iterable)
    {
        ArrayList list = new ArrayList();
        Object element;
        for(Iterator iterator = iterable.iterator(); iterator.hasNext(); list.add(Preconditions.checkNotNull(element)))
            element = iterator.next();

        return list;
    }

}
