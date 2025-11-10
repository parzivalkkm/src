// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Check.java

package fj.test.reflect;

import fj.*;
import fj.data.*;
import fj.test.Property;
import fj.test.Rand;
import java.lang.reflect.*;

// Referenced classes of package fj.test.reflect:
//            NoCheck, CheckParams, Name, Category

public final class Check
{
    private static interface PropertyMember
    {

        public abstract Class type();

        public abstract AnnotatedElement element();

        public abstract String name();

        public abstract int modifiers();

        public abstract Property invoke(Object obj)
            throws Exception;

        public abstract boolean isProperty();
    }


    private Check()
    {
        throw new UnsupportedOperationException();
    }

    public static transient List check(List c, String categories[])
    {
        return check(c, Rand.standard, categories);
    }

    public static List check(List c, List categories)
    {
        return check(c, Rand.standard, (String[])categories.toArray().array([Ljava/lang/String;));
    }

    public static transient List check(List c, Rand r, String categories[])
    {
        return List.join(c.map(new F(r, categories) {

            public List f(Class c)
            {
                return Check.check(c, r, categories);
            }

            public volatile Object f(Object obj)
            {
                return f((Class)obj);
            }

            final Rand val$r;
            final String val$categories[];

            
            {
                r = rand;
                categories = as;
                super();
            }
        }
));
    }

    public static List check(List c, Rand r, List categories)
    {
        return check(c, r, (String[])categories.toArray().array([Ljava/lang/String;));
    }

    public static transient List check(Class c, String categories[])
    {
        return check(c, Rand.standard, categories);
    }

    public static List check(Class c, List categories)
    {
        return check(c, Rand.standard, (String[])categories.toArray().array([Ljava/lang/String;));
    }

    public static transient List check(Class c, Rand r, String categories[])
    {
        return List.join(Class.clas(c).inheritance().map(new F(categories) {

            public List f(Class c)
            {
                return Check.properties(c.clas(), categories);
            }

            public volatile Object f(Object obj)
            {
                return f((Class)obj);
            }

            final String val$categories[];

            
            {
                categories = as;
                super();
            }
        }
)).map(new F(r) {

            public P2 f(P3 p)
            {
                if(((Option)p._3()).isSome())
                {
                    CheckParams ps = (CheckParams)((Option)p._3()).some();
                    return P.p(p._2(), ((Property)p._1()).check(r, ps.minSuccessful(), ps.maxDiscarded(), ps.minSize(), ps.maxSize()));
                } else
                {
                    return P.p(p._2(), ((Property)p._1()).check(r));
                }
            }

            public volatile Object f(Object obj)
            {
                return f((P3)obj);
            }

            final Rand val$r;

            
            {
                r = rand;
                super();
            }
        }
);
    }

    public static List check(Class c, Rand r, List categories)
    {
        return check(c, r, (String[])categories.toArray().array([Ljava/lang/String;));
    }

    public static transient List properties(Class c, String categories[])
    {
        Array propFields = properties(Array.array(c.getDeclaredFields()).map(new F() {

            public PropertyMember f(final Field f)
            {
                return new PropertyMember() {

                    public Class type()
                    {
                        return f.getType();
                    }

                    public AnnotatedElement element()
                    {
                        return f;
                    }

                    public String name()
                    {
                        return f.getName();
                    }

                    public int modifiers()
                    {
                        return f.getModifiers();
                    }

                    public Property invoke(Object x)
                        throws IllegalAccessException
                    {
                        f.setAccessible(true);
                        return (Property)f.get(x);
                    }

                    public boolean isProperty()
                    {
                        return true;
                    }

                    final Field val$f;
                    final _cls4 this$0;

                    
                    {
                        this.this$0 = _cls4.this;
                        f = field;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Field)obj);
            }

        }
), c, categories);
        Array propMethods = properties(Array.array(c.getDeclaredMethods()).map(new F() {

            public PropertyMember f(final Method m)
            {
                return new PropertyMember() {

                    public Class type()
                    {
                        return m.getReturnType();
                    }

                    public AnnotatedElement element()
                    {
                        return m;
                    }

                    public String name()
                    {
                        return m.getName();
                    }

                    public int modifiers()
                    {
                        return m.getModifiers();
                    }

                    public Property invoke(Object x)
                        throws Exception
                    {
                        m.setAccessible(true);
                        return (Property)m.invoke(x, new Object[0]);
                    }

                    public boolean isProperty()
                    {
                        return m.getParameterTypes().length == 0;
                    }

                    final Method val$m;
                    final _cls5 this$0;

                    
                    {
                        this.this$0 = _cls5.this;
                        m = method;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((Method)obj);
            }

        }
), c, categories);
        return propFields.append(propMethods).toList();
    }

    private static transient Array properties(Array ms, Class declaringClass, String categories[])
    {
        Option t = emptyCtor(declaringClass).map(new F() {

            public Object f(Constructor ctor)
            {
                try
                {
                    ctor.setAccessible(true);
                    return ctor.newInstance(new Object[0]);
                }
                catch(Exception e)
                {
                    throw Bottom.error(e.toString());
                }
            }

            public volatile Object f(Object obj)
            {
                return f((Constructor)obj);
            }

        }
);
        F p = new F(declaringClass) {

            public F f(final AnnotatedElement e)
            {
                return new F() {

                    public Boolean f(final String s)
                    {
                        F p = new F() {

                            public Boolean f(Category c)
                            {
                                return Boolean.valueOf(Array.array(c.value()).exists(new F() {

                                    public Boolean f(String cs)
                                    {
                                        return Boolean.valueOf(cs.equals(s));
                                    }

                                    public volatile Object f(Object obj)
                                    {
                                        return f((String)obj);
                                    }

                                    final _cls1 this$2;

                            
                            {
                                this.this$2 = _cls1.this;
                                super();
                            }
                                }
));
                            }

                            public volatile Object f(Object obj)
                            {
                                return f((Category)obj);
                            }

                            final String val$s;
                            final _cls1 this$1;

                        
                        {
                            this.this$1 = _cls1.this;
                            s = s1;
                            super();
                        }
                        }
;
                        List bss = Option.somes(List.list(new Option[] {
                            Option.fromNull(e.getAnnotation(fj/test/reflect/Category)).map(p), Option.fromNull(declaringClass.getAnnotation(fj/test/reflect/Category)).map(p)
                        }));
                        return Boolean.valueOf(bss.exists(Function.identity()));
                    }

                    public volatile Object f(Object obj)
                    {
                        return f((String)obj);
                    }

                    final AnnotatedElement val$e;
                    final _cls7 this$0;

                    
                    {
                        this.this$0 = _cls7.this;
                        e = annotatedelement;
                        super();
                    }
                }
;
            }

            public volatile Object f(Object obj)
            {
                return f((AnnotatedElement)obj);
            }

            final Class val$declaringClass;

            
            {
                declaringClass = class1;
                super();
            }
        }
;
        F nameS = new F() {

            public String f(Name name)
            {
                return name.value();
            }

            public volatile Object f(Object obj)
            {
                return f((Name)obj);
            }

        }
;
        return ms.filter(new F(declaringClass, categories, p, t) {

            public Boolean f(PropertyMember m)
            {
                return Boolean.valueOf(m.isProperty() && m.type() == fj/test/Property && !m.element().isAnnotationPresent(fj/test/reflect/NoCheck) && !declaringClass.isAnnotationPresent(fj/test/reflect/NoCheck) && (categories.length == 0 || Array.array(categories).exists((F)p.f(m.element()))) && (t.isSome() || Modifier.isStatic(m.modifiers())));
            }

            public volatile Object f(Object obj)
            {
                return f((PropertyMember)obj);
            }

            final Class val$declaringClass;
            final String val$categories[];
            final F val$p;
            final Option val$t;

            
            {
                declaringClass = class1;
                categories = as;
                p = f1;
                t = option;
                super();
            }
        }
).map(new F(declaringClass, nameS, t) {

            public P3 f(PropertyMember m)
            {
                try
                {
                    Option params = Option.fromNull(m.element().getAnnotation(fj/test/reflect/CheckParams)).orElse(Option.fromNull(declaringClass.getAnnotation(fj/test/reflect/CheckParams)));
                    String name = (String)Option.fromNull(m.element().getAnnotation(fj/test/reflect/Name)).map(nameS).orSome(m.name());
                    return P.p(m.invoke(t.orSome(P.p(null))), name, params);
                }
                catch(Exception e)
                {
                    throw Bottom.error(e.toString());
                }
            }

            public volatile Object f(Object obj)
            {
                return f((PropertyMember)obj);
            }

            final Class val$declaringClass;
            final F val$nameS;
            final Option val$t;

            
            {
                declaringClass = class1;
                nameS = f1;
                t = option;
                super();
            }
        }
);
    }

    private static Option emptyCtor(Class c)
    {
        Option ctor;
        try
        {
            ctor = Option.some(c.getDeclaredConstructor(new Class[0]));
        }
        catch(NoSuchMethodException e)
        {
            ctor = Option.none();
        }
        return ctor;
    }
}
