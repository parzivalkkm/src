// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelWriter.java

package org.jfree.xml.generator;

import java.io.IOException;
import java.io.Writer;
import org.jfree.xml.generator.model.ClassDescription;
import org.jfree.xml.generator.model.Comments;
import org.jfree.xml.generator.model.DescriptionModel;
import org.jfree.xml.generator.model.IgnoredPropertyInfo;
import org.jfree.xml.generator.model.ManualMappingInfo;
import org.jfree.xml.generator.model.MappingModel;
import org.jfree.xml.generator.model.MultiplexMappingInfo;
import org.jfree.xml.generator.model.PropertyInfo;
import org.jfree.xml.generator.model.PropertyType;
import org.jfree.xml.generator.model.TypeInfo;
import org.jfree.xml.writer.*;

public class ModelWriter
{

    public static SafeTagList getSafeTags()
    {
        if(safeTags == null)
        {
            safeTags = new SafeTagList();
            safeTags.add("objects");
            safeTags.add("object");
            safeTags.add("constructor");
            safeTags.add("element-property");
            safeTags.add("lookup");
            safeTags.add("attribute-property");
            safeTags.add("parameter");
            safeTags.add("include");
            safeTags.add("ignore");
            safeTags.add("manual");
            safeTags.add("mapping");
            safeTags.add("type");
        }
        return safeTags;
    }

    public ModelWriter()
    {
        writerSupport = new XMLWriterSupport(getSafeTags(), 0);
    }

    public DescriptionModel getModel()
    {
        return model;
    }

    public void setModel(DescriptionModel model)
    {
        this.model = model;
    }

    public static void writeXMLHeader(Writer writer)
        throws IOException
    {
        writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        writer.write(XMLWriterSupport.getLineSeparator());
    }

    protected void writeStandardComment(Writer writer, Comments comments)
        throws IOException
    {
        if(comments == null || comments.getOpenTagComment() == null)
        {
            writer.write("<!-- CVSTag: $Id: ModelWriter.java,v 1.3 2005/10/18 13:32:20 mungady Exp $ " + comments + " -->");
            writer.write(XMLWriterSupport.getLineSeparator());
        } else
        {
            writeComment(writer, comments.getOpenTagComment());
        }
    }

    protected void writeComment(Writer writer, String comments[])
        throws IOException
    {
        if(comments == null)
            return;
        for(int i = 0; i < comments.length; i++)
        {
            writerSupport.indent(writer, 3);
            writer.write("<!--");
            writer.write(comments[i]);
            writer.write("-->");
            writer.write(XMLWriterSupport.getLineSeparator());
        }

    }

    protected void writeOpenComment(Writer writer, Comments comments)
        throws IOException
    {
        if(comments == null)
            return;
        if(comments.getOpenTagComment() == null)
        {
            return;
        } else
        {
            writeComment(writer, comments.getOpenTagComment());
            return;
        }
    }

    protected void writeCloseComment(Writer writer, Comments comments)
        throws IOException
    {
        if(comments == null)
            return;
        if(comments.getCloseTagComment() == null)
        {
            return;
        } else
        {
            writeComment(writer, comments.getCloseTagComment());
            return;
        }
    }

    protected void writeTag(Writer writer, String tagName, AttributeList attributes, Comments comments)
        throws IOException
    {
        if(comments == null)
        {
            writerSupport.writeTag(writer, tagName, attributes, true);
        } else
        {
            writeOpenComment(writer, comments);
            if(comments.getCloseTagComment() != null)
            {
                writerSupport.writeTag(writer, tagName, attributes, false);
                writeCloseComment(writer, comments);
                writerSupport.writeCloseTag(writer, tagName);
            } else
            {
                writerSupport.writeTag(writer, tagName, attributes, true);
            }
        }
    }

    protected void writeTag(Writer writer, String tagName, String attribute, String value, Comments comments)
        throws IOException
    {
        if(comments == null)
        {
            writerSupport.writeTag(writer, tagName, attribute, value, true);
        } else
        {
            writeOpenComment(writer, comments);
            if(comments.getCloseTagComment() != null)
            {
                writerSupport.writeTag(writer, tagName, attribute, value, false);
                writeCloseComment(writer, comments);
                writerSupport.writeCloseTag(writer, tagName);
            } else
            {
                writerSupport.writeTag(writer, tagName, attribute, value, true);
            }
        }
    }

    public void write(Writer writer)
        throws IOException
    {
        writeStandardComment(writer, model.getModelComments());
        writerSupport.writeTag(writer, "objects");
        String sources[] = model.getSources();
        for(int i = 0; i < sources.length; i++)
        {
            Comments comments = model.getIncludeComment(sources[i]);
            writeTag(writer, "include", "src", sources[i], comments);
        }

        for(int i = 0; i < model.size(); i++)
        {
            ClassDescription cd = model.get(i);
            writeClassDescription(writer, cd);
        }

        ManualMappingInfo mappings[] = getModel().getMappingModel().getManualMapping();
        for(int i = 0; i < mappings.length; i++)
        {
            ManualMappingInfo mi = mappings[i];
            writeManualMapping(writer, mi);
        }

        MultiplexMappingInfo mmappings[] = getModel().getMappingModel().getMultiplexMapping();
        for(int i = 0; i < mmappings.length; i++)
        {
            MultiplexMappingInfo mi = mmappings[i];
            writeMultiplexMapping(writer, mi);
        }

        writeCloseComment(writer, model.getModelComments());
        writerSupport.writeCloseTag(writer, "objects");
    }

    protected void writeManualMapping(Writer writer, ManualMappingInfo mi)
        throws IOException
    {
        AttributeList al = new AttributeList();
        al.setAttribute("class", mi.getBaseClass().getName());
        al.setAttribute("read-handler", mi.getReadHandler().getName());
        al.setAttribute("write-handler", mi.getWriteHandler().getName());
        writeTag(writer, "manual", al, mi.getComments());
    }

    protected void writeMultiplexMapping(Writer writer, MultiplexMappingInfo mi)
        throws IOException
    {
        TypeInfo tis[] = mi.getChildClasses();
        AttributeList al = new AttributeList();
        al.setAttribute("base-class", mi.getBaseClass().getName());
        al.setAttribute("type-attribute", mi.getTypeAttribute());
        getWriterSupport().writeTag(writer, "mapping", al, false);
        for(int j = 0; j < tis.length; j++)
        {
            AttributeList tiAttr = new AttributeList();
            tiAttr.setAttribute("name", tis[j].getName());
            tiAttr.setAttribute("class", tis[j].getType().getName());
            writeTag(writer, "type", tiAttr, tis[j].getComments());
        }

        getWriterSupport().writeCloseTag(writer, "mapping");
    }

    protected void writeClassDescription(Writer writer, ClassDescription cd)
        throws IOException
    {
        if(cd.isUndefined())
            return;
        AttributeList al = new AttributeList();
        al.setAttribute("class", cd.getName());
        if(cd.getRegisterKey() != null)
            al.setAttribute("register-name", cd.getRegisterKey());
        if(cd.isPreserve())
            al.setAttribute("ignore", "true");
        writerSupport.writeTag(writer, "object", al, false);
        TypeInfo constructorInfo[] = cd.getConstructorDescription();
        if(constructorInfo != null && constructorInfo.length != 0)
        {
            writerSupport.writeTag(writer, "constructor");
            for(int i = 0; i < constructorInfo.length; i++)
            {
                AttributeList constructorList = new AttributeList();
                constructorList.setAttribute("class", constructorInfo[i].getType().getName());
                constructorList.setAttribute("property", constructorInfo[i].getName());
                writeTag(writer, "parameter", constructorList, constructorInfo[i].getComments());
            }

            writerSupport.writeCloseTag(writer, "constructor");
        }
        PropertyInfo properties[] = cd.getProperties();
        for(int i = 0; i < properties.length; i++)
            writePropertyInfo(writer, properties[i]);

        writerSupport.writeCloseTag(writer, "object");
    }

    private void writePropertyInfo(Writer writer, PropertyInfo ipi)
        throws IOException
    {
        AttributeList props = new AttributeList();
        props.setAttribute("name", ipi.getName());
        if(ipi instanceof IgnoredPropertyInfo)
        {
            writeTag(writer, "ignore", props, ipi.getComments());
            return;
        }
        if(ipi.getPropertyType().equals(PropertyType.ATTRIBUTE))
        {
            props.setAttribute("attribute", ipi.getXmlName());
            props.setAttribute("handler", ipi.getXmlHandler());
            writeTag(writer, "attribute-property", props, ipi.getComments());
        } else
        if(ipi.getPropertyType().equals(PropertyType.ELEMENT))
        {
            if(ipi.getComments() == null || ipi.getComments().getOpenTagComment() == null)
            {
                writerSupport.indent(writer, 3);
                writer.write("<!-- property type is " + ipi.getType() + " -->");
                writer.write(System.getProperty("line.separator", "\n"));
            }
            props.setAttribute("element", ipi.getXmlName());
            writeTag(writer, "element-property", props, ipi.getComments());
        } else
        {
            props.setAttribute("lookup", ipi.getXmlName());
            writeTag(writer, "lookup", props, ipi.getComments());
        }
    }

    public XMLWriterSupport getWriterSupport()
    {
        return writerSupport;
    }

    private static SafeTagList safeTags;
    private XMLWriterSupport writerSupport;
    private DescriptionModel model;
}
