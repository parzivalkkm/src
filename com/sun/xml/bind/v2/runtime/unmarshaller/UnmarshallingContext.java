// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnmarshallingContext.java

package com.sun.xml.bind.v2.runtime.unmarshaller;

import com.sun.istack.SAXParseException2;
import com.sun.xml.bind.IDResolver;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.api.ClassResolver;
import com.sun.xml.bind.unmarshaller.InfosetScanner;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.runtime.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.Callable;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.XMLConstants;
import javax.xml.bind.*;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.LocatorImpl;

// Referenced classes of package com.sun.xml.bind.v2.runtime.unmarshaller:
//            Scope, Patcher, StructureLoader, LocatorExWrapper, 
//            XmlVisitor, UnmarshallerImpl, Loader, TagName, 
//            Receiver, Intercepter, LocatorEx, Messages, 
//            XsiNilLoader, XsiTypeLoader

public final class UnmarshallingContext extends Coordinator
    implements NamespaceContext, ValidationEventHandler, ErrorHandler, XmlVisitor, XmlVisitor.TextPredictor
{
    private static final class ExpectedTypeRootLoader extends Loader
        implements Receiver
    {

        public void childElement(State state, TagName ea)
        {
            UnmarshallingContext context = state.getContext();
            QName qn = new QName(ea.uri, ea.local);
            state.prev.target = new JAXBElement(qn, context.expectedType.jaxbType, null, null);
            state.receiver = this;
            state.loader = new XsiNilLoader(context.expectedType.getLoader(null, true));
        }

        public void receive(State state, Object o)
        {
            JAXBElement e = (JAXBElement)state.target;
            e.setValue(o);
            state.getContext().recordOuterPeer(e);
            state.getContext().result = e;
        }

        private ExpectedTypeRootLoader()
        {
        }

    }

    private static final class DefaultRootLoader extends Loader
        implements Receiver
    {

        public void childElement(State state, TagName ea)
            throws SAXException
        {
            Loader loader = state.getContext().selectRootLoader(state, ea);
            if(loader != null)
            {
                state.loader = loader;
                state.receiver = this;
                return;
            }
            JaxBeanInfo beanInfo = XsiTypeLoader.parseXsiType(state, ea, null);
            if(beanInfo == null)
            {
                reportUnexpectedChildElement(ea, false);
                return;
            } else
            {
                state.loader = beanInfo.getLoader(null, false);
                state.prev.backup = new JAXBElement(ea.createQName(), java/lang/Object, null);
                state.receiver = this;
                return;
            }
        }

        public Collection getExpectedChildElements()
        {
            return UnmarshallingContext.getInstance().getJAXBContext().getValidRootNames();
        }

        public void receive(State state, Object o)
        {
            if(state.backup != null)
            {
                ((JAXBElement)state.backup).setValue(o);
                o = state.backup;
            }
            if(state.nil)
                ((JAXBElement)o).setNil(true);
            state.getContext().result = o;
        }

        private DefaultRootLoader()
        {
        }

    }

    private static class Factory
    {

        public Object createInstance()
            throws SAXException
        {
            try
            {
                return method.invoke(factorInstance, new Object[0]);
            }
            catch(IllegalAccessException e)
            {
                UnmarshallingContext.getInstance().handleError(e, false);
            }
            catch(InvocationTargetException e)
            {
                UnmarshallingContext.getInstance().handleError(e, false);
            }
            return null;
        }

        private final Object factorInstance;
        private final Method method;

        public Factory(Object factorInstance, Method method)
        {
            this.factorInstance = factorInstance;
            this.method = method;
        }
    }

    public final class State
    {

        public UnmarshallingContext getContext()
        {
            return UnmarshallingContext.this;
        }

        private void push()
        {
            if(UnmarshallingContext.logger.isLoggable(Level.FINEST))
                UnmarshallingContext.logger.log(Level.FINEST, "State.push");
            if(next == null)
            {
                if(!$assertionsDisabled && current != this)
                    throw new AssertionError();
                next = new State(this);
            }
            nil = false;
            State n = next;
            n.numNsDecl = nsLen;
            current = n;
        }

        private void pop()
        {
            if(UnmarshallingContext.logger.isLoggable(Level.FINEST))
                UnmarshallingContext.logger.log(Level.FINEST, "State.pop");
            if(!$assertionsDisabled && prev == null)
            {
                throw new AssertionError();
            } else
            {
                loader = null;
                nil = false;
                mixed = false;
                receiver = null;
                intercepter = null;
                elementDefaultValue = null;
                target = null;
                current = prev;
                next = null;
                return;
            }
        }

        public boolean isMixed()
        {
            return mixed;
        }

        public Object getTarget()
        {
            return target;
        }

        public void setLoader(Loader loader)
        {
            if(loader instanceof StructureLoader)
                mixed = !((StructureLoader)loader).getBeanInfo().hasElementOnlyContentModel();
            this.loader = loader;
        }

        public void setReceiver(Receiver receiver)
        {
            this.receiver = receiver;
        }

        public State getPrev()
        {
            return prev;
        }

        public void setIntercepter(Intercepter intercepter)
        {
            this.intercepter = intercepter;
        }

        public void setBackup(Object backup)
        {
            this.backup = backup;
        }

        public void setTarget(Object target)
        {
            this.target = target;
        }

        public Object getBackup()
        {
            return backup;
        }

        public boolean isNil()
        {
            return nil;
        }

        public void setNil(boolean nil)
        {
            this.nil = nil;
        }

        public Loader getLoader()
        {
            return loader;
        }

        public String getElementDefaultValue()
        {
            return elementDefaultValue;
        }

        public void setElementDefaultValue(String elementDefaultValue)
        {
            this.elementDefaultValue = elementDefaultValue;
        }

        private Loader loader;
        private Receiver receiver;
        private Intercepter intercepter;
        private Object target;
        private Object backup;
        private int numNsDecl;
        private String elementDefaultValue;
        private State prev;
        private State next;
        private boolean nil;
        private boolean mixed;
        static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/UnmarshallingContext.desiredAssertionStatus();
        final UnmarshallingContext this$0;























        private State(State prev)
        {
            this.this$0 = UnmarshallingContext.this;
            super();
            nil = false;
            mixed = false;
            this.prev = prev;
            if(prev != null)
            {
                prev.next = this;
                if(prev.mixed)
                    mixed = true;
            }
        }

    }


    public UnmarshallingContext(UnmarshallerImpl _parent, AssociationMap assoc)
    {
        locator = DUMMY_INSTANCE;
        isUnmarshalInProgress = true;
        aborted = false;
        patchers = null;
        patchersLen = 0;
        nsBind = new String[16];
        nsLen = 0;
        scopes = new Scope[16];
        scopeTop = 0;
        for(int i = 0; i < scopes.length; i++)
            scopes[i] = new Scope(this);

        parent = _parent;
        this.assoc = assoc;
        root = current = new State(null);
    }

    public void reset(InfosetScanner scanner, boolean isInplaceMode, JaxBeanInfo expectedType, IDResolver idResolver)
    {
        this.scanner = scanner;
        this.isInplaceMode = isInplaceMode;
        this.expectedType = expectedType;
        this.idResolver = idResolver;
    }

    public JAXBContextImpl getJAXBContext()
    {
        return parent.context;
    }

    public State getCurrentState()
    {
        return current;
    }

    public Loader selectRootLoader(State state, TagName tag)
        throws SAXException
    {
        Loader l = getJAXBContext().selectRootLoader(state, tag);
        if(l != null)
            return l;
        try
        {
            if(classResolver != null)
            {
                Class clazz = classResolver.resolveElementName(tag.uri, tag.local);
                if(clazz != null)
                {
                    JAXBContextImpl enhanced = getJAXBContext().createAugmented(clazz);
                    JaxBeanInfo bi = enhanced.getBeanInfo(clazz);
                    return bi.getLoader(enhanced, true);
                }
            }
        }
        catch(RuntimeException e)
        {
            throw e;
        }
        catch(Exception e)
        {
            handleError(e);
        }
        return null;
    }

    public void clearStates()
    {
        State last;
        for(last = current; last.next != null; last = last.next);
        while(last.prev != null) 
        {
            last.loader = null;
            last.nil = false;
            last.receiver = null;
            last.intercepter = null;
            last.elementDefaultValue = null;
            last.target = null;
            last = last.prev;
            last.next.prev = null;
            last.next = null;
        }
        current = last;
    }

    public void setFactories(Object factoryInstances)
    {
        factories.clear();
        if(factoryInstances == null)
            return;
        if(factoryInstances instanceof Object[])
        {
            Object aobj[] = (Object[])factoryInstances;
            int i = aobj.length;
            for(int j = 0; j < i; j++)
            {
                Object factory = aobj[j];
                addFactory(factory);
            }

        } else
        {
            addFactory(factoryInstances);
        }
    }

    private void addFactory(Object factory)
    {
        Method amethod[] = factory.getClass().getMethods();
        int i = amethod.length;
        for(int j = 0; j < i; j++)
        {
            Method m = amethod[j];
            if(m.getName().startsWith("create") && m.getParameterTypes().length <= 0)
            {
                Class type = m.getReturnType();
                factories.put(type, new Factory(factory, m));
            }
        }

    }

    public void startDocument(LocatorEx locator, NamespaceContext nsContext)
        throws SAXException
    {
        if(locator != null)
            this.locator = locator;
        environmentNamespaceContext = nsContext;
        result = null;
        current = root;
        patchersLen = 0;
        aborted = false;
        isUnmarshalInProgress = true;
        nsLen = 0;
        if(expectedType != null)
            root.loader = EXPECTED_TYPE_ROOT_LOADER;
        else
            root.loader = DEFAULT_ROOT_LOADER;
        idResolver.startDocument(this);
    }

    public void startElement(TagName tagName)
        throws SAXException
    {
        pushCoordinator();
        _startElement(tagName);
        popCoordinator();
        break MISSING_BLOCK_LABEL_23;
        Exception exception;
        exception;
        popCoordinator();
        throw exception;
    }

    private void _startElement(TagName tagName)
        throws SAXException
    {
        if(assoc != null)
            currentElement = scanner.getCurrentElement();
        Loader h = current.loader;
        current.push();
        h.childElement(current, tagName);
        if(!$assertionsDisabled && current.loader == null)
        {
            throw new AssertionError();
        } else
        {
            current.loader.startElement(current, tagName);
            return;
        }
    }

    public void text(CharSequence pcdata)
        throws SAXException
    {
        pushCoordinator();
        if(current.elementDefaultValue != null && pcdata.length() == 0)
            pcdata = current.elementDefaultValue;
        current.loader.text(current, pcdata);
        popCoordinator();
        break MISSING_BLOCK_LABEL_60;
        Exception exception;
        exception;
        popCoordinator();
        throw exception;
    }

    public final void endElement(TagName tagName)
        throws SAXException
    {
        pushCoordinator();
        State child = current;
        child.loader.leaveElement(child, tagName);
        Object target = child.target;
        Receiver recv = child.receiver;
        Intercepter intercepter = child.intercepter;
        child.pop();
        if(intercepter != null)
            target = intercepter.intercept(current, target);
        if(recv != null)
            recv.receive(current, target);
        popCoordinator();
        break MISSING_BLOCK_LABEL_90;
        Exception exception;
        exception;
        popCoordinator();
        throw exception;
    }

    public void endDocument()
        throws SAXException
    {
        runPatchers();
        idResolver.endDocument();
        isUnmarshalInProgress = false;
        currentElement = null;
        locator = DUMMY_INSTANCE;
        environmentNamespaceContext = null;
        if(!$assertionsDisabled && root != current)
            throw new AssertionError();
        else
            return;
    }

    /**
     * @deprecated Method expectText is deprecated
     */

    public boolean expectText()
    {
        return current.loader.expectText;
    }

    /**
     * @deprecated Method getPredictor is deprecated
     */

    public XmlVisitor.TextPredictor getPredictor()
    {
        return this;
    }

    public UnmarshallingContext getContext()
    {
        return this;
    }

    public Object getResult()
        throws UnmarshalException
    {
        if(isUnmarshalInProgress)
            throw new IllegalStateException();
        if(!aborted)
            return result;
        else
            throw new UnmarshalException((String)null);
    }

    void clearResult()
    {
        if(isUnmarshalInProgress)
        {
            throw new IllegalStateException();
        } else
        {
            result = null;
            return;
        }
    }

    public Object createInstance(Class clazz)
        throws SAXException
    {
        if(!factories.isEmpty())
        {
            Factory factory = (Factory)factories.get(clazz);
            if(factory != null)
                return factory.createInstance();
        }
        return ClassFactory.create(clazz);
    }

    public Object createInstance(JaxBeanInfo beanInfo)
        throws SAXException
    {
        if(!factories.isEmpty())
        {
            Factory factory = (Factory)factories.get(beanInfo.jaxbType);
            if(factory != null)
                return factory.createInstance();
        }
        try
        {
            return beanInfo.createInstance(this);
        }
        catch(IllegalAccessException e)
        {
            Loader.reportError((new StringBuilder()).append("Unable to create an instance of ").append(beanInfo.jaxbType.getName()).toString(), e, false);
        }
        catch(InvocationTargetException e)
        {
            Loader.reportError((new StringBuilder()).append("Unable to create an instance of ").append(beanInfo.jaxbType.getName()).toString(), e, false);
        }
        catch(InstantiationException e)
        {
            Loader.reportError((new StringBuilder()).append("Unable to create an instance of ").append(beanInfo.jaxbType.getName()).toString(), e, false);
        }
        return null;
    }

    public void handleEvent(ValidationEvent event, boolean canRecover)
        throws SAXException
    {
        ValidationEventHandler eventHandler = parent.getEventHandler();
        boolean recover = eventHandler.handleEvent(event);
        if(!recover)
            aborted = true;
        if(!canRecover || !recover)
            throw new SAXParseException2(event.getMessage(), locator, new UnmarshalException(event.getMessage(), event.getLinkedException()));
        else
            return;
    }

    public boolean handleEvent(ValidationEvent event)
    {
        try
        {
            boolean recover = parent.getEventHandler().handleEvent(event);
            if(!recover)
                aborted = true;
            return recover;
        }
        catch(RuntimeException re)
        {
            return false;
        }
    }

    public void handleError(Exception e)
        throws SAXException
    {
        handleError(e, true);
    }

    public void handleError(Exception e, boolean canRecover)
        throws SAXException
    {
        handleEvent(new ValidationEventImpl(1, e.getMessage(), locator.getLocation(), e), canRecover);
    }

    public void handleError(String msg)
    {
        handleEvent(new ValidationEventImpl(1, msg, locator.getLocation()));
    }

    protected ValidationEventLocator getLocation()
    {
        return locator.getLocation();
    }

    public LocatorEx getLocator()
    {
        return locator;
    }

    public void errorUnresolvedIDREF(Object bean, String idref, LocatorEx loc)
        throws SAXException
    {
        handleEvent(new ValidationEventImpl(1, Messages.UNRESOLVED_IDREF.format(new Object[] {
            idref
        }), loc.getLocation()), true);
    }

    public void addPatcher(Patcher job)
    {
        if(patchers == null)
            patchers = new Patcher[32];
        if(patchers.length == patchersLen)
        {
            Patcher buf[] = new Patcher[patchersLen * 2];
            System.arraycopy(patchers, 0, buf, 0, patchersLen);
            patchers = buf;
        }
        patchers[patchersLen++] = job;
    }

    private void runPatchers()
        throws SAXException
    {
        if(patchers != null)
        {
            for(int i = 0; i < patchersLen; i++)
            {
                patchers[i].run();
                patchers[i] = null;
            }

        }
    }

    public String addToIdTable(String id)
        throws SAXException
    {
        Object o = current.target;
        if(o == null)
            o = current.prev.target;
        idResolver.bind(id, o);
        return id;
    }

    public Callable getObjectFromId(String id, Class targetType)
        throws SAXException
    {
        return idResolver.resolve(id, targetType);
    }

    public void startPrefixMapping(String prefix, String uri)
    {
        if(nsBind.length == nsLen)
        {
            String n[] = new String[nsLen * 2];
            System.arraycopy(nsBind, 0, n, 0, nsLen);
            nsBind = n;
        }
        nsBind[nsLen++] = prefix;
        nsBind[nsLen++] = uri;
    }

    public void endPrefixMapping(String prefix)
    {
        nsLen -= 2;
    }

    private String resolveNamespacePrefix(String prefix)
    {
        if(prefix.equals("xml"))
            return "http://www.w3.org/XML/1998/namespace";
        for(int i = nsLen - 2; i >= 0; i -= 2)
            if(prefix.equals(nsBind[i]))
                return nsBind[i + 1];

        if(environmentNamespaceContext != null)
            return environmentNamespaceContext.getNamespaceURI(prefix.intern());
        if(prefix.equals(""))
            return "";
        else
            return null;
    }

    public String[] getNewlyDeclaredPrefixes()
    {
        return getPrefixList(current.prev.numNsDecl);
    }

    public String[] getAllDeclaredPrefixes()
    {
        return getPrefixList(0);
    }

    private String[] getPrefixList(int startIndex)
    {
        int size = (current.numNsDecl - startIndex) / 2;
        String r[] = new String[size];
        for(int i = 0; i < r.length; i++)
            r[i] = nsBind[startIndex + i * 2];

        return r;
    }

    public Iterator getPrefixes(String uri)
    {
        return Collections.unmodifiableList(getAllPrefixesInList(uri)).iterator();
    }

    private List getAllPrefixesInList(String uri)
    {
        List a = new ArrayList();
        if(uri == null)
            throw new IllegalArgumentException();
        if(uri.equals("http://www.w3.org/XML/1998/namespace"))
        {
            a.add("xml");
            return a;
        }
        if(uri.equals("http://www.w3.org/2000/xmlns/"))
        {
            a.add("xmlns");
            return a;
        }
        for(int i = nsLen - 2; i >= 0; i -= 2)
            if(uri.equals(nsBind[i + 1]) && getNamespaceURI(nsBind[i]).equals(nsBind[i + 1]))
                a.add(nsBind[i]);

        return a;
    }

    public String getPrefix(String uri)
    {
        if(uri == null)
            throw new IllegalArgumentException();
        if(uri.equals("http://www.w3.org/XML/1998/namespace"))
            return "xml";
        if(uri.equals("http://www.w3.org/2000/xmlns/"))
            return "xmlns";
        for(int i = nsLen - 2; i >= 0; i -= 2)
            if(uri.equals(nsBind[i + 1]) && getNamespaceURI(nsBind[i]).equals(nsBind[i + 1]))
                return nsBind[i];

        if(environmentNamespaceContext != null)
            return environmentNamespaceContext.getPrefix(uri);
        else
            return null;
    }

    public String getNamespaceURI(String prefix)
    {
        if(prefix == null)
            throw new IllegalArgumentException();
        if(prefix.equals("xmlns"))
            return "http://www.w3.org/2000/xmlns/";
        else
            return resolveNamespacePrefix(prefix);
    }

    public void startScope(int frameSize)
    {
        scopeTop += frameSize;
        if(scopeTop >= scopes.length)
        {
            Scope s[] = new Scope[Math.max(scopeTop + 1, scopes.length * 2)];
            System.arraycopy(scopes, 0, s, 0, scopes.length);
            for(int i = scopes.length; i < s.length; i++)
                s[i] = new Scope(this);

            scopes = s;
        }
    }

    public void endScope(int frameSize)
        throws SAXException
    {
        try
        {
            while(frameSize > 0) 
            {
                scopes[scopeTop].finish();
                frameSize--;
                scopeTop--;
            }
        }
        catch(AccessorException e)
        {
            handleError(e);
            for(; frameSize > 0; frameSize--)
                scopes[scopeTop--] = new Scope(this);

        }
    }

    public Scope getScope(int offset)
    {
        return scopes[scopeTop - offset];
    }

    public void recordInnerPeer(Object innerPeer)
    {
        if(assoc != null)
            assoc.addInner(currentElement, innerPeer);
    }

    public Object getInnerPeer()
    {
        if(assoc != null && isInplaceMode)
            return assoc.getInnerPeer(currentElement);
        else
            return null;
    }

    public void recordOuterPeer(Object outerPeer)
    {
        if(assoc != null)
            assoc.addOuter(currentElement, outerPeer);
    }

    public Object getOuterPeer()
    {
        if(assoc != null && isInplaceMode)
            return assoc.getOuterPeer(currentElement);
        else
            return null;
    }

    public String getXMIMEContentType()
    {
        Object t = current.target;
        if(t == null)
            return null;
        else
            return getJAXBContext().getXMIMEContentType(t);
    }

    public static UnmarshallingContext getInstance()
    {
        return (UnmarshallingContext)Coordinator._getInstance();
    }

    public Collection getCurrentExpectedElements()
    {
        pushCoordinator();
        Collection collection;
        State s = getCurrentState();
        Loader l = s.loader;
        collection = l == null ? null : l.getExpectedChildElements();
        popCoordinator();
        return collection;
        Exception exception;
        exception;
        popCoordinator();
        throw exception;
    }

    public Collection getCurrentExpectedAttributes()
    {
        pushCoordinator();
        Collection collection;
        State s = getCurrentState();
        Loader l = s.loader;
        collection = l == null ? null : l.getExpectedAttributes();
        popCoordinator();
        return collection;
        Exception exception;
        exception;
        popCoordinator();
        throw exception;
    }

    public StructureLoader getStructureLoader()
    {
        if(current.loader instanceof StructureLoader)
            return (StructureLoader)current.loader;
        else
            return null;
    }

    public boolean shouldErrorBeReported()
        throws SAXException
    {
        if(logger.isLoggable(Level.FINEST))
            return true;
        if(errorsCounter >= 0)
        {
            errorsCounter--;
            if(errorsCounter == 0)
                handleEvent(new ValidationEventImpl(0, Messages.ERRORS_LIMIT_EXCEEDED.format(new Object[0]), getLocator().getLocation(), null), true);
        }
        return errorsCounter >= 0;
    }

    private static final Logger logger = Logger.getLogger(com/sun/xml/bind/v2/runtime/unmarshaller/UnmarshallingContext.getName());
    private final State root;
    private State current;
    private static final LocatorEx DUMMY_INSTANCE;
    private LocatorEx locator;
    private Object result;
    private JaxBeanInfo expectedType;
    private IDResolver idResolver;
    private boolean isUnmarshalInProgress;
    private boolean aborted;
    public final UnmarshallerImpl parent;
    private final AssociationMap assoc;
    private boolean isInplaceMode;
    private InfosetScanner scanner;
    private Object currentElement;
    private NamespaceContext environmentNamespaceContext;
    public ClassResolver classResolver;
    public ClassLoader classLoader;
    private static volatile int errorsCounter = 10;
    private final Map factories = new HashMap();
    private Patcher patchers[];
    private int patchersLen;
    private String nsBind[];
    private int nsLen;
    private Scope scopes[];
    private int scopeTop;
    private static final Loader DEFAULT_ROOT_LOADER = new DefaultRootLoader();
    private static final Loader EXPECTED_TYPE_ROOT_LOADER = new ExpectedTypeRootLoader();
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/unmarshaller/UnmarshallingContext.desiredAssertionStatus();

    static 
    {
        LocatorImpl loc = new LocatorImpl();
        loc.setPublicId(null);
        loc.setSystemId(null);
        loc.setLineNumber(-1);
        loc.setColumnNumber(-1);
        DUMMY_INSTANCE = new LocatorExWrapper(loc);
    }






}
