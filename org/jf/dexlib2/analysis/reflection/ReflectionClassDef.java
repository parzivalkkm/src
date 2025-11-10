// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectionClassDef.java

package org.jf.dexlib2.analysis.reflection;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jf.dexlib2.analysis.reflection.util.ReflectionUtils;
import org.jf.dexlib2.base.reference.BaseTypeReference;
import org.jf.dexlib2.iface.ClassDef;

// Referenced classes of package org.jf.dexlib2.analysis.reflection:
//            ReflectionMethod, ReflectionConstructor, ReflectionField

public class ReflectionClassDef extends BaseTypeReference
    implements ClassDef
{

    public ReflectionClassDef(Class cls)
    {
        this.cls = cls;
    }

    public int getAccessFlags()
    {
        return cls.getModifiers();
    }

    public String getSuperclass()
    {
        if(Modifier.isInterface(cls.getModifiers()))
            return "Ljava/lang/Object;";
        Class superClass = cls.getSuperclass();
        if(superClass == null)
            return null;
        else
            return ReflectionUtils.javaToDexName(superClass.getName());
    }

    public List getInterfaces()
    {
        return ImmutableList.copyOf(Iterators.transform(Iterators.forArray(cls.getInterfaces()), new Function() {

            public String apply(Class input)
            {
                if(input == null)
                    return null;
                else
                    return ReflectionUtils.javaToDexName(input.getName());
            }

            public volatile Object apply(Object obj)
            {
                return apply((Class)obj);
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
));
    }

    public String getSourceFile()
    {
        return null;
    }

    public Set getAnnotations()
    {
        return ImmutableSet.of();
    }

    public Iterable getStaticFields()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                Iterator staticFields = Iterators.filter(Iterators.forArray(cls.getDeclaredFields()), new Predicate() {

                    public boolean apply(Field input)
                    {
                        return input != null && Modifier.isStatic(input.getModifiers());
                    }

                    public volatile boolean apply(Object obj)
                    {
                        return apply((Field)obj);
                    }

                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        super();
                    }
                }
);
                return Iterators.transform(staticFields, new Function() {

                    public org.jf.dexlib2.iface.Field apply(Field input)
                    {
                        return new ReflectionField(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Field)obj);
                    }

                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        super();
                    }
                }
);
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
;
    }

    public Iterable getInstanceFields()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                Iterator staticFields = Iterators.filter(Iterators.forArray(cls.getDeclaredFields()), new Predicate() {

                    public boolean apply(Field input)
                    {
                        return input != null && !Modifier.isStatic(input.getModifiers());
                    }

                    public volatile boolean apply(Object obj)
                    {
                        return apply((Field)obj);
                    }

                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        super();
                    }
                }
);
                return Iterators.transform(staticFields, new Function() {

                    public org.jf.dexlib2.iface.Field apply(Field input)
                    {
                        return new ReflectionField(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Field)obj);
                    }

                    final _cls3 this$1;

                    
                    {
                        this.this$1 = _cls3.this;
                        super();
                    }
                }
);
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
;
    }

    public Set getFields()
    {
        return new AbstractSet() {

            public Iterator iterator()
            {
                return Iterators.transform(Iterators.forArray(cls.getDeclaredFields()), new Function() {

                    public org.jf.dexlib2.iface.Field apply(Field input)
                    {
                        return new ReflectionField(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Field)obj);
                    }

                    final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                }
);
            }

            public int size()
            {
                return cls.getDeclaredFields().length;
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
;
    }

    public Iterable getDirectMethods()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                Iterator constructorIterator = Iterators.transform(Iterators.forArray(cls.getDeclaredConstructors()), new Function() {

                    public org.jf.dexlib2.iface.Method apply(Constructor input)
                    {
                        return new ReflectionConstructor(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Constructor)obj);
                    }

                    final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super();
                    }
                }
);
                Iterator directMethods = Iterators.filter(Iterators.forArray(cls.getDeclaredMethods()), new Predicate() {

                    public boolean apply(Method input)
                    {
                        return input != null && (input.getModifiers() & 0xa) != 0;
                    }

                    public volatile boolean apply(Object obj)
                    {
                        return apply((Method)obj);
                    }

                    final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super();
                    }
                }
);
                Iterator methodIterator = Iterators.transform(directMethods, new Function() {

                    public org.jf.dexlib2.iface.Method apply(Method input)
                    {
                        return new ReflectionMethod(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Method)obj);
                    }

                    final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super();
                    }
                }
);
                return Iterators.concat(constructorIterator, methodIterator);
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
;
    }

    public Iterable getVirtualMethods()
    {
        return new Iterable() {

            public Iterator iterator()
            {
                Iterator directMethods = Iterators.filter(Iterators.forArray(cls.getDeclaredMethods()), new Predicate() {

                    public boolean apply(Method input)
                    {
                        return input != null && (input.getModifiers() & 0xa) == 0;
                    }

                    public volatile boolean apply(Object obj)
                    {
                        return apply((Method)obj);
                    }

                    final _cls6 this$1;

                    
                    {
                        this.this$1 = _cls6.this;
                        super();
                    }
                }
);
                return Iterators.transform(directMethods, new Function() {

                    public org.jf.dexlib2.iface.Method apply(Method input)
                    {
                        return new ReflectionMethod(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Method)obj);
                    }

                    final _cls6 this$1;

                    
                    {
                        this.this$1 = _cls6.this;
                        super();
                    }
                }
);
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
;
    }

    public Set getMethods()
    {
        return new AbstractSet() {

            public Iterator iterator()
            {
                Iterator constructorIterator = Iterators.transform(Iterators.forArray(cls.getDeclaredConstructors()), new Function() {

                    public org.jf.dexlib2.iface.Method apply(Constructor input)
                    {
                        return new ReflectionConstructor(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Constructor)obj);
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
                Iterator methodIterator = Iterators.transform(Iterators.forArray(cls.getDeclaredMethods()), new Function() {

                    public org.jf.dexlib2.iface.Method apply(Method input)
                    {
                        return new ReflectionMethod(input);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply((Method)obj);
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
                return Iterators.concat(constructorIterator, methodIterator);
            }

            public int size()
            {
                return cls.getDeclaredMethods().length + cls.getDeclaredConstructors().length;
            }

            final ReflectionClassDef this$0;

            
            {
                this.this$0 = ReflectionClassDef.this;
                super();
            }
        }
;
    }

    public String getType()
    {
        return ReflectionUtils.javaToDexName(cls.getName());
    }

    public volatile Iterable getMethods()
    {
        return getMethods();
    }

    public volatile Iterable getFields()
    {
        return getFields();
    }

    private final Class cls;
    private static final int DIRECT_MODIFIERS = 10;

}
