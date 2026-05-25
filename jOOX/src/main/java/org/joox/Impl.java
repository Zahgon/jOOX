/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.joox;

import static java.util.Collections.emptyList;
import static org.joox.JOOX.all;
import static org.joox.JOOX.chain;
import static org.joox.JOOX.convert;
import static org.joox.JOOX.iterable;
import static org.joox.JOOX.list;
import static org.joox.JOOX.none;
import static org.joox.JOOX.selector;
import static org.joox.Util.context;
import static org.joox.Util.getNamespace;
import static org.joox.Util.nonNull;
import static org.joox.Util.stripNamespace;
import static org.joox.selector.CSS2XPath.css2xpath;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Pattern;
import jakarta.xml.bind.JAXB;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import javax.xml.xpath.XPathVariableResolver;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * @author Lukas Eder
 */
class Impl implements Match {

    private final Document document;

    private final List<Element> elements;

    private final Impl previousMatch;

    private final Map<String, String> namespaces;

    // -------------------------------------------------------------------------
    // XXX: Initialisation
    // -------------------------------------------------------------------------
    Impl(Document document, Map<String, String> namespaces) {
        this(document, namespaces, null);
    }

    Impl(Document document, Map<String, String> namespaces, Impl previousMatch) {
        this.document = document;
        this.elements = new ArrayList<>();
        this.previousMatch = previousMatch;
        this.namespaces = namespaces == null ? new HashMap<>() : new HashMap<>(namespaces);
    }

    final Impl addNodeLists(List<NodeList> lists) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Impl addNodeList(NodeList list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Impl addUniqueElements(Element... e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Impl addUniqueElements(List<Element> e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Impl addElements(Element... e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final Impl addElements(Collection<Element> e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // XXX: Iterable API
    // -------------------------------------------------------------------------
    @Override
    public final Iterator<Element> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // XXX: Namespace-related API
    // -------------------------------------------------------------------------
    @Override
    public final Match namespace(String namespacePrefix, String namespaceURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match namespaces(Map<String, String> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String namespaceURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String namespaceURI(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> namespaceURIs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> namespaceURIs(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String namespacePrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String namespacePrefix(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> namespacePrefixes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> namespacePrefixes(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // XXX: Match API
    // -------------------------------------------------------------------------
    @Override
    public final Document document() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Element get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<Element> get(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<Element> get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean isNotEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl add(Element... e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl add(Match... e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl andSelf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl child() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl child(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl child(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl child(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl children(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl children(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl children(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<Match> each() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl each(Each each) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl each(Each... each) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl each(Iterable<? extends Each> each) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl filter(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl filter(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final List<Element> filter0(Filter filter) {
        final int size = size();
        List<Element> result = new ArrayList<>();
        for (int matchIndex = 0; matchIndex < size; matchIndex++) {
            Element match = get(matchIndex);
            if (filter.filter(context(match, matchIndex, size)))
                result.add(match);
        }
        return result;
    }

    @Override
    public final Impl eq(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl find() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl find(final String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Temporary utility method to indicate whether the root element is among
     * the matched elements
     */
    private boolean isRoot() {
        for (Element element : elements) if (element.getParentNode().getNodeType() == Node.DOCUMENT_NODE)
            return true;
        return false;
    }

    @Override
    public final Impl find(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl xpath(String expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl xpath(String expression, Object... variables) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl first() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl has(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl has(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean is(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean is(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl last() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <E> List<E> map(Mapper<E> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl next(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl next(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextAll(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextAll(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextUntil(String until) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextUntil(Filter until) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextUntil(String until, String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextUntil(String until, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextUntil(Filter until, String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl nextUntil(Filter until, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Impl next(boolean all, Filter until, Filter filter) {
        return axis(all, until, filter, Node::getNextSibling, l -> {
        });
    }

    @Override
    public final Impl not(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl not(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parent(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parent(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parents(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parents(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parentsUntil(String until) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parentsUntil(Filter until) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parentsUntil(String until, String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parentsUntil(String until, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parentsUntil(Filter until, String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl parentsUntil(Filter until, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Impl parents(boolean all, Filter until, Filter filter) {
        return axis(all, until, filter, Node::getParentNode, l -> {
        });
    }

    @Override
    public final Impl prev() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prev(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prev(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevAll(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevAll(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevUntil(String until) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevUntil(Filter until) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevUntil(String until, String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevUntil(String until, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevUntil(Filter until, String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prevUntil(Filter until, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final Impl prev(boolean all, Filter until, Filter filter) {
        return axis(all, until, filter, Node::getPreviousSibling, Collections::reverse);
    }

    private final Impl axis(boolean all, Filter until, Filter filter, Function<Node, Node> iterate, Consumer<List<Element>> finisher) {
        final int size = size();
        List<Element> result = new ArrayList<>();
        for (int matchIndex = 0; matchIndex < size; matchIndex++) {
            Element match = get(matchIndex);
            Node node = match;
            for (int elementIndex = 1; ; ) {
                node = iterate.apply(node);
                if (node == null) {
                    break;
                } else if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    // TODO: [#34] Calculate elementSize()
                    if (until.filter(context(match, matchIndex, size, e, elementIndex, -1)))
                        break;
                    // TODO: [#34] Calculate elementSize()
                    if (filter.filter(context(match, matchIndex, size, e, elementIndex++, -1)))
                        result.add(e);
                    if (!all)
                        break;
                }
            }
        }
        finisher.accept(result);
        return new Impl(document, namespaces, this).addUniqueElements(result);
    }

    @Override
    public final Impl siblings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl siblings(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl siblings(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl slice(int start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl slice(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl matchText(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl matchText(String regex, boolean keepMatches) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl matchTag(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl matchTag(String regex, boolean keepMatches) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match matchAttr(String name, String valueRegex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match matchAttr(String name, String valueRegex, boolean keepMatches) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl leaf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl after(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl after(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl after(Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl after(Element... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl before(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl before(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl before(Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl before(Element... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl append(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl append(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl append(Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl append(Element... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prepend(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prepend(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prepend(Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl prepend(Element... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Set<String> attrNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String attr(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> T attr(String name, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> attrs(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> List<T> attrs(String name, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl attr(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl attr(String name, Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl removeAttr(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String content() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String content(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> contents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> contents(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final String content(Element element) {
        if (element == null)
            return null;
        NodeList children = element.getChildNodes();
        // The element is empty
        if (children.getLength() == 0)
            return "";
        else // The element contains only text
        // [#151] TODO: Check this code's efficiency
        if (Util.textNodesOnly(children))
            return element.getTextContent().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        else // The element contains content
        {
            // [#151] TODO: Check this code's efficiency
            String name = element.getTagName();
            return Util.toString(element).replaceAll("(?s)^<" + name + "(?:[^>]*)>(.*)</" + name + ">$", "$1");
        }
    }

    @Override
    public final Impl content(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl content(Object content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl content(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String text() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String text(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> T text(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> texts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> texts(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> List<T> texts(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl text(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl text(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String cdata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String cdata(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> T cdata(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> cdatas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> cdatas(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> List<T> cdatas(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl cdata(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl cdata(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl remove() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl remove(String selector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl remove(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private final void remove(Element element) {
        element.getParentNode().removeChild(element);
        elements.remove(element);
    }

    private final void empty(Element element) {
        Node child;
        while ((child = element.getFirstChild()) != null) element.removeChild(child);
    }

    @Override
    public final Impl wrap(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl wrap(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl unwrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl replaceWith(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl replaceWith(Content content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl replaceWith(Match... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl replaceWith(Element... content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match rename(String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match rename(Content tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // XXX: Utility API
    // -------------------------------------------------------------------------
    private final boolean isFast(Filter filter) {
        return filter instanceof FastFilter;
    }

    @Override
    public final Impl copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String xpath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String xpath(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> xpaths() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> xpaths(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String tag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String tag(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> tags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> tags(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String id(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> T id(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> ids() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final List<String> ids(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> List<T> ids(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ---------------------------------------------------------------------
    // XXX: Transformation
    // ---------------------------------------------------------------------
    @Override
    public final Match write(Writer writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Match write(OutputStream stream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("resource")
    @Override
    public final Match write(File file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> List<T> unmarshal(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> List<T> unmarshal(Class<T> type, int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> T unmarshalOne(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <T> T unmarshalOne(Class<T> type, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(Transformer transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(Source transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(InputStream transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(Reader transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(URL transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(File transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Impl transform(String transformer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Match sort(final Comparator<Element> comparator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // XXX: Object
    // -------------------------------------------------------------------------
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // XXX: Utilities
    // -------------------------------------------------------------------------
    /**
     * A selector pattern that can be evaluated using standard DOM API
     */
    public final static Pattern SIMPLE_SELECTOR = Pattern.compile("[\\w\\-]+");

    /**
     * A simple variable resolver mapping variable names to their respective
     * index in an XPath expression.
     */
    private static class VariableResolver implements XPathVariableResolver {

        private final String expression;

        private final Object[] variables;

        VariableResolver(String expression, Object[] variables) {
            this.expression = expression;
            this.variables = variables;
        }

        @Override
        public final Object resolveVariable(QName variable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A namespace context that is aware of this Impl's configured namespaces,
     * as well as a chained context.
     */
    private class ChainedContext implements NamespaceContext {

        private final NamespaceContext chained;

        ChainedContext(NamespaceContext chained) {
            this.chained = chained;
        }

        @SuppressWarnings("rawtypes")
        @Override
        public final Iterator getPrefixes(String namespaceURI) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final String getPrefix(String namespaceURI) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final String getNamespaceURI(String prefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
