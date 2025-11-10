// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Lister.java

package com.sun.xml.bind.v2.runtime.reflect;

import com.sun.istack.SAXException2;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.TODO;
import com.sun.xml.bind.v2.model.core.Adapter;
import com.sun.xml.bind.v2.model.core.ID;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.unmarshaller.*;
import java.lang.ref.WeakReference;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.Callable;
import javax.xml.bind.JAXBException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.reflect:
//            AdaptedLister, Utils, PrimitiveArrayListerBoolean, PrimitiveArrayListerByte, 
//            PrimitiveArrayListerCharacter, PrimitiveArrayListerDouble, PrimitiveArrayListerFloat, PrimitiveArrayListerInteger, 
//            PrimitiveArrayListerLong, PrimitiveArrayListerShort, ListIterator, Accessor

public abstract class Lister
{
    public static final class IDREFSIterator
        implements ListIterator
    {

        public boolean hasNext()
        {
            return i.hasNext();
        }

        public Object last()
        {
            return last;
        }

        public String next()
            throws SAXException, JAXBException
        {
            last = i.next();
            String id = context.grammar.getBeanInfo(last, true).getId(last, context);
            if(id == null)
                context.errorMissingId(last);
            return id;
        }

        public volatile Object next()
            throws SAXException, JAXBException
        {
            return next();
        }

        private final ListIterator i;
        private final XMLSerializer context;
        private Object last;

        private IDREFSIterator(ListIterator i, XMLSerializer context)
        {
            this.i = i;
            this.context = context;
        }

    }

    private static final class IDREFS extends Lister
    {
        private class Pack
            implements Patcher
        {

            public void add(String item)
            {
                idrefs.add(item);
            }

            public void run()
                throws SAXException
            {
                try
                {
                    Object pack = core.startPacking(bean, acc);
                    for(Iterator iterator1 = idrefs.iterator(); iterator1.hasNext();)
                    {
                        String id = (String)iterator1.next();
                        Callable callable = context.getObjectFromId(id, itemType);
                        Object t;
                        try
                        {
                            t = callable == null ? null : callable.call();
                        }
                        catch(SAXException e)
                        {
                            throw e;
                        }
                        catch(Exception e)
                        {
                            throw new SAXException2(e);
                        }
                        if(t == null)
                        {
                            context.errorUnresolvedIDREF(bean, id, location);
                        } else
                        {
                            TODO.prototype();
                            core.addToPack(pack, t);
                        }
                    }

                    core.endPacking(pack, bean, acc);
                }
                catch(AccessorException e)
                {
                    context.handleError(e);
                }
            }

            private final Object bean;
            private final List idrefs = new ArrayList();
            private final UnmarshallingContext context = UnmarshallingContext.getInstance();
            private final Accessor acc;
            private final LocatorEx location;
            final IDREFS this$0;

            public Pack(Object bean, Accessor acc)
            {
                this$0 = IDREFS.this;
                super();
                this.bean = bean;
                this.acc = acc;
                location = new com.sun.xml.bind.v2.runtime.unmarshaller.LocatorEx.Snapshot(context.getLocator());
                context.addPatcher(this);
            }
        }


        public ListIterator iterator(Object prop, XMLSerializer context)
        {
            ListIterator i = core.iterator(prop, context);
            return new IDREFSIterator(i, context);
        }

        public Pack startPacking(Object bean, Accessor acc)
        {
            return new Pack(bean, acc);
        }

        public void addToPack(Pack pack, String item)
        {
            pack.add(item);
        }

        public void endPacking(Pack pack1, Object obj, Accessor accessor)
        {
        }

        public void reset(Object bean, Accessor acc)
            throws AccessorException
        {
            core.reset(bean, acc);
        }

        public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
            throws AccessorException
        {
            endPacking((Pack)obj, obj1, accessor);
        }

        public volatile void addToPack(Object obj, Object obj1)
            throws AccessorException
        {
            addToPack((Pack)obj, (String)obj1);
        }

        public volatile Object startPacking(Object obj, Accessor accessor)
            throws AccessorException
        {
            return startPacking(obj, accessor);
        }

        private final Lister core;
        private final Class itemType;



        public IDREFS(Lister core, Class itemType)
        {
            this.core = core;
            this.itemType = itemType;
        }
    }

    public static final class CollectionLister extends Lister
    {

        public ListIterator iterator(Collection collection, XMLSerializer context)
        {
            final Iterator itr = collection.iterator();
            return new ListIterator() {

                public boolean hasNext()
                {
                    return itr.hasNext();
                }

                public Object next()
                {
                    return itr.next();
                }

                final Iterator val$itr;
                final CollectionLister this$0;

                
                {
                    this.this$0 = CollectionLister.this;
                    itr = iterator1;
                    super();
                }
            }
;
        }

        public Collection startPacking(Object bean, Accessor acc)
            throws AccessorException
        {
            Collection collection = (Collection)acc.get(bean);
            if(collection == null)
            {
                collection = (Collection)ClassFactory.create(implClass);
                if(!acc.isAdapted())
                    acc.set(bean, collection);
            }
            collection.clear();
            return collection;
        }

        public void addToPack(Collection collection, Object o)
        {
            collection.add(o);
        }

        public void endPacking(Collection collection, Object bean, Accessor acc)
            throws AccessorException
        {
            try
            {
                if(acc.isAdapted())
                    acc.set(bean, collection);
            }
            catch(AccessorException ae)
            {
                if(acc.isAdapted())
                    throw ae;
            }
        }

        public void reset(Object bean, Accessor acc)
            throws AccessorException
        {
            Collection collection = (Collection)acc.get(bean);
            if(collection == null)
            {
                return;
            } else
            {
                collection.clear();
                return;
            }
        }

        public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
            throws AccessorException
        {
            endPacking((Collection)obj, obj1, accessor);
        }

        public volatile void addToPack(Object obj, Object obj1)
            throws AccessorException
        {
            addToPack((Collection)obj, obj1);
        }

        public volatile Object startPacking(Object obj, Accessor accessor)
            throws AccessorException
        {
            return startPacking(obj, accessor);
        }

        public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
        {
            return iterator((Collection)obj, xmlserializer);
        }

        private final Class implClass;

        public CollectionLister(Class implClass)
        {
            this.implClass = implClass;
        }
    }

    public static final class Pack extends ArrayList
    {

        public Object[] build()
        {
            return super.toArray((Object[])Array.newInstance(itemType, size()));
        }

        private final Class itemType;

        public Pack(Class itemType)
        {
            this.itemType = itemType;
        }
    }

    private static final class ArrayLister extends Lister
    {

        public ListIterator iterator(final Object objects[], XMLSerializer context)
        {
            return new ListIterator() {

                public boolean hasNext()
                {
                    return idx < objects.length;
                }

                public Object next()
                {
                    return objects[idx++];
                }

                int idx;
                final Object val$objects[];
                final ArrayLister this$0;

                
                {
                    this.this$0 = ArrayLister.this;
                    objects = aobj;
                    super();
                    idx = 0;
                }
            }
;
        }

        public Pack startPacking(Object current, Accessor acc)
        {
            return new Pack(itemType);
        }

        public void addToPack(Pack objects, Object o)
        {
            objects.add(o);
        }

        public void endPacking(Pack pack, Object bean, Accessor acc)
            throws AccessorException
        {
            acc.set(bean, ((Object) (pack.build())));
        }

        public void reset(Object o, Accessor acc)
            throws AccessorException
        {
            acc.set(o, ((Object) ((Object[])Array.newInstance(itemType, 0))));
        }

        public volatile void endPacking(Object obj, Object obj1, Accessor accessor)
            throws AccessorException
        {
            endPacking((Pack)obj, obj1, accessor);
        }

        public volatile void addToPack(Object obj, Object obj1)
            throws AccessorException
        {
            addToPack((Pack)obj, obj1);
        }

        public volatile Object startPacking(Object obj, Accessor accessor)
            throws AccessorException
        {
            return startPacking(obj, accessor);
        }

        public volatile ListIterator iterator(Object obj, XMLSerializer xmlserializer)
        {
            return iterator((Object[])obj, xmlserializer);
        }

        private final Class itemType;

        public ArrayLister(Class itemType)
        {
            this.itemType = itemType;
        }
    }


    protected Lister()
    {
    }

    public abstract ListIterator iterator(Object obj, XMLSerializer xmlserializer);

    public abstract Object startPacking(Object obj, Accessor accessor)
        throws AccessorException;

    public abstract void addToPack(Object obj, Object obj1)
        throws AccessorException;

    public abstract void endPacking(Object obj, Object obj1, Accessor accessor)
        throws AccessorException;

    public abstract void reset(Object obj, Accessor accessor)
        throws AccessorException;

    public static Lister create(Type fieldType, ID idness, Adapter adapter)
    {
        Class rawType = (Class)Utils.REFLECTION_NAVIGATOR.erasure(fieldType);
        Class itemType;
        Lister l;
        if(rawType.isArray())
        {
            itemType = rawType.getComponentType();
            l = getArrayLister(itemType);
        } else
        if(java/util/Collection.isAssignableFrom(rawType))
        {
            Type bt = (Type)Utils.REFLECTION_NAVIGATOR.getBaseClass(fieldType, java/util/Collection);
            if(bt instanceof ParameterizedType)
                itemType = (Class)Utils.REFLECTION_NAVIGATOR.erasure(((ParameterizedType)bt).getActualTypeArguments()[0]);
            else
                itemType = java/lang/Object;
            l = new CollectionLister(getImplClass(rawType));
        } else
        {
            return null;
        }
        if(idness == ID.IDREF)
            l = new IDREFS(l, itemType);
        if(adapter != null)
            l = new AdaptedLister(l, (Class)adapter.adapterType);
        return l;
    }

    private static Class getImplClass(Class fieldType)
    {
        return ClassFactory.inferImplClass(fieldType, COLLECTION_IMPL_CLASSES);
    }

    private static Lister getArrayLister(Class componentType)
    {
        Lister l = null;
        if(componentType.isPrimitive())
        {
            l = (Lister)primitiveArrayListers.get(componentType);
        } else
        {
            WeakReference wr = (WeakReference)arrayListerCache.get(componentType);
            if(wr != null)
                l = (Lister)wr.get();
            if(l == null)
            {
                l = new ArrayLister(componentType);
                arrayListerCache.put(componentType, new WeakReference(l));
            }
        }
        if(!$assertionsDisabled && l == null)
            throw new AssertionError();
        else
            return l;
    }

    public static Lister getErrorInstance()
    {
        return ERROR;
    }

    private static final Map arrayListerCache = Collections.synchronizedMap(new WeakHashMap());
    static final Map primitiveArrayListers = new HashMap();
    public static final Lister ERROR = new Lister() {

        public ListIterator iterator(Object o, XMLSerializer context)
        {
            return Lister.EMPTY_ITERATOR;
        }

        public Object startPacking(Object o, Accessor accessor)
        {
            return null;
        }

        public void addToPack(Object obj, Object obj1)
        {
        }

        public void endPacking(Object obj, Object obj1, Accessor accessor1)
        {
        }

        public void reset(Object obj, Accessor accessor1)
        {
        }

    }
;
    private static final ListIterator EMPTY_ITERATOR = new ListIterator() {

        public boolean hasNext()
        {
            return false;
        }

        public Object next()
        {
            throw new IllegalStateException();
        }

    }
;
    private static final Class COLLECTION_IMPL_CLASSES[] = {
        java/util/ArrayList, java/util/LinkedList, java/util/HashSet, java/util/TreeSet, java/util/Stack
    };
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/reflect/Lister.desiredAssertionStatus();

    static 
    {
        PrimitiveArrayListerBoolean.register();
        PrimitiveArrayListerByte.register();
        PrimitiveArrayListerCharacter.register();
        PrimitiveArrayListerDouble.register();
        PrimitiveArrayListerFloat.register();
        PrimitiveArrayListerInteger.register();
        PrimitiveArrayListerLong.register();
        PrimitiveArrayListerShort.register();
    }

}
