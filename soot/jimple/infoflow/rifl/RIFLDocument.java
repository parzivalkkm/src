// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RIFLDocument.java

package soot.jimple.infoflow.rifl;

import java.util.*;

public class RIFLDocument
{
    public class FlowPair
    {

        public DomainSpec getFirstDomain()
        {
            return firstDomain;
        }

        public DomainSpec getSecondDomain()
        {
            return secondDomain;
        }

        public int hashCode()
        {
            return 31 * firstDomain.hashCode() + 31 * secondDomain.hashCode();
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other == null || !(other instanceof FlowPair))
            {
                return false;
            } else
            {
                FlowPair otherPair = (FlowPair)other;
                return firstDomain.equals(otherPair.firstDomain) && secondDomain.equals(otherPair.secondDomain);
            }
        }

        private final DomainSpec firstDomain;
        private final DomainSpec secondDomain;
        final RIFLDocument this$0;

        public FlowPair(DomainSpec firstDomain, DomainSpec secondDomain)
        {
            this.this$0 = RIFLDocument.this;
            super();
            this.firstDomain = firstDomain;
            this.secondDomain = secondDomain;
        }
    }

    public class DomainAssignment
    {

        public Assignable getSourceOrSink()
        {
            return sourceOrSink;
        }

        public DomainSpec getDomain()
        {
            return domain;
        }

        public int hashCode()
        {
            return 31 * sourceOrSink.hashCode() + 31 * domain.hashCode();
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other == null || !(other instanceof DomainAssignment))
            {
                return false;
            } else
            {
                DomainAssignment otherPair = (DomainAssignment)other;
                return sourceOrSink.equals(otherPair.sourceOrSink) && domain.equals(otherPair.domain);
            }
        }

        private final Assignable sourceOrSink;
        private final DomainSpec domain;
        final RIFLDocument this$0;

        public DomainAssignment(Assignable sourceOrSink, DomainSpec domain)
        {
            this.this$0 = RIFLDocument.this;
            super();
            this.sourceOrSink = sourceOrSink;
            this.domain = domain;
        }
    }

    public class Category extends SourceSinkSpec
    {

        public String getName()
        {
            return name;
        }

        public List getElements()
        {
            return elements;
        }

        public int hashCode()
        {
            return 31 * name.hashCode();
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other == null || !(other instanceof Category))
            {
                return false;
            } else
            {
                Category otherSpec = (Category)other;
                return name.equals(otherSpec.name);
            }
        }

        private final String name;
        private final List elements = new ArrayList();
        final RIFLDocument this$0;

        public Category(String name)
        {
            this.this$0 = RIFLDocument.this;
            super(SourceSinkType.Category);
            this.name = name;
        }
    }

    public class DomainSpec
    {

        public String getName()
        {
            return name;
        }

        private final String name;
        final RIFLDocument this$0;

        public DomainSpec(String name)
        {
            this.this$0 = RIFLDocument.this;
            super();
            this.name = name;
        }
    }

    public class JavaFieldSpec extends JavaSourceSinkSpec
    {

        public String getFieldName()
        {
            return fieldName;
        }

        public int hashCode()
        {
            return 31 * fieldName.hashCode();
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other == null || !(other instanceof JavaFieldSpec))
            {
                return false;
            } else
            {
                JavaFieldSpec otherSpec = (JavaFieldSpec)other;
                return fieldName.equals(otherSpec.fieldName);
            }
        }

        private final String fieldName;
        final RIFLDocument this$0;

        public JavaFieldSpec(SourceSinkType type, String className, String fieldName)
        {
            this.this$0 = RIFLDocument.this;
            super(type, className);
            this.fieldName = fieldName;
        }
    }

    public class JavaReturnValueSpec extends JavaMethodSourceSinkSpec
    {

        final RIFLDocument this$0;

        public JavaReturnValueSpec(SourceSinkType type, String className, String halfSignature)
        {
            this.this$0 = RIFLDocument.this;
            super(type, className, halfSignature);
        }
    }

    public class JavaParameterSpec extends JavaMethodSourceSinkSpec
    {

        public int getParamIdx()
        {
            return paramIdx;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = super.hashCode();
            result = 31 * result + paramIdx;
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!super.equals(obj))
                return false;
            if(getClass() != obj.getClass())
                return false;
            JavaParameterSpec other = (JavaParameterSpec)obj;
            return paramIdx == other.paramIdx;
        }

        private final int paramIdx;
        final RIFLDocument this$0;

        public JavaParameterSpec(SourceSinkType type, String className, String halfSignature, int paramIdx)
        {
            this.this$0 = RIFLDocument.this;
            super(type, className, halfSignature);
            this.paramIdx = paramIdx;
        }
    }

    public abstract class JavaMethodSourceSinkSpec extends JavaSourceSinkSpec
    {

        public String getHalfSignature()
        {
            return halfSignature;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = super.hashCode();
            result = 31 * result + (halfSignature != null ? halfSignature.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!super.equals(obj))
                return false;
            if(getClass() != obj.getClass())
                return false;
            JavaMethodSourceSinkSpec other = (JavaMethodSourceSinkSpec)obj;
            if(halfSignature == null)
            {
                if(other.halfSignature != null)
                    return false;
            } else
            if(!halfSignature.equals(other.halfSignature))
                return false;
            return true;
        }

        private final String halfSignature;
        final RIFLDocument this$0;

        public JavaMethodSourceSinkSpec(SourceSinkType type, String className, String halfSignature)
        {
            this.this$0 = RIFLDocument.this;
            super(type, className);
            this.halfSignature = halfSignature;
        }
    }

    public abstract class JavaSourceSinkSpec extends SourceSinkSpec
    {

        public String getClassName()
        {
            return className;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = super.hashCode();
            result = 31 * result + (className != null ? className.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!super.equals(obj))
                return false;
            if(getClass() != obj.getClass())
                return false;
            JavaSourceSinkSpec other = (JavaSourceSinkSpec)obj;
            if(className == null)
            {
                if(other.className != null)
                    return false;
            } else
            if(!className.equals(other.className))
                return false;
            return true;
        }

        private final String className;
        final RIFLDocument this$0;

        public JavaSourceSinkSpec(SourceSinkType type, String className)
        {
            this.this$0 = RIFLDocument.this;
            super(type);
            this.className = className;
        }
    }

    public abstract class SourceSinkSpec
    {

        public SourceSinkType getType()
        {
            return type;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (type != null ? type.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            SourceSinkSpec other = (SourceSinkSpec)obj;
            return type == other.type;
        }

        protected final SourceSinkType type;
        final RIFLDocument this$0;

        public SourceSinkSpec(SourceSinkType type)
        {
            this.this$0 = RIFLDocument.this;
            super();
            this.type = type;
        }
    }

    public static final class SourceSinkType extends Enum
    {

        public static SourceSinkType[] values()
        {
            return (SourceSinkType[])$VALUES.clone();
        }

        public static SourceSinkType valueOf(String name)
        {
            return (SourceSinkType)Enum.valueOf(soot/jimple/infoflow/rifl/RIFLDocument$SourceSinkType, name);
        }

        public static final SourceSinkType Category;
        public static final SourceSinkType Source;
        public static final SourceSinkType Sink;
        private static final SourceSinkType $VALUES[];

        static 
        {
            Category = new SourceSinkType("Category", 0);
            Source = new SourceSinkType("Source", 1);
            Sink = new SourceSinkType("Sink", 2);
            $VALUES = (new SourceSinkType[] {
                Category, Source, Sink
            });
        }

        private SourceSinkType(String s, int i)
        {
            super(s, i);
        }
    }

    public class InterfaceSpec
    {

        public List getSourcesSinks()
        {
            return sourcesSinks;
        }

        public Assignable getElementByHandle(String handle)
        {
            for(Iterator iterator = sourcesSinks.iterator(); iterator.hasNext();)
            {
                Assignable assign = (Assignable)iterator.next();
                if(assign.getHandle().equals(handle))
                    return assign;
            }

            return null;
        }

        public int hashCode()
        {
            return 31 * sourcesSinks.hashCode();
        }

        public boolean equals(Object other)
        {
            if(this == other)
                return true;
            if(other == null || !(other instanceof InterfaceSpec))
            {
                return false;
            } else
            {
                InterfaceSpec otherIO = (InterfaceSpec)other;
                return sourcesSinks.equals(otherIO.sourcesSinks);
            }
        }

        private final List sourcesSinks = new ArrayList();
        final RIFLDocument this$0;

        public InterfaceSpec()
        {
            this.this$0 = RIFLDocument.this;
            super();
        }
    }

    public class Assignable
    {

        public String getHandle()
        {
            return handle;
        }

        public SourceSinkSpec getElement()
        {
            return element;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (handle != null ? handle.hashCode() : 0);
            result = 31 * result + (element != null ? element.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            Assignable other = (Assignable)obj;
            if(handle == null)
            {
                if(other.handle != null)
                    return false;
            } else
            if(!handle.equals(other.handle))
                return false;
            if(element == null)
            {
                if(other.element != null)
                    return false;
            } else
            if(!element.equals(other.element))
                return false;
            return true;
        }

        private final String handle;
        private final SourceSinkSpec element;
        final RIFLDocument this$0;

        public Assignable(String handle, SourceSinkSpec element)
        {
            this.this$0 = RIFLDocument.this;
            super();
            this.handle = handle;
            this.element = element;
        }
    }


    public RIFLDocument()
    {
        interfaceSpec = new InterfaceSpec();
        domains = new ArrayList();
        domainAssignment = new ArrayList();
        flowPolicy = new ArrayList();
    }

    public InterfaceSpec getInterfaceSpec()
    {
        return interfaceSpec;
    }

    public List getDomains()
    {
        return domains;
    }

    public DomainSpec getDomainByName(String domainName)
    {
        for(Iterator iterator = domains.iterator(); iterator.hasNext();)
        {
            DomainSpec ds = (DomainSpec)iterator.next();
            if(ds.getName().equals(domainName))
                return ds;
        }

        return null;
    }

    public List getDomainAssignment()
    {
        return domainAssignment;
    }

    public List getFlowPolicy()
    {
        return flowPolicy;
    }

    public static String getRIFLSpecVersion()
    {
        return "1.0";
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (interfaceSpec != null ? interfaceSpec.hashCode() : 0);
        result = 31 * result + (domainAssignment != null ? domainAssignment.hashCode() : 0);
        result = 31 * result + (domains != null ? domains.hashCode() : 0);
        result = 31 * result + (flowPolicy != null ? flowPolicy.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || !(obj instanceof RIFLDocument))
        {
            return false;
        } else
        {
            RIFLDocument other = (RIFLDocument)obj;
            return interfaceSpec.equals(other.interfaceSpec) && domainAssignment.equals(other.domainAssignment) && domains.equals(other.domains) && flowPolicy.equals(other.flowPolicy);
        }
    }

    private InterfaceSpec interfaceSpec;
    private List domains;
    private List domainAssignment;
    private List flowPolicy;
}
