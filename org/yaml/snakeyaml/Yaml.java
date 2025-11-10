// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Yaml.java

package org.yaml.snakeyaml;

import java.io.*;
import java.util.*;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.composer.Composer;
import org.yaml.snakeyaml.constructor.BaseConstructor;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.emitter.Emitable;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.introspector.BeanAccess;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.parser.Parser;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.reader.UnicodeReader;
import org.yaml.snakeyaml.representer.Representer;
import org.yaml.snakeyaml.resolver.Resolver;
import org.yaml.snakeyaml.serializer.Serializer;

// Referenced classes of package org.yaml.snakeyaml:
//            LoaderOptions, DumperOptions, TypeDescription

public class Yaml
{
    private static class EventIterable
        implements Iterable
    {

        public Iterator iterator()
        {
            return iterator;
        }

        private final Iterator iterator;

        public EventIterable(Iterator iterator)
        {
            this.iterator = iterator;
        }
    }

    private static class NodeIterable
        implements Iterable
    {

        public Iterator iterator()
        {
            return iterator;
        }

        private final Iterator iterator;

        public NodeIterable(Iterator iterator)
        {
            this.iterator = iterator;
        }
    }

    private static class YamlIterable
        implements Iterable
    {

        public Iterator iterator()
        {
            return iterator;
        }

        private final Iterator iterator;

        public YamlIterable(Iterator iterator)
        {
            this.iterator = iterator;
        }
    }

    private static class SilentEmitter
        implements Emitable
    {

        public List getEvents()
        {
            return events;
        }

        public void emit(Event event)
            throws IOException
        {
            events.add(event);
        }

        private final List events;

        private SilentEmitter()
        {
            events = new ArrayList(100);
        }

    }


    public Yaml()
    {
        this(((BaseConstructor) (new Constructor(new LoaderOptions()))), new Representer(new DumperOptions()));
    }

    public Yaml(DumperOptions dumperOptions)
    {
        this(((BaseConstructor) (new Constructor(new LoaderOptions()))), new Representer(dumperOptions), dumperOptions);
    }

    public Yaml(LoaderOptions loadingConfig)
    {
        this(((BaseConstructor) (new Constructor(loadingConfig))), new Representer(new DumperOptions()), new DumperOptions(), loadingConfig);
    }

    public Yaml(Representer representer)
    {
        this(((BaseConstructor) (new Constructor(new LoaderOptions()))), representer);
    }

    public Yaml(BaseConstructor constructor)
    {
        this(constructor, new Representer(new DumperOptions()));
    }

    public Yaml(BaseConstructor constructor, Representer representer)
    {
        this(constructor, representer, initDumperOptions(representer));
    }

    private static DumperOptions initDumperOptions(Representer representer)
    {
        DumperOptions dumperOptions = new DumperOptions();
        dumperOptions.setDefaultFlowStyle(representer.getDefaultFlowStyle());
        dumperOptions.setDefaultScalarStyle(representer.getDefaultScalarStyle());
        dumperOptions.setAllowReadOnlyProperties(representer.getPropertyUtils().isAllowReadOnlyProperties());
        dumperOptions.setTimeZone(representer.getTimeZone());
        return dumperOptions;
    }

    public Yaml(Representer representer, DumperOptions dumperOptions)
    {
        this(((BaseConstructor) (new Constructor(new LoaderOptions()))), representer, dumperOptions);
    }

    public Yaml(BaseConstructor constructor, Representer representer, DumperOptions dumperOptions)
    {
        this(constructor, representer, dumperOptions, constructor.getLoadingConfig(), new Resolver());
    }

    public Yaml(BaseConstructor constructor, Representer representer, DumperOptions dumperOptions, LoaderOptions loadingConfig)
    {
        this(constructor, representer, dumperOptions, loadingConfig, new Resolver());
    }

    public Yaml(BaseConstructor constructor, Representer representer, DumperOptions dumperOptions, Resolver resolver)
    {
        this(constructor, representer, dumperOptions, new LoaderOptions(), resolver);
    }

    public Yaml(BaseConstructor constructor, Representer representer, DumperOptions dumperOptions, LoaderOptions loadingConfig, Resolver resolver)
    {
        if(constructor == null)
            throw new NullPointerException("Constructor must be provided");
        if(representer == null)
            throw new NullPointerException("Representer must be provided");
        if(dumperOptions == null)
            throw new NullPointerException("DumperOptions must be provided");
        if(loadingConfig == null)
            throw new NullPointerException("LoaderOptions must be provided");
        if(resolver == null)
            throw new NullPointerException("Resolver must be provided");
        if(!constructor.isExplicitPropertyUtils())
            constructor.setPropertyUtils(representer.getPropertyUtils());
        else
        if(!representer.isExplicitPropertyUtils())
            representer.setPropertyUtils(constructor.getPropertyUtils());
        this.constructor = constructor;
        this.constructor.setAllowDuplicateKeys(loadingConfig.isAllowDuplicateKeys());
        this.constructor.setWrappedToRootException(loadingConfig.isWrappedToRootException());
        if(!dumperOptions.getIndentWithIndicator() && dumperOptions.getIndent() <= dumperOptions.getIndicatorIndent())
        {
            throw new YAMLException("Indicator indent must be smaller then indent.");
        } else
        {
            representer.setDefaultFlowStyle(dumperOptions.getDefaultFlowStyle());
            representer.setDefaultScalarStyle(dumperOptions.getDefaultScalarStyle());
            representer.getPropertyUtils().setAllowReadOnlyProperties(dumperOptions.isAllowReadOnlyProperties());
            representer.setTimeZone(dumperOptions.getTimeZone());
            this.representer = representer;
            this.dumperOptions = dumperOptions;
            this.loadingConfig = loadingConfig;
            this.resolver = resolver;
            name = (new StringBuilder()).append("Yaml:").append(System.identityHashCode(this)).toString();
            return;
        }
    }

    public String dump(Object data)
    {
        List list = new ArrayList(1);
        list.add(data);
        return dumpAll(list.iterator());
    }

    public Node represent(Object data)
    {
        return representer.represent(data);
    }

    public String dumpAll(Iterator data)
    {
        StringWriter buffer = new StringWriter();
        dumpAll(data, ((Writer) (buffer)), null);
        return buffer.toString();
    }

    public void dump(Object data, Writer output)
    {
        List list = new ArrayList(1);
        list.add(data);
        dumpAll(list.iterator(), output, null);
    }

    public void dumpAll(Iterator data, Writer output)
    {
        dumpAll(data, output, null);
    }

    private void dumpAll(Iterator data, Writer output, Tag rootTag)
    {
        Serializer serializer = new Serializer(new Emitter(output, dumperOptions), resolver, dumperOptions, rootTag);
        try
        {
            serializer.open();
            Node node;
            for(; data.hasNext(); serializer.serialize(node))
                node = representer.represent(data.next());

            serializer.close();
        }
        catch(IOException e)
        {
            throw new YAMLException(e);
        }
    }

    public String dumpAs(Object data, Tag rootTag, DumperOptions.FlowStyle flowStyle)
    {
        DumperOptions.FlowStyle oldStyle = representer.getDefaultFlowStyle();
        if(flowStyle != null)
            representer.setDefaultFlowStyle(flowStyle);
        List list = new ArrayList(1);
        list.add(data);
        StringWriter buffer = new StringWriter();
        dumpAll(list.iterator(), buffer, rootTag);
        representer.setDefaultFlowStyle(oldStyle);
        return buffer.toString();
    }

    public String dumpAsMap(Object data)
    {
        return dumpAs(data, Tag.MAP, DumperOptions.FlowStyle.BLOCK);
    }

    public void serialize(Node node, Writer output)
    {
        Serializer serializer = new Serializer(new Emitter(output, dumperOptions), resolver, dumperOptions, null);
        try
        {
            serializer.open();
            serializer.serialize(node);
            serializer.close();
        }
        catch(IOException e)
        {
            throw new YAMLException(e);
        }
    }

    public List serialize(Node data)
    {
        SilentEmitter emitter = new SilentEmitter();
        Serializer serializer = new Serializer(emitter, resolver, dumperOptions, null);
        try
        {
            serializer.open();
            serializer.serialize(data);
            serializer.close();
        }
        catch(IOException e)
        {
            throw new YAMLException(e);
        }
        return emitter.getEvents();
    }

    public Object load(String yaml)
    {
        return loadFromReader(new StreamReader(yaml), java/lang/Object);
    }

    public Object load(InputStream io)
    {
        return loadFromReader(new StreamReader(new UnicodeReader(io)), java/lang/Object);
    }

    public Object load(Reader io)
    {
        return loadFromReader(new StreamReader(io), java/lang/Object);
    }

    public Object loadAs(Reader io, Class type)
    {
        return loadFromReader(new StreamReader(io), type);
    }

    public Object loadAs(String yaml, Class type)
    {
        return loadFromReader(new StreamReader(yaml), type);
    }

    public Object loadAs(InputStream input, Class type)
    {
        return loadFromReader(new StreamReader(new UnicodeReader(input)), type);
    }

    private Object loadFromReader(StreamReader sreader, Class type)
    {
        Composer composer = new Composer(new ParserImpl(sreader, loadingConfig), resolver, loadingConfig);
        constructor.setComposer(composer);
        return constructor.getSingleData(type);
    }

    public Iterable loadAll(Reader yaml)
    {
        Composer composer = new Composer(new ParserImpl(new StreamReader(yaml), loadingConfig), resolver, loadingConfig);
        constructor.setComposer(composer);
        Iterator result = new Iterator() {

            public boolean hasNext()
            {
                return constructor.checkData();
            }

            public Object next()
            {
                return constructor.getData();
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            final Yaml this$0;

            
            {
                this.this$0 = Yaml.this;
                super();
            }
        }
;
        return new YamlIterable(result);
    }

    public Iterable loadAll(String yaml)
    {
        return loadAll(((Reader) (new StringReader(yaml))));
    }

    public Iterable loadAll(InputStream yaml)
    {
        return loadAll(((Reader) (new UnicodeReader(yaml))));
    }

    public Node compose(Reader yaml)
    {
        Composer composer = new Composer(new ParserImpl(new StreamReader(yaml), loadingConfig), resolver, loadingConfig);
        return composer.getSingleNode();
    }

    public Iterable composeAll(Reader yaml)
    {
        final Composer composer = new Composer(new ParserImpl(new StreamReader(yaml), loadingConfig), resolver, loadingConfig);
        Iterator result = new Iterator() {

            public boolean hasNext()
            {
                return composer.checkNode();
            }

            public Node next()
            {
                Node node = composer.getNode();
                if(node != null)
                    return node;
                else
                    throw new NoSuchElementException("No Node is available.");
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            final Composer val$composer;
            final Yaml this$0;

            
            {
                this.this$0 = Yaml.this;
                composer = composer1;
                super();
            }
        }
;
        return new NodeIterable(result);
    }

    public void addImplicitResolver(Tag tag, Pattern regexp, String first)
    {
        resolver.addImplicitResolver(tag, regexp, first);
    }

    public void addImplicitResolver(Tag tag, Pattern regexp, String first, int limit)
    {
        resolver.addImplicitResolver(tag, regexp, first, limit);
    }

    public String toString()
    {
        return name;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Iterable parse(Reader yaml)
    {
        final Parser parser = new ParserImpl(new StreamReader(yaml), loadingConfig);
        Iterator result = new Iterator() {

            public boolean hasNext()
            {
                return parser.peekEvent() != null;
            }

            public Event next()
            {
                Event event = parser.getEvent();
                if(event != null)
                    return event;
                else
                    throw new NoSuchElementException("No Event is available.");
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object next()
            {
                return next();
            }

            final Parser val$parser;
            final Yaml this$0;

            
            {
                this.this$0 = Yaml.this;
                parser = parser1;
                super();
            }
        }
;
        return new EventIterable(result);
    }

    public void setBeanAccess(BeanAccess beanAccess)
    {
        constructor.getPropertyUtils().setBeanAccess(beanAccess);
        representer.getPropertyUtils().setBeanAccess(beanAccess);
    }

    public void addTypeDescription(TypeDescription td)
    {
        constructor.addTypeDescription(td);
        representer.addTypeDescription(td);
    }

    protected final Resolver resolver;
    private String name;
    protected BaseConstructor constructor;
    protected Representer representer;
    protected DumperOptions dumperOptions;
    protected LoaderOptions loadingConfig;
}
