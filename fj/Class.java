// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Class.java

package fj;

import fj.data.List;
import fj.data.Option;
import fj.data.Tree;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

// Referenced classes of package fj:
//            F, P2

public final class Class
{

    private Class(Class c)
    {
        this.c = c;
    }

    public List inheritance()
    {
        return List.unfold(new F() {

            public Option f(final Class c)
            {
                if(c == null)
                {
                    return Option.none();
                } else
                {
                    P2 p = new P2() {

                        public Class _1()
                        {
                            return c;
                        }

                        public Class _2()
                        {
                            return c.getSuperclass();
                        }

                        public volatile Object _2()
                        {
                            return _2();
                        }

                        public volatile Object _1()
                        {
                            return _1();
                        }

                        final Class val$c;
                        final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        c = class1;
                        super();
                    }
                    }
;
                    return Option.some(p);
                }
            }

            public volatile Object f(Object obj)
            {
                return f((Class)obj);
            }

            final Class this$0;

            
            {
                this.this$0 = Class.this;
                super();
            }
        }
, c).map(new F() {

            public Class f(Class c)
            {
                return Class.clas(c);
            }

            public volatile Object f(Object obj)
            {
                return f((Class)obj);
            }

            final Class this$0;

            
            {
                this.this$0 = Class.this;
                super();
            }
        }
);
    }

    public Tree classParameters()
    {
        return typeParameterTree(c);
    }

    public Tree superclassParameters()
    {
        return typeParameterTree(c.getGenericSuperclass());
    }

    public List interfaceParameters()
    {
        List ts = List.nil();
        Class aclass[] = c.getInterfaces();
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Type t = aclass[j];
            ts = ts.snoc(typeParameterTree(t));
        }

        return ts;
    }

    public static Tree typeParameterTree(Type t)
    {
        List typeArgs = List.nil();
        Tree types;
        if(t instanceof ParameterizedType)
        {
            ParameterizedType pt = (ParameterizedType)t;
            Type atype[] = pt.getActualTypeArguments();
            int i = atype.length;
            for(int j = 0; j < i; j++)
            {
                Type arg = atype[j];
                typeArgs = typeArgs.snoc(typeParameterTree(arg));
            }

            types = Tree.node(pt.getRawType(), typeArgs);
        } else
        {
            types = Tree.node(t, List.nil());
        }
        return types;
    }

    public Class clas()
    {
        return c;
    }

    public static Class clas(Class c)
    {
        return new Class(c);
    }

    private final Class c;
}
