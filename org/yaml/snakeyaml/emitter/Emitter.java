// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Emitter.java

package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import java.io.Writer;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.comments.*;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.*;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.scanner.Constant;
import org.yaml.snakeyaml.util.ArrayStack;

// Referenced classes of package org.yaml.snakeyaml.emitter:
//            EmitterException, EmitterState, ScalarAnalysis, Emitable

public final class Emitter
    implements Emitable
{
    private class ExpectBlockMappingValue
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            writeIndent();
            writeIndicator(":", true, false, true);
            event = inlineCommentsCollector.collectEventsAndPoll(event);
            writeInlineComments();
            event = blockCommentsCollector.collectEventsAndPoll(event);
            writeBlockComment();
            states.push(new ExpectBlockMappingKey(false));
            expectNode(false, true, false);
            inlineCommentsCollector.collectEvents(event);
            writeInlineComments();
        }

        final Emitter this$0;

        private ExpectBlockMappingValue()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectBlockMappingSimpleValue
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            writeIndicator(":", false, false, false);
            event = inlineCommentsCollector.collectEventsAndPoll(event);
            if(!isFoldedOrLiteral(event) && writeInlineComments())
            {
                increaseIndent(true, false);
                writeIndent();
                indent = (Integer)indents.pop();
            }
            event = blockCommentsCollector.collectEventsAndPoll(event);
            if(!blockCommentsCollector.isEmpty())
            {
                increaseIndent(true, false);
                writeBlockComment();
                writeIndent();
                indent = (Integer)indents.pop();
            }
            states.push(new ExpectBlockMappingKey(false));
            expectNode(false, true, false);
            inlineCommentsCollector.collectEvents();
            writeInlineComments();
        }

        final Emitter this$0;

        private ExpectBlockMappingSimpleValue()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectBlockMappingKey
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            event = blockCommentsCollector.collectEventsAndPoll(event);
            writeBlockComment();
            if(!first && (event instanceof MappingEndEvent))
            {
                indent = (Integer)indents.pop();
                state = (EmitterState)states.pop();
            } else
            {
                writeIndent();
                if(checkSimpleKey())
                {
                    states.push(new ExpectBlockMappingSimpleValue());
                    expectNode(false, true, true);
                } else
                {
                    writeIndicator("?", true, false, true);
                    states.push(new ExpectBlockMappingValue());
                    expectNode(false, true, false);
                }
            }
        }

        private final boolean first;
        final Emitter this$0;

        public ExpectBlockMappingKey(boolean first)
        {
            this$0 = Emitter.this;
            super();
            this.first = first;
        }
    }

    private class ExpectFirstBlockMappingKey
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            (new ExpectBlockMappingKey(true)).expect();
        }

        final Emitter this$0;

        private ExpectFirstBlockMappingKey()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectBlockSequenceItem
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(!first && (event instanceof SequenceEndEvent))
            {
                indent = (Integer)indents.pop();
                state = (EmitterState)states.pop();
            } else
            if(event instanceof CommentEvent)
            {
                blockCommentsCollector.collectEvents(event);
            } else
            {
                writeIndent();
                if(!indentWithIndicator || first)
                    writeWhitespace(indicatorIndent);
                writeIndicator("-", true, false, true);
                if(indentWithIndicator && first)
                    indent = Integer.valueOf(indent.intValue() + indicatorIndent);
                if(!blockCommentsCollector.isEmpty())
                {
                    increaseIndent(false, false);
                    writeBlockComment();
                    if(event instanceof ScalarEvent)
                    {
                        analysis = analyzeScalar(((ScalarEvent)event).getValue());
                        if(!analysis.isEmpty())
                            writeIndent();
                    }
                    indent = (Integer)indents.pop();
                }
                states.push(new ExpectBlockSequenceItem(false));
                expectNode(false, false, false);
                inlineCommentsCollector.collectEvents();
                writeInlineComments();
            }
        }

        private final boolean first;
        final Emitter this$0;

        public ExpectBlockSequenceItem(boolean first)
        {
            this$0 = Emitter.this;
            super();
            this.first = first;
        }
    }

    private class ExpectFirstBlockSequenceItem
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            (new ExpectBlockSequenceItem(true)).expect();
        }

        final Emitter this$0;

        private ExpectFirstBlockSequenceItem()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectFlowMappingValue
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(canonical.booleanValue() || column > bestWidth || prettyFlow.booleanValue())
                writeIndent();
            writeIndicator(":", true, false, false);
            event = inlineCommentsCollector.collectEventsAndPoll(event);
            writeInlineComments();
            states.push(new ExpectFlowMappingKey());
            expectNode(false, true, false);
            inlineCommentsCollector.collectEvents(event);
            writeInlineComments();
        }

        final Emitter this$0;

        private ExpectFlowMappingValue()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectFlowMappingSimpleValue
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            writeIndicator(":", false, false, false);
            event = inlineCommentsCollector.collectEventsAndPoll(event);
            writeInlineComments();
            states.push(new ExpectFlowMappingKey());
            expectNode(false, true, false);
            inlineCommentsCollector.collectEvents(event);
            writeInlineComments();
        }

        final Emitter this$0;

        private ExpectFlowMappingSimpleValue()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectFlowMappingKey
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(event instanceof MappingEndEvent)
            {
                indent = (Integer)indents.pop();
                flowLevel--;
                if(canonical.booleanValue())
                {
                    writeIndicator(",", false, false, false);
                    writeIndent();
                }
                if(prettyFlow.booleanValue())
                    writeIndent();
                writeIndicator("}", false, false, false);
                inlineCommentsCollector.collectEvents();
                writeInlineComments();
                state = (EmitterState)states.pop();
            } else
            {
                writeIndicator(",", false, false, false);
                event = blockCommentsCollector.collectEventsAndPoll(event);
                writeBlockComment();
                if(canonical.booleanValue() || column > bestWidth && splitLines || prettyFlow.booleanValue())
                    writeIndent();
                if(!canonical.booleanValue() && checkSimpleKey())
                {
                    states.push(new ExpectFlowMappingSimpleValue());
                    expectNode(false, true, true);
                } else
                {
                    writeIndicator("?", true, false, false);
                    states.push(new ExpectFlowMappingValue());
                    expectNode(false, true, false);
                }
            }
        }

        final Emitter this$0;

        private ExpectFlowMappingKey()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectFirstFlowMappingKey
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            event = blockCommentsCollector.collectEventsAndPoll(event);
            writeBlockComment();
            if(event instanceof MappingEndEvent)
            {
                indent = (Integer)indents.pop();
                flowLevel--;
                writeIndicator("}", false, false, false);
                inlineCommentsCollector.collectEvents();
                writeInlineComments();
                state = (EmitterState)states.pop();
            } else
            {
                if(canonical.booleanValue() || column > bestWidth && splitLines || prettyFlow.booleanValue())
                    writeIndent();
                if(!canonical.booleanValue() && checkSimpleKey())
                {
                    states.push(new ExpectFlowMappingSimpleValue());
                    expectNode(false, true, true);
                } else
                {
                    writeIndicator("?", true, false, false);
                    states.push(new ExpectFlowMappingValue());
                    expectNode(false, true, false);
                }
            }
        }

        final Emitter this$0;

        private ExpectFirstFlowMappingKey()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectFlowSequenceItem
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(event instanceof SequenceEndEvent)
            {
                indent = (Integer)indents.pop();
                flowLevel--;
                if(canonical.booleanValue())
                {
                    writeIndicator(",", false, false, false);
                    writeIndent();
                } else
                if(prettyFlow.booleanValue())
                    writeIndent();
                writeIndicator("]", false, false, false);
                inlineCommentsCollector.collectEvents();
                writeInlineComments();
                if(prettyFlow.booleanValue())
                    writeIndent();
                state = (EmitterState)states.pop();
            } else
            if(event instanceof CommentEvent)
            {
                event = blockCommentsCollector.collectEvents(event);
            } else
            {
                writeIndicator(",", false, false, false);
                writeBlockComment();
                if(canonical.booleanValue() || column > bestWidth && splitLines || prettyFlow.booleanValue())
                    writeIndent();
                states.push(new ExpectFlowSequenceItem());
                expectNode(false, false, false);
                event = inlineCommentsCollector.collectEvents(event);
                writeInlineComments();
            }
        }

        final Emitter this$0;

        private ExpectFlowSequenceItem()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectFirstFlowSequenceItem
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(event instanceof SequenceEndEvent)
            {
                indent = (Integer)indents.pop();
                flowLevel--;
                writeIndicator("]", false, false, false);
                inlineCommentsCollector.collectEvents();
                writeInlineComments();
                state = (EmitterState)states.pop();
            } else
            if(event instanceof CommentEvent)
            {
                blockCommentsCollector.collectEvents(event);
                writeBlockComment();
            } else
            {
                if(canonical.booleanValue() || column > bestWidth && splitLines || prettyFlow.booleanValue())
                    writeIndent();
                states.push(new ExpectFlowSequenceItem());
                expectNode(false, false, false);
                event = inlineCommentsCollector.collectEvents(event);
                writeInlineComments();
            }
        }

        final Emitter this$0;

        private ExpectFirstFlowSequenceItem()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectDocumentRoot
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            event = blockCommentsCollector.collectEventsAndPoll(event);
            if(!blockCommentsCollector.isEmpty())
            {
                writeBlockComment();
                if(event instanceof DocumentEndEvent)
                {
                    (new ExpectDocumentEnd()).expect();
                    return;
                }
            }
            states.push(new ExpectDocumentEnd());
            expectNode(true, false, false);
        }

        final Emitter this$0;

        private ExpectDocumentRoot()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectDocumentEnd
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            event = blockCommentsCollector.collectEventsAndPoll(event);
            writeBlockComment();
            if(event instanceof DocumentEndEvent)
            {
                writeIndent();
                if(((DocumentEndEvent)event).getExplicit())
                {
                    writeIndicator("...", true, false, false);
                    writeIndent();
                }
                flushStream();
                state = new ExpectDocumentStart(false);
            } else
            {
                throw new EmitterException((new StringBuilder()).append("expected DocumentEndEvent, but got ").append(event).toString());
            }
        }

        final Emitter this$0;

        private ExpectDocumentEnd()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectDocumentStart
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(event instanceof DocumentStartEvent)
            {
                DocumentStartEvent ev = (DocumentStartEvent)event;
                if((ev.getVersion() != null || ev.getTags() != null) && openEnded)
                {
                    writeIndicator("...", true, false, false);
                    writeIndent();
                }
                if(ev.getVersion() != null)
                {
                    String versionText = prepareVersion(ev.getVersion());
                    writeVersionDirective(versionText);
                }
                tagPrefixes = new LinkedHashMap(Emitter.DEFAULT_TAG_PREFIXES);
                if(ev.getTags() != null)
                {
                    Set handles = new TreeSet(ev.getTags().keySet());
                    String handleText;
                    String prefixText;
                    for(Iterator iterator = handles.iterator(); iterator.hasNext(); writeTagDirective(handleText, prefixText))
                    {
                        String handle = (String)iterator.next();
                        String prefix = (String)ev.getTags().get(handle);
                        tagPrefixes.put(prefix, handle);
                        handleText = prepareTagHandle(handle);
                        prefixText = prepareTagPrefix(prefix);
                    }

                }
                boolean implicit = first && !ev.getExplicit() && !canonical.booleanValue() && ev.getVersion() == null && (ev.getTags() == null || ev.getTags().isEmpty()) && !checkEmptyDocument();
                if(!implicit)
                {
                    writeIndent();
                    writeIndicator("---", true, false, false);
                    if(canonical.booleanValue())
                        writeIndent();
                }
                state = new ExpectDocumentRoot();
            } else
            if(event instanceof StreamEndEvent)
            {
                writeStreamEnd();
                state = new ExpectNothing();
            } else
            if(event instanceof CommentEvent)
            {
                blockCommentsCollector.collectEvents(event);
                writeBlockComment();
            } else
            {
                throw new EmitterException((new StringBuilder()).append("expected DocumentStartEvent, but got ").append(event).toString());
            }
        }

        private final boolean first;
        final Emitter this$0;

        public ExpectDocumentStart(boolean first)
        {
            this$0 = Emitter.this;
            super();
            this.first = first;
        }
    }

    private class ExpectFirstDocumentStart
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            (new ExpectDocumentStart(true)).expect();
        }

        final Emitter this$0;

        private ExpectFirstDocumentStart()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectNothing
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            throw new EmitterException((new StringBuilder()).append("expecting nothing, but got ").append(event).toString());
        }

        final Emitter this$0;

        private ExpectNothing()
        {
            this$0 = Emitter.this;
            super();
        }

    }

    private class ExpectStreamStart
        implements EmitterState
    {

        public void expect()
            throws IOException
        {
            if(event instanceof StreamStartEvent)
            {
                writeStreamStart();
                state = new ExpectFirstDocumentStart();
            } else
            {
                throw new EmitterException((new StringBuilder()).append("expected StreamStartEvent, but got ").append(event).toString());
            }
        }

        final Emitter this$0;

        private ExpectStreamStart()
        {
            this$0 = Emitter.this;
            super();
        }

    }


    public Emitter(Writer stream, DumperOptions opts)
    {
        if(stream == null)
            throw new NullPointerException("Writer must be provided.");
        if(opts == null)
            throw new NullPointerException("DumperOptions must be provided.");
        this.stream = stream;
        state = new ExpectStreamStart();
        event = null;
        indent = null;
        flowLevel = 0;
        mappingContext = false;
        simpleKeyContext = false;
        column = 0;
        whitespace = true;
        indention = true;
        openEnded = false;
        canonical = Boolean.valueOf(opts.isCanonical());
        prettyFlow = Boolean.valueOf(opts.isPrettyFlow());
        allowUnicode = opts.isAllowUnicode();
        bestIndent = 2;
        if(opts.getIndent() > 1 && opts.getIndent() < 10)
            bestIndent = opts.getIndent();
        indicatorIndent = opts.getIndicatorIndent();
        indentWithIndicator = opts.getIndentWithIndicator();
        bestWidth = 80;
        if(opts.getWidth() > bestIndent * 2)
            bestWidth = opts.getWidth();
        bestLineBreak = opts.getLineBreak().getString().toCharArray();
        splitLines = opts.getSplitLines();
        maxSimpleKeyLength = opts.getMaxSimpleKeyLength();
        emitComments = opts.isProcessComments();
        tagPrefixes = new LinkedHashMap();
        preparedAnchor = null;
        preparedTag = null;
        analysis = null;
        style = null;
        blockCommentsCollector = new CommentEventsCollector(events, new CommentType[] {
            CommentType.BLANK_LINE, CommentType.BLOCK
        });
        inlineCommentsCollector = new CommentEventsCollector(events, new CommentType[] {
            CommentType.IN_LINE
        });
    }

    public void emit(Event event)
        throws IOException
    {
        events.add(event);
        while(!needMoreEvents()) 
        {
            this.event = (Event)events.poll();
            state.expect();
            this.event = null;
        }
    }

    private boolean needMoreEvents()
    {
        if(events.isEmpty())
            return true;
        Iterator iter = events.iterator();
        Event event;
        for(event = (Event)iter.next(); event instanceof CommentEvent; event = (Event)iter.next())
            if(!iter.hasNext())
                return true;

        if(event instanceof DocumentStartEvent)
            return needEvents(iter, 1);
        if(event instanceof SequenceStartEvent)
            return needEvents(iter, 2);
        if(event instanceof MappingStartEvent)
            return needEvents(iter, 3);
        if(event instanceof StreamStartEvent)
            return needEvents(iter, 2);
        if(event instanceof StreamEndEvent)
            return false;
        if(emitComments)
            return needEvents(iter, 1);
        else
            return false;
    }

    private boolean needEvents(Iterator iter, int count)
    {
        int level = 0;
        int actualCount = 0;
        while(iter.hasNext()) 
        {
            Event event = (Event)iter.next();
            if(!(event instanceof CommentEvent))
            {
                actualCount++;
                if((event instanceof DocumentStartEvent) || (event instanceof CollectionStartEvent))
                    level++;
                else
                if((event instanceof DocumentEndEvent) || (event instanceof CollectionEndEvent))
                    level--;
                else
                if(event instanceof StreamEndEvent)
                    level = -1;
                if(level < 0)
                    return false;
            }
        }
        return actualCount < count;
    }

    private void increaseIndent(boolean flow, boolean indentless)
    {
        indents.push(indent);
        if(indent == null)
        {
            if(flow)
                indent = Integer.valueOf(bestIndent);
            else
                indent = Integer.valueOf(0);
        } else
        if(!indentless)
            indent = Integer.valueOf(indent.intValue() + bestIndent);
    }

    private void expectNode(boolean root, boolean mapping, boolean simpleKey)
        throws IOException
    {
        rootContext = root;
        mappingContext = mapping;
        simpleKeyContext = simpleKey;
        if(event instanceof AliasEvent)
            expectAlias();
        else
        if((event instanceof ScalarEvent) || (event instanceof CollectionStartEvent))
        {
            processAnchor("&");
            processTag();
            if(event instanceof ScalarEvent)
                expectScalar();
            else
            if(event instanceof SequenceStartEvent)
            {
                if(flowLevel != 0 || canonical.booleanValue() || ((SequenceStartEvent)event).isFlow() || checkEmptySequence())
                    expectFlowSequence();
                else
                    expectBlockSequence();
            } else
            if(flowLevel != 0 || canonical.booleanValue() || ((MappingStartEvent)event).isFlow() || checkEmptyMapping())
                expectFlowMapping();
            else
                expectBlockMapping();
        } else
        {
            throw new EmitterException((new StringBuilder()).append("expected NodeEvent, but got ").append(event).toString());
        }
    }

    private void expectAlias()
        throws IOException
    {
        if(!(event instanceof AliasEvent))
        {
            throw new EmitterException("Alias must be provided");
        } else
        {
            processAnchor("*");
            state = (EmitterState)states.pop();
            return;
        }
    }

    private void expectScalar()
        throws IOException
    {
        increaseIndent(true, false);
        processScalar();
        indent = (Integer)indents.pop();
        state = (EmitterState)states.pop();
    }

    private void expectFlowSequence()
        throws IOException
    {
        writeIndicator("[", true, true, false);
        flowLevel++;
        increaseIndent(true, false);
        if(prettyFlow.booleanValue())
            writeIndent();
        state = new ExpectFirstFlowSequenceItem();
    }

    private void expectFlowMapping()
        throws IOException
    {
        writeIndicator("{", true, true, false);
        flowLevel++;
        increaseIndent(true, false);
        if(prettyFlow.booleanValue())
            writeIndent();
        state = new ExpectFirstFlowMappingKey();
    }

    private void expectBlockSequence()
        throws IOException
    {
        boolean indentless = mappingContext && !indention;
        increaseIndent(false, indentless);
        state = new ExpectFirstBlockSequenceItem();
    }

    private void expectBlockMapping()
        throws IOException
    {
        increaseIndent(false, false);
        state = new ExpectFirstBlockMappingKey();
    }

    private boolean isFoldedOrLiteral(Event event)
    {
        if(!event.is(org.yaml.snakeyaml.events.Event.ID.Scalar))
        {
            return false;
        } else
        {
            ScalarEvent scalarEvent = (ScalarEvent)event;
            org.yaml.snakeyaml.DumperOptions.ScalarStyle style = scalarEvent.getScalarStyle();
            return style == org.yaml.snakeyaml.DumperOptions.ScalarStyle.FOLDED || style == org.yaml.snakeyaml.DumperOptions.ScalarStyle.LITERAL;
        }
    }

    private boolean checkEmptySequence()
    {
        return (event instanceof SequenceStartEvent) && !events.isEmpty() && (events.peek() instanceof SequenceEndEvent);
    }

    private boolean checkEmptyMapping()
    {
        return (event instanceof MappingStartEvent) && !events.isEmpty() && (events.peek() instanceof MappingEndEvent);
    }

    private boolean checkEmptyDocument()
    {
        if(!(this.event instanceof DocumentStartEvent) || events.isEmpty())
            return false;
        Event event = (Event)events.peek();
        if(event instanceof ScalarEvent)
        {
            ScalarEvent e = (ScalarEvent)event;
            return e.getAnchor() == null && e.getTag() == null && e.getImplicit() != null && e.getValue().length() == 0;
        } else
        {
            return false;
        }
    }

    private boolean checkSimpleKey()
    {
        int length = 0;
        if((event instanceof NodeEvent) && ((NodeEvent)event).getAnchor() != null)
        {
            if(preparedAnchor == null)
                preparedAnchor = prepareAnchor(((NodeEvent)event).getAnchor());
            length += preparedAnchor.length();
        }
        String tag = null;
        if(event instanceof ScalarEvent)
            tag = ((ScalarEvent)event).getTag();
        else
        if(event instanceof CollectionStartEvent)
            tag = ((CollectionStartEvent)event).getTag();
        if(tag != null)
        {
            if(preparedTag == null)
                preparedTag = prepareTag(tag);
            length += preparedTag.length();
        }
        if(event instanceof ScalarEvent)
        {
            if(analysis == null)
                analysis = analyzeScalar(((ScalarEvent)event).getValue());
            length += analysis.getScalar().length();
        }
        return length < maxSimpleKeyLength && ((event instanceof AliasEvent) || (event instanceof ScalarEvent) && !analysis.isEmpty() && !analysis.isMultiline() || checkEmptySequence() || checkEmptyMapping());
    }

    private void processAnchor(String indicator)
        throws IOException
    {
        NodeEvent ev = (NodeEvent)event;
        if(ev.getAnchor() == null)
        {
            preparedAnchor = null;
            return;
        }
        if(preparedAnchor == null)
            preparedAnchor = prepareAnchor(ev.getAnchor());
        writeIndicator((new StringBuilder()).append(indicator).append(preparedAnchor).toString(), true, false, false);
        preparedAnchor = null;
    }

    private void processTag()
        throws IOException
    {
        String tag = null;
        if(event instanceof ScalarEvent)
        {
            ScalarEvent ev = (ScalarEvent)event;
            tag = ev.getTag();
            if(style == null)
                style = chooseScalarStyle();
            if((!canonical.booleanValue() || tag == null) && (style == null && ev.getImplicit().canOmitTagInPlainScalar() || style != null && ev.getImplicit().canOmitTagInNonPlainScalar()))
            {
                preparedTag = null;
                return;
            }
            if(ev.getImplicit().canOmitTagInPlainScalar() && tag == null)
            {
                tag = "!";
                preparedTag = null;
            }
        } else
        {
            CollectionStartEvent ev = (CollectionStartEvent)event;
            tag = ev.getTag();
            if((!canonical.booleanValue() || tag == null) && ev.getImplicit())
            {
                preparedTag = null;
                return;
            }
        }
        if(tag == null)
            throw new EmitterException("tag is not specified");
        if(preparedTag == null)
            preparedTag = prepareTag(tag);
        writeIndicator(preparedTag, true, false, false);
        preparedTag = null;
    }

    private org.yaml.snakeyaml.DumperOptions.ScalarStyle chooseScalarStyle()
    {
        ScalarEvent ev = (ScalarEvent)event;
        if(analysis == null)
            analysis = analyzeScalar(ev.getValue());
        if(!ev.isPlain() && ev.getScalarStyle() == org.yaml.snakeyaml.DumperOptions.ScalarStyle.DOUBLE_QUOTED || canonical.booleanValue())
            return org.yaml.snakeyaml.DumperOptions.ScalarStyle.DOUBLE_QUOTED;
        if(ev.isPlain() && ev.getImplicit().canOmitTagInPlainScalar() && (!simpleKeyContext || !analysis.isEmpty() && !analysis.isMultiline()) && (flowLevel != 0 && analysis.isAllowFlowPlain() || flowLevel == 0 && analysis.isAllowBlockPlain()))
            return null;
        if(!ev.isPlain() && (ev.getScalarStyle() == org.yaml.snakeyaml.DumperOptions.ScalarStyle.LITERAL || ev.getScalarStyle() == org.yaml.snakeyaml.DumperOptions.ScalarStyle.FOLDED) && flowLevel == 0 && !simpleKeyContext && analysis.isAllowBlock())
            return ev.getScalarStyle();
        if((ev.isPlain() || ev.getScalarStyle() == org.yaml.snakeyaml.DumperOptions.ScalarStyle.SINGLE_QUOTED) && analysis.isAllowSingleQuoted() && (!simpleKeyContext || !analysis.isMultiline()))
            return org.yaml.snakeyaml.DumperOptions.ScalarStyle.SINGLE_QUOTED;
        else
            return org.yaml.snakeyaml.DumperOptions.ScalarStyle.DOUBLE_QUOTED;
    }

    private void processScalar()
        throws IOException
    {
        ScalarEvent ev = (ScalarEvent)event;
        if(analysis == null)
            analysis = analyzeScalar(ev.getValue());
        if(style == null)
            style = chooseScalarStyle();
        boolean split = !simpleKeyContext && splitLines;
        static class _cls1
        {

            static final int $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[];

            static 
            {
                $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle = new int[org.yaml.snakeyaml.DumperOptions.ScalarStyle.values().length];
                try
                {
                    $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[org.yaml.snakeyaml.DumperOptions.ScalarStyle.DOUBLE_QUOTED.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[org.yaml.snakeyaml.DumperOptions.ScalarStyle.SINGLE_QUOTED.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[org.yaml.snakeyaml.DumperOptions.ScalarStyle.FOLDED.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$yaml$snakeyaml$DumperOptions$ScalarStyle[org.yaml.snakeyaml.DumperOptions.ScalarStyle.LITERAL.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
            }
        }

        if(style == null)
            writePlain(analysis.getScalar(), split);
        else
            switch(_cls1..SwitchMap.org.yaml.snakeyaml.DumperOptions.ScalarStyle[style.ordinal()])
            {
            case 1: // '\001'
                writeDoubleQuoted(analysis.getScalar(), split);
                break;

            case 2: // '\002'
                writeSingleQuoted(analysis.getScalar(), split);
                break;

            case 3: // '\003'
                writeFolded(analysis.getScalar(), split);
                break;

            case 4: // '\004'
                writeLiteral(analysis.getScalar());
                break;

            default:
                throw new YAMLException((new StringBuilder()).append("Unexpected style: ").append(style).toString());
            }
        analysis = null;
        style = null;
    }

    private String prepareVersion(org.yaml.snakeyaml.DumperOptions.Version version)
    {
        if(version.major() != 1)
            throw new EmitterException((new StringBuilder()).append("unsupported YAML version: ").append(version).toString());
        else
            return version.getRepresentation();
    }

    private String prepareTagHandle(String handle)
    {
        if(handle.length() == 0)
            throw new EmitterException("tag handle must not be empty");
        if(handle.charAt(0) != '!' || handle.charAt(handle.length() - 1) != '!')
            throw new EmitterException((new StringBuilder()).append("tag handle must start and end with '!': ").append(handle).toString());
        if(!"!".equals(handle) && !HANDLE_FORMAT.matcher(handle).matches())
            throw new EmitterException((new StringBuilder()).append("invalid character in the tag handle: ").append(handle).toString());
        else
            return handle;
    }

    private String prepareTagPrefix(String prefix)
    {
        if(prefix.length() == 0)
            throw new EmitterException("tag prefix must not be empty");
        StringBuilder chunks = new StringBuilder();
        int start = 0;
        int end = 0;
        if(prefix.charAt(0) == '!')
            end = 1;
        for(; end < prefix.length(); end++);
        if(start < end)
            chunks.append(prefix, start, end);
        return chunks.toString();
    }

    private String prepareTag(String tag)
    {
        if(tag.length() == 0)
            throw new EmitterException("tag must not be empty");
        if("!".equals(tag))
            return tag;
        String handle = null;
        String suffix = tag;
        Iterator iterator = tagPrefixes.keySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String prefix = (String)iterator.next();
            if(tag.startsWith(prefix) && ("!".equals(prefix) || prefix.length() < tag.length()))
                handle = prefix;
        } while(true);
        if(handle != null)
        {
            suffix = tag.substring(handle.length());
            handle = (String)tagPrefixes.get(handle);
        }
        int end = suffix.length();
        String suffixText = end <= 0 ? "" : suffix.substring(0, end);
        if(handle != null)
            return (new StringBuilder()).append(handle).append(suffixText).toString();
        else
            return (new StringBuilder()).append("!<").append(suffixText).append(">").toString();
    }

    static String prepareAnchor(String anchor)
    {
        if(anchor.length() == 0)
            throw new EmitterException("anchor must not be empty");
        for(Iterator iterator = INVALID_ANCHOR.iterator(); iterator.hasNext();)
        {
            Character invalid = (Character)iterator.next();
            if(anchor.indexOf(invalid.charValue()) > -1)
                throw new EmitterException((new StringBuilder()).append("Invalid character '").append(invalid).append("' in the anchor: ").append(anchor).toString());
        }

        Matcher matcher = SPACES_PATTERN.matcher(anchor);
        if(matcher.find())
            throw new EmitterException((new StringBuilder()).append("Anchor may not contain spaces: ").append(anchor).toString());
        else
            return anchor;
    }

    private ScalarAnalysis analyzeScalar(String scalar)
    {
        if(scalar.length() == 0)
            return new ScalarAnalysis(scalar, true, false, false, true, true, false);
        boolean blockIndicators = false;
        boolean flowIndicators = false;
        boolean lineBreaks = false;
        boolean specialCharacters = false;
        boolean leadingZeroNumber = LEADING_ZERO_PATTERN.matcher(scalar).matches();
        boolean leadingSpace = false;
        boolean leadingBreak = false;
        boolean trailingSpace = false;
        boolean trailingBreak = false;
        boolean breakSpace = false;
        boolean spaceBreak = false;
        if(scalar.startsWith("---") || scalar.startsWith("..."))
        {
            blockIndicators = true;
            flowIndicators = true;
        }
        boolean preceededByWhitespace = true;
        boolean followedByWhitespace = scalar.length() == 1 || Constant.NULL_BL_T_LINEBR.has(scalar.codePointAt(1));
        boolean previousSpace = false;
        boolean previousBreak = false;
        int index = 0;
        do
        {
            if(index >= scalar.length())
                break;
            int c = scalar.codePointAt(index);
            if(index == 0)
            {
                if("#,[]{}&*!|>'\"%@`".indexOf(c) != -1)
                {
                    flowIndicators = true;
                    blockIndicators = true;
                }
                if(c == 63 || c == 58)
                {
                    flowIndicators = true;
                    if(followedByWhitespace)
                        blockIndicators = true;
                }
                if(c == 45 && followedByWhitespace)
                {
                    flowIndicators = true;
                    blockIndicators = true;
                }
            } else
            {
                if(",?[]{}".indexOf(c) != -1)
                    flowIndicators = true;
                if(c == 58)
                {
                    flowIndicators = true;
                    if(followedByWhitespace)
                        blockIndicators = true;
                }
                if(c == 35 && preceededByWhitespace)
                {
                    flowIndicators = true;
                    blockIndicators = true;
                }
            }
            boolean isLineBreak = Constant.LINEBR.has(c);
            if(isLineBreak)
                lineBreaks = true;
            if(c != 10 && (32 > c || c > 126))
                if(c == 133 || c >= 160 && c <= 55295 || c >= 57344 && c <= 65533 || c >= 0x10000 && c <= 0x10ffff)
                {
                    if(!allowUnicode)
                        specialCharacters = true;
                } else
                {
                    specialCharacters = true;
                }
            if(c == 32)
            {
                if(index == 0)
                    leadingSpace = true;
                if(index == scalar.length() - 1)
                    trailingSpace = true;
                if(previousBreak)
                    breakSpace = true;
                previousSpace = true;
                previousBreak = false;
            } else
            if(isLineBreak)
            {
                if(index == 0)
                    leadingBreak = true;
                if(index == scalar.length() - 1)
                    trailingBreak = true;
                if(previousSpace)
                    spaceBreak = true;
                previousSpace = false;
                previousBreak = true;
            } else
            {
                previousSpace = false;
                previousBreak = false;
            }
            index += Character.charCount(c);
            preceededByWhitespace = Constant.NULL_BL_T.has(c) || isLineBreak;
            followedByWhitespace = true;
            if(index + 1 < scalar.length())
            {
                int nextIndex = index + Character.charCount(scalar.codePointAt(index));
                if(nextIndex < scalar.length())
                    followedByWhitespace = Constant.NULL_BL_T.has(scalar.codePointAt(nextIndex)) || isLineBreak;
            }
        } while(true);
        boolean allowFlowPlain = true;
        boolean allowBlockPlain = true;
        boolean allowSingleQuoted = true;
        boolean allowBlock = true;
        if(leadingSpace || leadingBreak || trailingSpace || trailingBreak || leadingZeroNumber)
            allowFlowPlain = allowBlockPlain = false;
        if(trailingSpace)
            allowBlock = false;
        if(breakSpace)
            allowFlowPlain = allowBlockPlain = allowSingleQuoted = false;
        if(spaceBreak || specialCharacters)
            allowFlowPlain = allowBlockPlain = allowSingleQuoted = allowBlock = false;
        if(lineBreaks)
            allowFlowPlain = false;
        if(flowIndicators)
            allowFlowPlain = false;
        if(blockIndicators)
            allowBlockPlain = false;
        return new ScalarAnalysis(scalar, false, lineBreaks, allowFlowPlain, allowBlockPlain, allowSingleQuoted, allowBlock);
    }

    void flushStream()
        throws IOException
    {
        stream.flush();
    }

    void writeStreamStart()
    {
    }

    void writeStreamEnd()
        throws IOException
    {
        flushStream();
    }

    void writeIndicator(String indicator, boolean needWhitespace, boolean whitespace, boolean indentation)
        throws IOException
    {
        if(!this.whitespace && needWhitespace)
        {
            column++;
            stream.write(SPACE);
        }
        this.whitespace = whitespace;
        indention = indention && indentation;
        column += indicator.length();
        openEnded = false;
        stream.write(indicator);
    }

    void writeIndent()
        throws IOException
    {
        int indent;
        if(this.indent != null)
            indent = this.indent.intValue();
        else
            indent = 0;
        if(!indention || column > indent || column == indent && !whitespace)
            writeLineBreak(null);
        writeWhitespace(indent - column);
    }

    private void writeWhitespace(int length)
        throws IOException
    {
        if(length <= 0)
            return;
        whitespace = true;
        char data[] = new char[length];
        for(int i = 0; i < data.length; i++)
            data[i] = ' ';

        column += length;
        stream.write(data);
    }

    private void writeLineBreak(String data)
        throws IOException
    {
        whitespace = true;
        indention = true;
        column = 0;
        if(data == null)
            stream.write(bestLineBreak);
        else
            stream.write(data);
    }

    void writeVersionDirective(String versionText)
        throws IOException
    {
        stream.write("%YAML ");
        stream.write(versionText);
        writeLineBreak(null);
    }

    void writeTagDirective(String handleText, String prefixText)
        throws IOException
    {
        stream.write("%TAG ");
        stream.write(handleText);
        stream.write(SPACE);
        stream.write(prefixText);
        writeLineBreak(null);
    }

    private void writeSingleQuoted(String text, boolean split)
        throws IOException
    {
        writeIndicator("'", true, false, false);
        boolean spaces = false;
        boolean breaks = false;
        int start = 0;
        for(int end = 0; end <= text.length(); end++)
        {
            char ch = '\0';
            if(end < text.length())
                ch = text.charAt(end);
            if(spaces)
            {
                if(ch == 0 || ch != ' ')
                {
                    if(start + 1 == end && column > bestWidth && split && start != 0 && end != text.length())
                    {
                        writeIndent();
                    } else
                    {
                        int len = end - start;
                        column += len;
                        stream.write(text, start, len);
                    }
                    start = end;
                }
            } else
            if(breaks)
            {
                if(ch == 0 || Constant.LINEBR.hasNo(ch))
                {
                    if(text.charAt(start) == '\n')
                        writeLineBreak(null);
                    String data = text.substring(start, end);
                    char ac[] = data.toCharArray();
                    int i = ac.length;
                    for(int j = 0; j < i; j++)
                    {
                        char br = ac[j];
                        if(br == '\n')
                            writeLineBreak(null);
                        else
                            writeLineBreak(String.valueOf(br));
                    }

                    writeIndent();
                    start = end;
                }
            } else
            if(Constant.LINEBR.has(ch, "\000 '") && start < end)
            {
                int len = end - start;
                column += len;
                stream.write(text, start, len);
                start = end;
            }
            if(ch == '\'')
            {
                column += 2;
                stream.write("''");
                start = end + 1;
            }
            if(ch != 0)
            {
                spaces = ch == ' ';
                breaks = Constant.LINEBR.has(ch);
            }
        }

        writeIndicator("'", false, false, false);
    }

    private void writeDoubleQuoted(String text, boolean split)
        throws IOException
    {
        writeIndicator("\"", true, false, false);
        int start = 0;
        for(int end = 0; end <= text.length(); end++)
        {
            Character ch = null;
            if(end < text.length())
                ch = Character.valueOf(text.charAt(end));
            String data;
            if(ch == null || "\"\\\205\u2028\u2029\uFEFF".indexOf(ch.charValue()) != -1 || ' ' > ch.charValue() || ch.charValue() > '~')
            {
                if(start < end)
                {
                    int len = end - start;
                    column += len;
                    stream.write(text, start, len);
                    start = end;
                }
                if(ch != null)
                {
                    if(ESCAPE_REPLACEMENTS.containsKey(ch))
                    {
                        data = (new StringBuilder()).append("\\").append((String)ESCAPE_REPLACEMENTS.get(ch)).toString();
                    } else
                    {
                        int codePoint;
                        if(Character.isHighSurrogate(ch.charValue()) && end + 1 < text.length())
                        {
                            char ch2 = text.charAt(end + 1);
                            codePoint = Character.toCodePoint(ch.charValue(), ch2);
                        } else
                        {
                            codePoint = ch.charValue();
                        }
                        if(allowUnicode && StreamReader.isPrintable(codePoint))
                        {
                            data = String.valueOf(Character.toChars(codePoint));
                            if(Character.charCount(codePoint) == 2)
                                end++;
                        } else
                        if(ch.charValue() <= '\377')
                        {
                            String s = (new StringBuilder()).append("0").append(Integer.toString(ch.charValue(), 16)).toString();
                            data = (new StringBuilder()).append("\\x").append(s.substring(s.length() - 2)).toString();
                        } else
                        if(Character.charCount(codePoint) == 2)
                        {
                            end++;
                            String s = (new StringBuilder()).append("000").append(Long.toHexString(codePoint)).toString();
                            data = (new StringBuilder()).append("\\U").append(s.substring(s.length() - 8)).toString();
                        } else
                        {
                            String s = (new StringBuilder()).append("000").append(Integer.toString(ch.charValue(), 16)).toString();
                            data = (new StringBuilder()).append("\\u").append(s.substring(s.length() - 4)).toString();
                        }
                    }
                    column += data.length();
                    stream.write(data);
                    start = end + 1;
                }
            }
            if(0 >= end || end >= text.length() - 1 || ch.charValue() != ' ' && start < end || column + (end - start) <= bestWidth || !split)
                continue;
            if(start >= end)
                data = "\\";
            else
                data = (new StringBuilder()).append(text.substring(start, end)).append("\\").toString();
            if(start < end)
                start = end;
            column += data.length();
            stream.write(data);
            writeIndent();
            whitespace = false;
            indention = false;
            if(text.charAt(start) == ' ')
            {
                data = "\\";
                column += data.length();
                stream.write(data);
            }
        }

        writeIndicator("\"", false, false, false);
    }

    private boolean writeCommentLines(List commentLines)
        throws IOException
    {
        boolean wroteComment = false;
        if(emitComments)
        {
            int indentColumns = 0;
            boolean firstComment = true;
            for(Iterator iterator = commentLines.iterator(); iterator.hasNext();)
            {
                CommentLine commentLine = (CommentLine)iterator.next();
                if(commentLine.getCommentType() != CommentType.BLANK_LINE)
                {
                    if(firstComment)
                    {
                        firstComment = false;
                        writeIndicator("#", commentLine.getCommentType() == CommentType.IN_LINE, false, false);
                        indentColumns = column <= 0 ? 0 : column - 1;
                    } else
                    {
                        writeWhitespace(indentColumns);
                        writeIndicator("#", false, false, false);
                    }
                    stream.write(commentLine.getValue());
                    writeLineBreak(null);
                } else
                {
                    writeLineBreak(null);
                    writeIndent();
                }
                wroteComment = true;
            }

        }
        return wroteComment;
    }

    private void writeBlockComment()
        throws IOException
    {
        if(!blockCommentsCollector.isEmpty())
        {
            writeIndent();
            writeCommentLines(blockCommentsCollector.consume());
        }
    }

    private boolean writeInlineComments()
        throws IOException
    {
        return writeCommentLines(inlineCommentsCollector.consume());
    }

    private String determineBlockHints(String text)
    {
        StringBuilder hints = new StringBuilder();
        if(Constant.LINEBR.has(text.charAt(0), " "))
            hints.append(bestIndent);
        char ch1 = text.charAt(text.length() - 1);
        if(Constant.LINEBR.hasNo(ch1))
            hints.append("-");
        else
        if(text.length() == 1 || Constant.LINEBR.has(text.charAt(text.length() - 2)))
            hints.append("+");
        return hints.toString();
    }

    void writeFolded(String text, boolean split)
        throws IOException
    {
        String hints = determineBlockHints(text);
        writeIndicator((new StringBuilder()).append(">").append(hints).toString(), true, false, false);
        if(hints.length() > 0 && hints.charAt(hints.length() - 1) == '+')
            openEnded = true;
        if(!writeInlineComments())
            writeLineBreak(null);
        boolean leadingSpace = true;
        boolean spaces = false;
        boolean breaks = true;
        int start = 0;
        for(int end = 0; end <= text.length(); end++)
        {
            char ch = '\0';
            if(end < text.length())
                ch = text.charAt(end);
            if(breaks)
            {
                if(ch == 0 || Constant.LINEBR.hasNo(ch))
                {
                    if(!leadingSpace && ch != 0 && ch != ' ' && text.charAt(start) == '\n')
                        writeLineBreak(null);
                    leadingSpace = ch == ' ';
                    String data = text.substring(start, end);
                    char ac[] = data.toCharArray();
                    int i = ac.length;
                    for(int j = 0; j < i; j++)
                    {
                        char br = ac[j];
                        if(br == '\n')
                            writeLineBreak(null);
                        else
                            writeLineBreak(String.valueOf(br));
                    }

                    if(ch != 0)
                        writeIndent();
                    start = end;
                }
            } else
            if(spaces)
            {
                if(ch != ' ')
                {
                    if(start + 1 == end && column > bestWidth && split)
                    {
                        writeIndent();
                    } else
                    {
                        int len = end - start;
                        column += len;
                        stream.write(text, start, len);
                    }
                    start = end;
                }
            } else
            if(Constant.LINEBR.has(ch, "\000 "))
            {
                int len = end - start;
                column += len;
                stream.write(text, start, len);
                if(ch == 0)
                    writeLineBreak(null);
                start = end;
            }
            if(ch != 0)
            {
                breaks = Constant.LINEBR.has(ch);
                spaces = ch == ' ';
            }
        }

    }

    void writeLiteral(String text)
        throws IOException
    {
        String hints = determineBlockHints(text);
        writeIndicator((new StringBuilder()).append("|").append(hints).toString(), true, false, false);
        if(hints.length() > 0 && hints.charAt(hints.length() - 1) == '+')
            openEnded = true;
        if(!writeInlineComments())
            writeLineBreak(null);
        boolean breaks = true;
        int start = 0;
        for(int end = 0; end <= text.length(); end++)
        {
            char ch = '\0';
            if(end < text.length())
                ch = text.charAt(end);
            if(breaks)
            {
                if(ch == 0 || Constant.LINEBR.hasNo(ch))
                {
                    String data = text.substring(start, end);
                    char ac[] = data.toCharArray();
                    int i = ac.length;
                    for(int j = 0; j < i; j++)
                    {
                        char br = ac[j];
                        if(br == '\n')
                            writeLineBreak(null);
                        else
                            writeLineBreak(String.valueOf(br));
                    }

                    if(ch != 0)
                        writeIndent();
                    start = end;
                }
            } else
            if(ch == 0 || Constant.LINEBR.has(ch))
            {
                stream.write(text, start, end - start);
                if(ch == 0)
                    writeLineBreak(null);
                start = end;
            }
            if(ch != 0)
                breaks = Constant.LINEBR.has(ch);
        }

    }

    void writePlain(String text, boolean split)
        throws IOException
    {
        if(rootContext)
            openEnded = true;
        if(text.length() == 0)
            return;
        if(!whitespace)
        {
            column++;
            stream.write(SPACE);
        }
        whitespace = false;
        indention = false;
        boolean spaces = false;
        boolean breaks = false;
        int start = 0;
        for(int end = 0; end <= text.length(); end++)
        {
            char ch = '\0';
            if(end < text.length())
                ch = text.charAt(end);
            if(spaces)
            {
                if(ch != ' ')
                {
                    if(start + 1 == end && column > bestWidth && split)
                    {
                        writeIndent();
                        whitespace = false;
                        indention = false;
                    } else
                    {
                        int len = end - start;
                        column += len;
                        stream.write(text, start, len);
                    }
                    start = end;
                }
            } else
            if(breaks)
            {
                if(Constant.LINEBR.hasNo(ch))
                {
                    if(text.charAt(start) == '\n')
                        writeLineBreak(null);
                    String data = text.substring(start, end);
                    char ac[] = data.toCharArray();
                    int i = ac.length;
                    for(int j = 0; j < i; j++)
                    {
                        char br = ac[j];
                        if(br == '\n')
                            writeLineBreak(null);
                        else
                            writeLineBreak(String.valueOf(br));
                    }

                    writeIndent();
                    whitespace = false;
                    indention = false;
                    start = end;
                }
            } else
            if(Constant.LINEBR.has(ch, "\000 "))
            {
                int len = end - start;
                column += len;
                stream.write(text, start, len);
                start = end;
            }
            if(ch != 0)
            {
                spaces = ch == ' ';
                breaks = Constant.LINEBR.has(ch);
            }
        }

    }

    public static final int MIN_INDENT = 1;
    public static final int MAX_INDENT = 10;
    private static final char SPACE[] = {
        ' '
    };
    private static final Pattern SPACES_PATTERN = Pattern.compile("\\s");
    private static final Set INVALID_ANCHOR;
    private static final Map ESCAPE_REPLACEMENTS;
    private static final Map DEFAULT_TAG_PREFIXES;
    private final Writer stream;
    private final ArrayStack states = new ArrayStack(100);
    private EmitterState state;
    private final Queue events = new ArrayDeque(100);
    private Event event;
    private final ArrayStack indents = new ArrayStack(10);
    private Integer indent;
    private int flowLevel;
    private boolean rootContext;
    private boolean mappingContext;
    private boolean simpleKeyContext;
    private int column;
    private boolean whitespace;
    private boolean indention;
    private boolean openEnded;
    private final Boolean canonical;
    private final Boolean prettyFlow;
    private final boolean allowUnicode;
    private int bestIndent;
    private final int indicatorIndent;
    private final boolean indentWithIndicator;
    private int bestWidth;
    private final char bestLineBreak[];
    private final boolean splitLines;
    private final int maxSimpleKeyLength;
    private final boolean emitComments;
    private Map tagPrefixes;
    private String preparedAnchor;
    private String preparedTag;
    private ScalarAnalysis analysis;
    private org.yaml.snakeyaml.DumperOptions.ScalarStyle style;
    private final CommentEventsCollector blockCommentsCollector;
    private final CommentEventsCollector inlineCommentsCollector;
    private static final Pattern HANDLE_FORMAT = Pattern.compile("^![-_\\w]*!$");
    private static final Pattern LEADING_ZERO_PATTERN = Pattern.compile("0[0-9_]+");

    static 
    {
        INVALID_ANCHOR = new HashSet();
        INVALID_ANCHOR.add(Character.valueOf('['));
        INVALID_ANCHOR.add(Character.valueOf(']'));
        INVALID_ANCHOR.add(Character.valueOf('{'));
        INVALID_ANCHOR.add(Character.valueOf('}'));
        INVALID_ANCHOR.add(Character.valueOf(','));
        INVALID_ANCHOR.add(Character.valueOf('*'));
        INVALID_ANCHOR.add(Character.valueOf('&'));
        ESCAPE_REPLACEMENTS = new HashMap();
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\0'), "0");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\007'), "a");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\b'), "b");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\t'), "t");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\n'), "n");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\013'), "v");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\f'), "f");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\r'), "r");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\033'), "e");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('"'), "\"");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\\'), "\\");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\205'), "N");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\240'), "_");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\u2028'), "L");
        ESCAPE_REPLACEMENTS.put(Character.valueOf('\u2029'), "P");
        DEFAULT_TAG_PREFIXES = new LinkedHashMap();
        DEFAULT_TAG_PREFIXES.put("!", "!");
        DEFAULT_TAG_PREFIXES.put("tag:yaml.org,2002:", "!!");
    }



































}
