// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSootFieldRef.java

package soot;

import java.util.ArrayDeque;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.options.Options;

// Referenced classes of package soot:
//            ResolutionFailedException, Modifier, SootClass, ConflictingFieldRefException, 
//            SootFieldRef, Type, SootField, Scene

public class AbstractSootFieldRef
    implements SootFieldRef
{
    public class FieldResolutionFailedException extends ResolutionFailedException
    {

        public String toString()
        {
            StringBuffer ret = new StringBuffer();
            ret.append(super.toString());
            resolve(ret);
            return ret.toString();
        }

        private static final long serialVersionUID = 0xbf5e9bbee208bbb5L;
        final AbstractSootFieldRef this$0;

        public FieldResolutionFailedException()
        {
            this.this$0 = AbstractSootFieldRef.this;
            super((new StringBuilder()).append("Class ").append(declaringClass).append(" doesn't have field ").append(name).append(" : ").append(type).append("; failed to resolve in superclasses and interfaces").toString());
        }
    }


    public AbstractSootFieldRef(SootClass declaringClass, String name, Type type, boolean isStatic)
    {
        this.declaringClass = declaringClass;
        this.name = name;
        this.type = type;
        this.isStatic = isStatic;
        if(declaringClass == null)
            throw new RuntimeException("Attempt to create SootFieldRef with null class");
        if(name == null)
            throw new RuntimeException("Attempt to create SootFieldRef with null name");
        if(type == null)
            throw new RuntimeException("Attempt to create SootFieldRef with null type");
        else
            return;
    }

    public SootClass declaringClass()
    {
        return declaringClass;
    }

    public String name()
    {
        return name;
    }

    public Type type()
    {
        return type;
    }

    public boolean isStatic()
    {
        return isStatic;
    }

    public String getSignature()
    {
        return SootField.getSignature(declaringClass, name, type);
    }

    public SootField resolve()
    {
        return resolve(null);
    }

    private SootField checkStatic(SootField ret)
    {
        if((Options.v().wrong_staticness() == 1 || Options.v().wrong_staticness() == 4) && ret.isStatic() != isStatic() && !ret.isPhantom())
            throw new ResolutionFailedException((new StringBuilder()).append("Resolved ").append(this).append(" to ").append(ret).append(" which has wrong static-ness").toString());
        else
            return ret;
    }

    private SootField resolve(StringBuffer trace)
    {
        SootClass cl = declaringClass;
_L4:
        SootField clField;
        if(trace != null)
            trace.append((new StringBuilder()).append("Looking in ").append(cl).append(" which has fields ").append(cl.getFields()).append("\n").toString());
        clField = cl.getFieldUnsafe(name, type);
        if(clField != null)
            return checkStatic(clField);
        if(!Scene.v().allowsPhantomRefs() || !cl.isPhantom())
            break MISSING_BLOCK_LABEL_199;
        ArrayDeque queue = cl;
        JVM INSTR monitorenter ;
        clField = cl.getFieldUnsafe(name, type);
        if(clField != null)
            return checkStatic(clField);
        SootField existingField = cl.getFieldByNameUnsafe(name);
        if(existingField == null) goto _L2; else goto _L1
_L1:
        handleFieldTypeMismatch(clField);
        queue;
        JVM INSTR monitorexit ;
        return;
_L2:
        SootField f;
        f = Scene.v().makeSootField(name, type, isStatic() ? 8 : 0);
        f.setPhantom(true);
        cl.addField(f);
        f;
        queue;
        JVM INSTR monitorexit ;
        return;
        Exception exception;
        exception;
        throw exception;
        queue = new ArrayDeque();
        queue.addAll(cl.getInterfaces());
        do
        {
            SootClass iface = (SootClass)queue.poll();
            if(iface == null)
                break;
            if(trace != null)
                trace.append((new StringBuilder()).append("Looking in ").append(iface).append(" which has fields ").append(iface.getFields()).append("\n").toString());
            SootField ifaceField = iface.getFieldUnsafe(name, type);
            if(ifaceField != null)
                return checkStatic(ifaceField);
            queue.addAll(iface.getInterfaces());
        } while(true);
        if(!cl.hasSuperclass())
            break; /* Loop/switch isn't completed */
        cl = cl.getSuperclass();
        if(true) goto _L4; else goto _L3
_L3:
        SootField sf;
        if(!Options.v().allow_phantom_refs())
            break MISSING_BLOCK_LABEL_463;
        sf = Scene.v().makeSootField(name, type, isStatic ? 8 : 0);
        sf.setPhantom(true);
        queue = declaringClass;
        JVM INSTR monitorenter ;
        SootField clField = declaringClass.getFieldByNameUnsafe(name);
        if(clField == null) goto _L6; else goto _L5
_L5:
        if(clField.getType().equals(type))
            return checkStatic(clField);
        handleFieldTypeMismatch(clField);
        queue;
        JVM INSTR monitorexit ;
        return;
_L6:
        declaringClass.addField(sf);
        sf;
        queue;
        JVM INSTR monitorexit ;
        return;
        Exception exception1;
        exception1;
        throw exception1;
        if(trace == null)
        {
            FieldResolutionFailedException e = new FieldResolutionFailedException();
            if(Options.v().ignore_resolution_errors())
                logger.debug((new StringBuilder()).append("").append(e.getMessage()).toString());
            else
                throw e;
        }
        return null;
    }

    protected SootField handleFieldTypeMismatch(SootField clField)
    {
        switch(Options.v().field_type_mismatches())
        {
        case 1: // '\001'
            throw new ConflictingFieldRefException(clField, type);

        case 2: // '\002'
            return checkStatic(clField);

        case 3: // '\003'
            return null;
        }
        throw new RuntimeException(String.format("Unsupported option for handling field type mismatches: %d", new Object[] {
            Integer.valueOf(Options.v().field_type_mismatches())
        }));
    }

    public String toString()
    {
        return getSignature();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (declaringClass != null ? declaringClass.hashCode() : 0);
        result = 31 * result + (isStatic ? 1231 : '\u04D5');
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + (type != null ? type.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        AbstractSootFieldRef other = (AbstractSootFieldRef)obj;
        if(declaringClass == null)
        {
            if(other.declaringClass != null)
                return false;
        } else
        if(!declaringClass.equals(other.declaringClass))
            return false;
        if(isStatic != other.isStatic)
            return false;
        if(name == null)
        {
            if(other.name != null)
                return false;
        } else
        if(!name.equals(other.name))
            return false;
        if(type == null)
        {
            if(other.type != null)
                return false;
        } else
        if(!type.equals(other.type))
            return false;
        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/AbstractSootFieldRef);
    private final SootClass declaringClass;
    private final String name;
    private final Type type;
    private final boolean isStatic;





}
