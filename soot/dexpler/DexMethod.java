// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexMethod.java

package soot.dexpler;

import java.util.*;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.value.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.Jimple;
import soot.jimple.toolkits.typing.TypeAssigner;
import soot.options.Options;

// Referenced classes of package soot.dexpler:
//            DexType, Util, DexBody, InvalidDalvikBytecodeException

public class DexMethod
{

    public DexMethod(org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexFile, SootClass declaringClass)
    {
        dexEntry = dexFile;
        this.declaringClass = declaringClass;
    }

    public SootMethod makeSootMethod(Method method)
    {
        int accessFlags = method.getAccessFlags();
        String name = method.getName();
        List thrownExceptions = getThrownExceptions(method);
        List parameterTypes = getParameterTypes(method);
        Type returnType = DexType.toSoot(method.getReturnType());
        SootMethod sm = declaringClass.getMethodUnsafe(name, parameterTypes, returnType);
        if(sm == null)
            sm = Scene.v().makeSootMethod(name, parameterTypes, returnType, accessFlags, thrownExceptions);
        int flags = method.getAccessFlags();
        if(Modifier.isAbstract(flags) || Modifier.isNative(flags) || Options.v().oaat() && declaringClass.resolvingLevel() <= 2)
        {
            return sm;
        } else
        {
            sm.setSource(createMethodSource(method));
            return sm;
        }
    }

    protected MethodSource createMethodSource(final Method method)
    {
        return new MethodSource() {

            public Body getBody(SootMethod m, String phaseName)
            {
                Body b = Jimple.v().newBody(m);
                try
                {
                    DexBody dexBody = new DexBody(dexEntry, method, declaringClass.getType());
                    dexBody.jimplify(b, m);
                }
                catch(InvalidDalvikBytecodeException e)
                {
                    String msg = (new StringBuilder()).append("Warning: Invalid bytecode in method ").append(m).append(": ").append(e).toString();
                    DexMethod.logger.debug((new StringBuilder()).append("").append(msg).toString());
                    Util.emptyBody(b);
                    Util.addExceptionAfterUnit(b, "java.lang.RuntimeException", b.getUnits().getLast(), (new StringBuilder()).append("Soot has detected that this method contains invalid Dalvik bytecode, which would have throw an exception at runtime. [").append(msg).append("]").toString());
                    TypeAssigner.v().transform(b);
                }
                m.setActiveBody(b);
                return m.getActiveBody();
            }

            final Method val$method;
            final DexMethod this$0;

            
            {
                this.this$0 = DexMethod.this;
                method = method1;
                super();
            }
        }
;
    }

    protected List getParameterTypes(Method method)
    {
        List parameterTypes = new ArrayList();
        if(method.getParameters() != null)
        {
            List parameters = method.getParameterTypes();
            Type type;
            for(Iterator iterator = parameters.iterator(); iterator.hasNext(); parameterTypes.add(type))
            {
                CharSequence t = (CharSequence)iterator.next();
                type = DexType.toSoot(t.toString());
            }

        }
        return parameterTypes;
    }

    protected List getThrownExceptions(Method method)
    {
        List thrownExceptions = new ArrayList();
        for(Iterator iterator = method.getAnnotations().iterator(); iterator.hasNext();)
        {
            Annotation a = (Annotation)iterator.next();
            Type atype = DexType.toSoot(a.getType());
            String atypes = atype.toString();
            if(atypes.equals("dalvik.annotation.Throws"))
            {
                Iterator iterator1 = a.getElements().iterator();
                while(iterator1.hasNext()) 
                {
                    AnnotationElement ae = (AnnotationElement)iterator1.next();
                    EncodedValue ev = ae.getValue();
                    if(ev instanceof ArrayEncodedValue)
                    {
                        Iterator iterator2 = ((ArrayEncodedValue)ev).getValue().iterator();
                        while(iterator2.hasNext()) 
                        {
                            EncodedValue evSub = (EncodedValue)iterator2.next();
                            if(evSub instanceof TypeEncodedValue)
                            {
                                TypeEncodedValue valueType = (TypeEncodedValue)evSub;
                                String exceptionName = valueType.getValue();
                                String dottedName = Util.dottedClassName(exceptionName);
                                thrownExceptions.add(SootResolver.v().makeClassRef(dottedName));
                            }
                        }
                    }
                }
            }
        }

        return thrownExceptions;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dexpler/DexMethod);
    protected final org.jf.dexlib2.iface.MultiDexContainer.DexEntry dexEntry;
    protected final SootClass declaringClass;


}
