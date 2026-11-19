package imp.filedirectory.chainofresponsibility;

import imp.filedirectory.AbstractNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Chain of Responsibility: Combines multiple filters
public class NodeFilterChain {
    private List<NodeFilter> filters;

    public NodeFilterChain() {
        this.filters = new ArrayList<>();
    }

    public void addFilter(NodeFilter filter) {
        filters.add(filter);
    }

    public boolean applyFilters(AbstractNode node, Map<String, Object> params) {
        for (NodeFilter filter : filters) {
            if (!filter.apply(node, params)) {
                return false; // If any filter fails, reject the node
            }
        }
        return true;
    }
}