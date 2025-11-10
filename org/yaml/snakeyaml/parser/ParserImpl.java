// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParserImpl.java

package org.yaml.snakeyaml.parser;

import java.util.*;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.*;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.scanner.Scanner;
import org.yaml.snakeyaml.scanner.ScannerImpl;
import org.yaml.snakeyaml.tokens.*;
import org.yaml.snakeyaml.util.ArrayStack;

// Referenced classes of package org.yaml.snakeyaml.parser:
//            VersionTagsTuple, ParserException, Production, Parser

public class ParserImpl
    implements Parser
{
    private class ParseFlowMappingEmptyValue
        implements Production
    {

        public Event produce()
        {
            state = new ParseFlowMappingKey(false);
            return processEmptyScalar(scanner.peekToken().getStartMark());
        }

        final ParserImpl this$0;

        private ParseFlowMappingEmptyValue()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowMappingValue
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Value
    }))
            {
                Token token = scanner.getToken();
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowEntry, org.yaml.snakeyaml.tokens.Token.ID.FlowMappingEnd
    }))
                {
                    states.push(new ParseFlowMappingKey(false));
                    return parseFlowNode();
                } else
                {
                    state = new ParseFlowMappingKey(false);
                    return processEmptyScalar(token.getEndMark());
                }
            } else
            {
                state = new ParseFlowMappingKey(false);
                Token token = scanner.peekToken();
                return processEmptyScalar(token.getStartMark());
            }
        }

        final ParserImpl this$0;

        private ParseFlowMappingValue()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowMappingKey
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseFlowMappingKey(first);
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            Token token;
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowMappingEnd
    }))
            {
                if(!first)
                    if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowEntry
    }))
                    {
                        scanner.getToken();
                        if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
                        {
                            state = new ParseFlowMappingKey(true);
                            return produceCommentEvent((CommentToken)scanner.getToken());
                        }
                    } else
                    {
                        token = scanner.peekToken();
                        throw new ParserException("while parsing a flow mapping", (Mark)marks.pop(), (new StringBuilder()).append("expected ',' or '}', but got ").append(token.getTokenId()).toString(), token.getStartMark());
                    }
                if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Key
    }))
                {
                    token = scanner.getToken();
                    if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Value, org.yaml.snakeyaml.tokens.Token.ID.FlowEntry, org.yaml.snakeyaml.tokens.Token.ID.FlowMappingEnd
    }))
                    {
                        states.push(new ParseFlowMappingValue());
                        return parseFlowNode();
                    } else
                    {
                        state = new ParseFlowMappingValue();
                        return processEmptyScalar(token.getEndMark());
                    }
                }
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowMappingEnd
    }))
                {
                    states.push(new ParseFlowMappingEmptyValue());
                    return parseFlowNode();
                }
            }
            token = scanner.getToken();
            Event event = new MappingEndEvent(token.getStartMark(), token.getEndMark());
            marks.pop();
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
                state = (Production)states.pop();
            else
                state = new ParseFlowEndComment();
            return event;
        }

        private final boolean first;
        final ParserImpl this$0;

        public ParseFlowMappingKey(boolean first)
        {
            this$0 = ParserImpl.this;
            super();
            this.first = first;
        }
    }

    private class ParseFlowMappingFirstKey
        implements Production
    {

        public Event produce()
        {
            Token token = scanner.getToken();
            marks.push(token.getStartMark());
            return (new ParseFlowMappingKey(true)).produce();
        }

        final ParserImpl this$0;

        private ParseFlowMappingFirstKey()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowSequenceEntryMappingEnd
        implements Production
    {

        public Event produce()
        {
            state = new ParseFlowSequenceEntry(false);
            Token token = scanner.peekToken();
            return new MappingEndEvent(token.getStartMark(), token.getEndMark());
        }

        final ParserImpl this$0;

        private ParseFlowSequenceEntryMappingEnd()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowSequenceEntryMappingValue
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Value
    }))
            {
                Token token = scanner.getToken();
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowEntry, org.yaml.snakeyaml.tokens.Token.ID.FlowSequenceEnd
    }))
                {
                    states.push(new ParseFlowSequenceEntryMappingEnd());
                    return parseFlowNode();
                } else
                {
                    state = new ParseFlowSequenceEntryMappingEnd();
                    return processEmptyScalar(token.getEndMark());
                }
            } else
            {
                state = new ParseFlowSequenceEntryMappingEnd();
                Token token = scanner.peekToken();
                return processEmptyScalar(token.getStartMark());
            }
        }

        final ParserImpl this$0;

        private ParseFlowSequenceEntryMappingValue()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowSequenceEntryMappingKey
        implements Production
    {

        public Event produce()
        {
            Token token = scanner.getToken();
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Value, org.yaml.snakeyaml.tokens.Token.ID.FlowEntry, org.yaml.snakeyaml.tokens.Token.ID.FlowSequenceEnd
    }))
            {
                states.push(new ParseFlowSequenceEntryMappingValue());
                return parseFlowNode();
            } else
            {
                state = new ParseFlowSequenceEntryMappingValue();
                return processEmptyScalar(token.getEndMark());
            }
        }

        final ParserImpl this$0;

        private ParseFlowSequenceEntryMappingKey()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowEndComment
        implements Production
    {

        public Event produce()
        {
            Event event = produceCommentEvent((CommentToken)scanner.getToken());
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
                state = (Production)states.pop();
            return event;
        }

        final ParserImpl this$0;

        private ParseFlowEndComment()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseFlowSequenceEntry
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseFlowSequenceEntry(first);
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            Token token;
            Event event;
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowSequenceEnd
    }))
            {
                if(!first)
                    if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowEntry
    }))
                    {
                        scanner.getToken();
                        if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
                        {
                            state = new ParseFlowSequenceEntry(true);
                            return produceCommentEvent((CommentToken)scanner.getToken());
                        }
                    } else
                    {
                        token = scanner.peekToken();
                        throw new ParserException("while parsing a flow sequence", (Mark)marks.pop(), (new StringBuilder()).append("expected ',' or ']', but got ").append(token.getTokenId()).toString(), token.getStartMark());
                    }
                if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Key
    }))
                {
                    token = scanner.peekToken();
                    event = new MappingStartEvent(null, null, true, token.getStartMark(), token.getEndMark(), org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW);
                    state = new ParseFlowSequenceEntryMappingKey();
                    return event;
                }
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.FlowSequenceEnd
    }))
                {
                    states.push(new ParseFlowSequenceEntry(false));
                    return parseFlowNode();
                }
            }
            token = scanner.getToken();
            event = new SequenceEndEvent(token.getStartMark(), token.getEndMark());
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
                state = (Production)states.pop();
            else
                state = new ParseFlowEndComment();
            marks.pop();
            return event;
        }

        private final boolean first;
        final ParserImpl this$0;

        public ParseFlowSequenceEntry(boolean first)
        {
            this$0 = ParserImpl.this;
            super();
            this.first = first;
        }
    }

    private class ParseFlowSequenceFirstEntry
        implements Production
    {

        public Event produce()
        {
            Token token = scanner.getToken();
            marks.push(token.getStartMark());
            return (new ParseFlowSequenceEntry(true)).produce();
        }

        final ParserImpl this$0;

        private ParseFlowSequenceFirstEntry()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseBlockMappingValueCommentList
        implements Production
    {

        public Event produce()
        {
            if(!tokens.isEmpty())
                return produceCommentEvent((CommentToken)tokens.remove(0));
            else
                return (new ParseBlockMappingKey()).produce();
        }

        List tokens;
        final ParserImpl this$0;

        public ParseBlockMappingValueCommentList(List tokens)
        {
            this$0 = ParserImpl.this;
            super();
            this.tokens = tokens;
        }
    }

    private class ParseBlockMappingValueComment
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                tokens.add((CommentToken)scanner.getToken());
                return produce();
            }
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Key, org.yaml.snakeyaml.tokens.Token.ID.Value, org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
            {
                if(!tokens.isEmpty())
                {
                    return produceCommentEvent((CommentToken)tokens.remove(0));
                } else
                {
                    states.push(new ParseBlockMappingKey());
                    return parseBlockNodeOrIndentlessSequence();
                }
            } else
            {
                state = new ParseBlockMappingValueCommentList(tokens);
                return processEmptyScalar(scanner.peekToken().getStartMark());
            }
        }

        List tokens;
        final ParserImpl this$0;

        private ParseBlockMappingValueComment()
        {
            this$0 = ParserImpl.this;
            super();
            tokens = new LinkedList();
        }

    }

    private class ParseBlockMappingValue
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Value
    }))
            {
                Token token = scanner.getToken();
                if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
                {
                    state = new ParseBlockMappingValueComment();
                    return state.produce();
                }
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Key, org.yaml.snakeyaml.tokens.Token.ID.Value, org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
                {
                    states.push(new ParseBlockMappingKey());
                    return parseBlockNodeOrIndentlessSequence();
                } else
                {
                    state = new ParseBlockMappingKey();
                    return processEmptyScalar(token.getEndMark());
                }
            }
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Scalar
    }))
            {
                states.push(new ParseBlockMappingKey());
                return parseBlockNodeOrIndentlessSequence();
            } else
            {
                state = new ParseBlockMappingKey();
                Token token = scanner.peekToken();
                return processEmptyScalar(token.getStartMark());
            }
        }

        final ParserImpl this$0;

        private ParseBlockMappingValue()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseBlockMappingKey
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseBlockMappingKey();
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Key
    }))
            {
                Token token = scanner.getToken();
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Key, org.yaml.snakeyaml.tokens.Token.ID.Value, org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
                {
                    states.push(new ParseBlockMappingValue());
                    return parseBlockNodeOrIndentlessSequence();
                } else
                {
                    state = new ParseBlockMappingValue();
                    return processEmptyScalar(token.getEndMark());
                }
            }
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
            {
                Token token = scanner.peekToken();
                throw new ParserException("while parsing a block mapping", (Mark)marks.pop(), (new StringBuilder()).append("expected <block end>, but found '").append(token.getTokenId()).append("'").toString(), token.getStartMark());
            } else
            {
                Token token = scanner.getToken();
                Event event = new MappingEndEvent(token.getStartMark(), token.getEndMark());
                state = (Production)states.pop();
                marks.pop();
                return event;
            }
        }

        final ParserImpl this$0;

        private ParseBlockMappingKey()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseBlockMappingFirstKey
        implements Production
    {

        public Event produce()
        {
            Token token = scanner.getToken();
            marks.push(token.getStartMark());
            return (new ParseBlockMappingKey()).produce();
        }

        final ParserImpl this$0;

        private ParseBlockMappingFirstKey()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseIndentlessSequenceEntryValue
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseIndentlessSequenceEntryValue(token);
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.BlockEntry, org.yaml.snakeyaml.tokens.Token.ID.Key, org.yaml.snakeyaml.tokens.Token.ID.Value, org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
            {
                states.push(new ParseIndentlessSequenceEntryKey());
                return (new ParseBlockNode()).produce();
            } else
            {
                state = new ParseIndentlessSequenceEntryKey();
                return processEmptyScalar(token.getEndMark());
            }
        }

        BlockEntryToken token;
        final ParserImpl this$0;

        public ParseIndentlessSequenceEntryValue(BlockEntryToken token)
        {
            this$0 = ParserImpl.this;
            super();
            this.token = token;
        }
    }

    private class ParseIndentlessSequenceEntryKey
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseIndentlessSequenceEntryKey();
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.BlockEntry
    }))
            {
                BlockEntryToken token = (BlockEntryToken)scanner.getToken();
                return (new ParseIndentlessSequenceEntryValue(token)).produce();
            } else
            {
                Token token = scanner.peekToken();
                Event event = new SequenceEndEvent(token.getStartMark(), token.getEndMark());
                state = (Production)states.pop();
                return event;
            }
        }

        final ParserImpl this$0;

        private ParseIndentlessSequenceEntryKey()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseBlockSequenceEntryValue
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseBlockSequenceEntryValue(token);
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.BlockEntry, org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
            {
                states.push(new ParseBlockSequenceEntryKey());
                return (new ParseBlockNode()).produce();
            } else
            {
                state = new ParseBlockSequenceEntryKey();
                return processEmptyScalar(token.getEndMark());
            }
        }

        BlockEntryToken token;
        final ParserImpl this$0;

        public ParseBlockSequenceEntryValue(BlockEntryToken token)
        {
            this$0 = ParserImpl.this;
            super();
            this.token = token;
        }
    }

    private class ParseBlockSequenceEntryKey
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseBlockSequenceEntryKey();
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.BlockEntry
    }))
            {
                BlockEntryToken token = (BlockEntryToken)scanner.getToken();
                return (new ParseBlockSequenceEntryValue(token)).produce();
            }
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.BlockEnd
    }))
            {
                Token token = scanner.peekToken();
                throw new ParserException("while parsing a block collection", (Mark)marks.pop(), (new StringBuilder()).append("expected <block end>, but found '").append(token.getTokenId()).append("'").toString(), token.getStartMark());
            } else
            {
                Token token = scanner.getToken();
                Event event = new SequenceEndEvent(token.getStartMark(), token.getEndMark());
                state = (Production)states.pop();
                marks.pop();
                return event;
            }
        }

        final ParserImpl this$0;

        private ParseBlockSequenceEntryKey()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseBlockSequenceFirstEntry
        implements Production
    {

        public Event produce()
        {
            Token token = scanner.getToken();
            marks.push(token.getStartMark());
            return (new ParseBlockSequenceEntryKey()).produce();
        }

        final ParserImpl this$0;

        private ParseBlockSequenceFirstEntry()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseBlockNode
        implements Production
    {

        public Event produce()
        {
            return parseNode(true, false);
        }

        final ParserImpl this$0;

        private ParseBlockNode()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseDocumentContent
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseDocumentContent();
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Directive, org.yaml.snakeyaml.tokens.Token.ID.DocumentStart, org.yaml.snakeyaml.tokens.Token.ID.DocumentEnd, org.yaml.snakeyaml.tokens.Token.ID.StreamEnd
    }))
            {
                Event event = processEmptyScalar(scanner.peekToken().getStartMark());
                state = (Production)states.pop();
                return event;
            } else
            {
                return (new ParseBlockNode()).produce();
            }
        }

        final ParserImpl this$0;

        private ParseDocumentContent()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseDocumentEnd
        implements Production
    {

        public Event produce()
        {
            Token token = scanner.peekToken();
            Mark startMark = token.getStartMark();
            Mark endMark = startMark;
            boolean explicit = false;
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.DocumentEnd
    }))
            {
                token = scanner.getToken();
                endMark = token.getEndMark();
                explicit = true;
            }
            Event event = new DocumentEndEvent(startMark, endMark, explicit);
            state = new ParseDocumentStart();
            return event;
        }

        final ParserImpl this$0;

        private ParseDocumentEnd()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseDocumentStart
        implements Production
    {

        public Event produce()
        {
            for(; scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.DocumentEnd
    }); scanner.getToken());
            Event event;
            StreamEndToken token;
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.StreamEnd
    }))
            {
                token = scanner.peekToken();
                Mark startMark = token.getStartMark();
                VersionTagsTuple tuple = processDirectives();
                for(; scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }); scanner.getToken());
                if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.StreamEnd
    }))
                    if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.DocumentStart
    }))
                    {
                        throw new ParserException(null, null, (new StringBuilder()).append("expected '<document start>', but found '").append(scanner.peekToken().getTokenId()).append("'").toString(), scanner.peekToken().getStartMark());
                    } else
                    {
                        token = scanner.getToken();
                        Mark endMark = token.getEndMark();
                        event = new DocumentStartEvent(startMark, endMark, true, tuple.getVersion(), tuple.getTags());
                        states.push(new ParseDocumentEnd());
                        state = new ParseDocumentContent();
                        return event;
                    }
            }
            token = (StreamEndToken)scanner.getToken();
            event = new StreamEndEvent(token.getStartMark(), token.getEndMark());
            if(!states.isEmpty())
                throw new YAMLException((new StringBuilder()).append("Unexpected end of stream. States left: ").append(states).toString());
            if(!marks.isEmpty())
            {
                throw new YAMLException((new StringBuilder()).append("Unexpected end of stream. Marks left: ").append(marks).toString());
            } else
            {
                state = null;
                return event;
            }
        }

        final ParserImpl this$0;

        private ParseDocumentStart()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseImplicitDocumentStart
        implements Production
    {

        public Event produce()
        {
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Comment
    }))
            {
                state = new ParseImplicitDocumentStart();
                return produceCommentEvent((CommentToken)scanner.getToken());
            }
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
        org.yaml.snakeyaml.tokens.Token.ID.Directive, org.yaml.snakeyaml.tokens.Token.ID.DocumentStart, org.yaml.snakeyaml.tokens.Token.ID.StreamEnd
    }))
            {
                Token token = scanner.peekToken();
                Mark startMark = token.getStartMark();
                Mark endMark = startMark;
                Event event = new DocumentStartEvent(startMark, endMark, false, null, null);
                states.push(new ParseDocumentEnd());
                state = new ParseBlockNode();
                return event;
            } else
            {
                return (new ParseDocumentStart()).produce();
            }
        }

        final ParserImpl this$0;

        private ParseImplicitDocumentStart()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }

    private class ParseStreamStart
        implements Production
    {

        public Event produce()
        {
            StreamStartToken token = (StreamStartToken)scanner.getToken();
            Event event = new StreamStartEvent(token.getStartMark(), token.getEndMark());
            state = new ParseImplicitDocumentStart();
            return event;
        }

        final ParserImpl this$0;

        private ParseStreamStart()
        {
            this$0 = ParserImpl.this;
            super();
        }

    }


    public ParserImpl(StreamReader reader, LoaderOptions options)
    {
        this(((Scanner) (new ScannerImpl(reader, options))));
    }

    public ParserImpl(Scanner scanner)
    {
        this.scanner = scanner;
        currentEvent = null;
        directives = new VersionTagsTuple(null, new HashMap(DEFAULT_TAGS));
        states = new ArrayStack(100);
        marks = new ArrayStack(10);
        state = new ParseStreamStart();
    }

    public boolean checkEvent(org.yaml.snakeyaml.events.Event.ID choice)
    {
        peekEvent();
        return currentEvent != null && currentEvent.is(choice);
    }

    public Event peekEvent()
    {
        if(currentEvent == null && state != null)
            currentEvent = state.produce();
        return currentEvent;
    }

    public Event getEvent()
    {
        peekEvent();
        Event value = currentEvent;
        currentEvent = null;
        return value;
    }

    private CommentEvent produceCommentEvent(CommentToken token)
    {
        Mark startMark = token.getStartMark();
        Mark endMark = token.getEndMark();
        String value = token.getValue();
        org.yaml.snakeyaml.comments.CommentType type = token.getCommentType();
        return new CommentEvent(type, value, startMark, endMark);
    }

    private VersionTagsTuple processDirectives()
    {
        HashMap tagHandles = new HashMap(directives.getTags());
        String key;
        for(Iterator iterator = DEFAULT_TAGS.keySet().iterator(); iterator.hasNext(); tagHandles.remove(key))
            key = (String)iterator.next();

        directives = new VersionTagsTuple(null, tagHandles);
        do
        {
            if(!scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Directive
}))
                break;
            DirectiveToken token = (DirectiveToken)scanner.getToken();
            if(token.getName().equals("YAML"))
            {
                if(directives.getVersion() != null)
                    throw new ParserException(null, null, "found duplicate YAML directive", token.getStartMark());
                List value = token.getValue();
                Integer major = (Integer)value.get(0);
                if(major.intValue() != 1)
                    throw new ParserException(null, null, "found incompatible YAML document (version 1.* is required)", token.getStartMark());
                Integer minor = (Integer)value.get(1);
                if(minor.intValue() == 0)
                    directives = new VersionTagsTuple(org.yaml.snakeyaml.DumperOptions.Version.V1_0, tagHandles);
                else
                    directives = new VersionTagsTuple(org.yaml.snakeyaml.DumperOptions.Version.V1_1, tagHandles);
            } else
            if(token.getName().equals("TAG"))
            {
                List value = token.getValue();
                String handle = (String)value.get(0);
                String prefix = (String)value.get(1);
                if(tagHandles.containsKey(handle))
                    throw new ParserException(null, null, (new StringBuilder()).append("duplicate tag handle ").append(handle).toString(), token.getStartMark());
                tagHandles.put(handle, prefix);
            }
        } while(true);
        HashMap detectedTagHandles = new HashMap();
        if(!tagHandles.isEmpty())
            detectedTagHandles = new HashMap(tagHandles);
        Iterator iterator1 = DEFAULT_TAGS.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            String key = (String)iterator1.next();
            if(!tagHandles.containsKey(key))
                tagHandles.put(key, DEFAULT_TAGS.get(key));
        } while(true);
        return new VersionTagsTuple(directives.getVersion(), detectedTagHandles);
    }

    private Event parseFlowNode()
    {
        return parseNode(false, false);
    }

    private Event parseBlockNodeOrIndentlessSequence()
    {
        return parseNode(true, true);
    }

    private Event parseNode(boolean block, boolean indentlessSequence)
    {
        Mark startMark = null;
        Mark endMark = null;
        Mark tagMark = null;
        Event event;
        if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Alias
}))
        {
            AliasToken token = (AliasToken)scanner.getToken();
            event = new AliasEvent(token.getValue(), token.getStartMark(), token.getEndMark());
            state = (Production)states.pop();
        } else
        {
            String anchor = null;
            TagTuple tagTokenTag = null;
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Anchor
}))
            {
                AnchorToken token = (AnchorToken)scanner.getToken();
                startMark = token.getStartMark();
                endMark = token.getEndMark();
                anchor = token.getValue();
                if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Tag
}))
                {
                    TagToken tagToken = (TagToken)scanner.getToken();
                    tagMark = tagToken.getStartMark();
                    endMark = tagToken.getEndMark();
                    tagTokenTag = tagToken.getValue();
                }
            } else
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Tag
}))
            {
                TagToken tagToken = (TagToken)scanner.getToken();
                startMark = tagToken.getStartMark();
                tagMark = startMark;
                endMark = tagToken.getEndMark();
                tagTokenTag = tagToken.getValue();
                if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Anchor
}))
                {
                    AnchorToken token = (AnchorToken)scanner.getToken();
                    endMark = token.getEndMark();
                    anchor = token.getValue();
                }
            }
            String tag = null;
            if(tagTokenTag != null)
            {
                String handle = tagTokenTag.getHandle();
                String suffix = tagTokenTag.getSuffix();
                if(handle != null)
                {
                    if(!directives.getTags().containsKey(handle))
                        throw new ParserException("while parsing a node", startMark, (new StringBuilder()).append("found undefined tag handle ").append(handle).toString(), tagMark);
                    tag = (new StringBuilder()).append((String)directives.getTags().get(handle)).append(suffix).toString();
                } else
                {
                    tag = suffix;
                }
            }
            if(startMark == null)
            {
                startMark = scanner.peekToken().getStartMark();
                endMark = startMark;
            }
            event = null;
            boolean implicit = tag == null || tag.equals("!");
            if(indentlessSequence && scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.BlockEntry
}))
            {
                endMark = scanner.peekToken().getEndMark();
                event = new SequenceStartEvent(anchor, tag, implicit, startMark, endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK);
                state = new ParseIndentlessSequenceEntryKey();
            } else
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.Scalar
}))
            {
                ScalarToken token = (ScalarToken)scanner.getToken();
                endMark = token.getEndMark();
                ImplicitTuple implicitValues;
                if(token.getPlain() && tag == null || "!".equals(tag))
                    implicitValues = new ImplicitTuple(true, false);
                else
                if(tag == null)
                    implicitValues = new ImplicitTuple(false, true);
                else
                    implicitValues = new ImplicitTuple(false, false);
                event = new ScalarEvent(anchor, tag, implicitValues, token.getValue(), startMark, endMark, token.getStyle());
                state = (Production)states.pop();
            } else
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.FlowSequenceStart
}))
            {
                endMark = scanner.peekToken().getEndMark();
                event = new SequenceStartEvent(anchor, tag, implicit, startMark, endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW);
                state = new ParseFlowSequenceFirstEntry();
            } else
            if(scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.FlowMappingStart
}))
            {
                endMark = scanner.peekToken().getEndMark();
                event = new MappingStartEvent(anchor, tag, implicit, startMark, endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle.FLOW);
                state = new ParseFlowMappingFirstKey();
            } else
            if(block && scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.BlockSequenceStart
}))
            {
                endMark = scanner.peekToken().getStartMark();
                event = new SequenceStartEvent(anchor, tag, implicit, startMark, endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK);
                state = new ParseBlockSequenceFirstEntry();
            } else
            if(block && scanner.checkToken(new org.yaml.snakeyaml.tokens.Token.ID[] {
    org.yaml.snakeyaml.tokens.Token.ID.BlockMappingStart
}))
            {
                endMark = scanner.peekToken().getStartMark();
                event = new MappingStartEvent(anchor, tag, implicit, startMark, endMark, org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK);
                state = new ParseBlockMappingFirstKey();
            } else
            if(anchor != null || tag != null)
            {
                event = new ScalarEvent(anchor, tag, new ImplicitTuple(implicit, false), "", startMark, endMark, org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN);
                state = (Production)states.pop();
            } else
            {
                Token token = scanner.peekToken();
                throw new ParserException((new StringBuilder()).append("while parsing a ").append(block ? "block" : "flow").append(" node").toString(), startMark, (new StringBuilder()).append("expected the node content, but found '").append(token.getTokenId()).append("'").toString(), token.getStartMark());
            }
        }
        return event;
    }

    private Event processEmptyScalar(Mark mark)
    {
        return new ScalarEvent(null, null, new ImplicitTuple(true, false), "", mark, mark, org.yaml.snakeyaml.DumperOptions.ScalarStyle.PLAIN);
    }

    private static final Map DEFAULT_TAGS;
    protected final Scanner scanner;
    private Event currentEvent;
    private final ArrayStack states;
    private final ArrayStack marks;
    private Production state;
    private VersionTagsTuple directives;

    static 
    {
        DEFAULT_TAGS = new HashMap();
        DEFAULT_TAGS.put("!", "!");
        DEFAULT_TAGS.put("!!", "tag:yaml.org,2002:");
    }










}
