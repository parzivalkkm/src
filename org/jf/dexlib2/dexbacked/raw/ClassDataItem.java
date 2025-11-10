// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassDataItem.java

package org.jf.dexlib2.dexbacked.raw;

import com.google.common.base.Joiner;
import org.jf.dexlib2.AccessFlags;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator, ItemType, FieldIdItem, 
//            MethodIdItem

public class ClassDataItem
{

    public ClassDataItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public void annotateSection(AnnotatedBytes out)
            {
                codeItemAnnotator = annotator.getAnnotator(8193);
                super.annotateSection(out);
            }

            public String getItemName()
            {
                return "class_data_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                DexReader reader = dexFile.getBuffer().readerAt(out.getCursor());
                int staticFieldsSize = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "static_fields_size = %d", new Object[] {
                    Integer.valueOf(staticFieldsSize)
                });
                int instanceFieldsSize = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "instance_fields_size = %d", new Object[] {
                    Integer.valueOf(instanceFieldsSize)
                });
                int directMethodsSize = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "direct_methods_size = %d", new Object[] {
                    Integer.valueOf(directMethodsSize)
                });
                int virtualMethodsSize = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "virtual_methods_size = %d", new Object[] {
                    Integer.valueOf(virtualMethodsSize)
                });
                int previousIndex = 0;
                if(staticFieldsSize > 0)
                {
                    out.annotate(0, "static_fields:", new Object[0]);
                    out.indent();
                    for(int i = 0; i < staticFieldsSize; i++)
                    {
                        out.annotate(0, "static_field[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        previousIndex = annotateEncodedField(out, dexFile, reader, previousIndex);
                        out.deindent();
                    }

                    out.deindent();
                }
                if(instanceFieldsSize > 0)
                {
                    out.annotate(0, "instance_fields:", new Object[0]);
                    out.indent();
                    previousIndex = 0;
                    for(int i = 0; i < instanceFieldsSize; i++)
                    {
                        out.annotate(0, "instance_field[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        previousIndex = annotateEncodedField(out, dexFile, reader, previousIndex);
                        out.deindent();
                    }

                    out.deindent();
                }
                if(directMethodsSize > 0)
                {
                    out.annotate(0, "direct_methods:", new Object[0]);
                    out.indent();
                    previousIndex = 0;
                    for(int i = 0; i < directMethodsSize; i++)
                    {
                        out.annotate(0, "direct_method[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        previousIndex = annotateEncodedMethod(out, dexFile, reader, previousIndex);
                        out.deindent();
                    }

                    out.deindent();
                }
                if(virtualMethodsSize > 0)
                {
                    out.annotate(0, "virtual_methods:", new Object[0]);
                    out.indent();
                    previousIndex = 0;
                    for(int i = 0; i < virtualMethodsSize; i++)
                    {
                        out.annotate(0, "virtual_method[%d]", new Object[] {
                            Integer.valueOf(i)
                        });
                        out.indent();
                        previousIndex = annotateEncodedMethod(out, dexFile, reader, previousIndex);
                        out.deindent();
                    }

                    out.deindent();
                }
            }

            private int annotateEncodedField(AnnotatedBytes out, DexBackedDexFile dexFile, DexReader reader, int previousIndex)
            {
                int indexDelta = reader.readLargeUleb128();
                int fieldIndex = previousIndex + indexDelta;
                out.annotateTo(reader.getOffset(), "field_idx_diff = %d: %s", new Object[] {
                    Integer.valueOf(indexDelta), FieldIdItem.getReferenceAnnotation(dexFile, fieldIndex)
                });
                int accessFlags = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "access_flags = 0x%x: %s", new Object[] {
                    Integer.valueOf(accessFlags), Joiner.on('|').join(AccessFlags.getAccessFlagsForField(accessFlags))
                });
                return fieldIndex;
            }

            private int annotateEncodedMethod(AnnotatedBytes out, DexBackedDexFile dexFile, DexReader reader, int previousIndex)
            {
                int indexDelta = reader.readLargeUleb128();
                int methodIndex = previousIndex + indexDelta;
                out.annotateTo(reader.getOffset(), "method_idx_diff = %d: %s", new Object[] {
                    Integer.valueOf(indexDelta), MethodIdItem.getReferenceAnnotation(dexFile, methodIndex)
                });
                int accessFlags = reader.readSmallUleb128();
                out.annotateTo(reader.getOffset(), "access_flags = 0x%x: %s", new Object[] {
                    Integer.valueOf(accessFlags), Joiner.on('|').join(AccessFlags.getAccessFlagsForMethod(accessFlags))
                });
                int codeOffset = reader.readSmallUleb128();
                if(codeOffset == 0)
                {
                    out.annotateTo(reader.getOffset(), "code_off = code_item[NO_OFFSET]", new Object[0]);
                } else
                {
                    out.annotateTo(reader.getOffset(), "code_off = code_item[0x%x]", new Object[] {
                        Integer.valueOf(codeOffset)
                    });
                    addCodeItemIdentity(codeOffset, MethodIdItem.asString(dexFile, methodIndex));
                }
                return methodIndex;
            }

            private void addCodeItemIdentity(int codeItemOffset, String methodString)
            {
                if(codeItemAnnotator != null)
                    codeItemAnnotator.setItemIdentity(codeItemOffset, methodString);
            }

            private SectionAnnotator codeItemAnnotator;

            
            {
                codeItemAnnotator = null;
            }
        }
;
    }
}
