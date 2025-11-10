// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationDirectoryItem.java

package org.jf.dexlib2.dexbacked.raw;

import org.jf.dexlib2.dexbacked.DexBackedDexFile;
import org.jf.dexlib2.dexbacked.DexBuffer;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, AnnotationSetItem, FieldIdItem, 
//            MethodIdItem, AnnotationSetRefList

public class AnnotationDirectoryItem
{

    public AnnotationDirectoryItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "annotation_directory_item";
            }

            public int getItemAlignment()
            {
                return 4;
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int classAnnotationsOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "class_annotations_off = %s", new Object[] {
                    AnnotationSetItem.getReferenceAnnotation(dexFile, classAnnotationsOffset)
                });
                int fieldsSize = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "fields_size = %d", new Object[] {
                    Integer.valueOf(fieldsSize)
                });
                int annotatedMethodsSize = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "annotated_methods_size = %d", new Object[] {
                    Integer.valueOf(annotatedMethodsSize)
                });
                int annotatedParameterSize = dexFile.getBuffer().readSmallUint(out.getCursor());
                out.annotate(4, "annotated_parameters_size = %d", new Object[] {
                    Integer.valueOf(annotatedParameterSize)
                });
                if(fieldsSize > 0)
                {
                    out.annotate(0, "field_annotations:", new Object[0]);
                    out.indent();
                    for(int i = 0; i < fieldsSize; i++)
                    {
                        out.annotate(0, "field_annotation[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        int fieldIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                        out.annotate(4, "%s", new Object[] {
                            FieldIdItem.getReferenceAnnotation(dexFile, fieldIndex)
                        });
                        int annotationOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                        out.annotate(4, "%s", new Object[] {
                            AnnotationSetItem.getReferenceAnnotation(dexFile, annotationOffset)
                        });
                        out.deindent();
                    }

                    out.deindent();
                }
                if(annotatedMethodsSize > 0)
                {
                    out.annotate(0, "method_annotations:", new Object[0]);
                    out.indent();
                    for(int i = 0; i < annotatedMethodsSize; i++)
                    {
                        out.annotate(0, "method_annotation[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        int methodIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                        out.annotate(4, "%s", new Object[] {
                            MethodIdItem.getReferenceAnnotation(dexFile, methodIndex)
                        });
                        int annotationOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                        out.annotate(4, "%s", new Object[] {
                            AnnotationSetItem.getReferenceAnnotation(dexFile, annotationOffset)
                        });
                        out.deindent();
                    }

                    out.deindent();
                }
                if(annotatedParameterSize > 0)
                {
                    out.annotate(0, "parameter_annotations:", new Object[0]);
                    out.indent();
                    for(int i = 0; i < annotatedParameterSize; i++)
                    {
                        out.annotate(0, "parameter_annotation[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        int methodIndex = dexFile.getBuffer().readSmallUint(out.getCursor());
                        out.annotate(4, "%s", new Object[] {
                            MethodIdItem.getReferenceAnnotation(dexFile, methodIndex)
                        });
                        int annotationOffset = dexFile.getBuffer().readSmallUint(out.getCursor());
                        out.annotate(4, "%s", new Object[] {
                            AnnotationSetRefList.getReferenceAnnotation(dexFile, annotationOffset)
                        });
                        out.deindent();
                    }

                    out.deindent();
                }
            }

        }
;
    }

    public static final int CLASS_ANNOTATIONS_OFFSET = 0;
    public static final int FIELD_SIZE_OFFSET = 4;
    public static final int ANNOTATED_METHOD_SIZE_OFFSET = 8;
    public static final int ANNOTATED_PARAMETERS_SIZE = 12;
}
