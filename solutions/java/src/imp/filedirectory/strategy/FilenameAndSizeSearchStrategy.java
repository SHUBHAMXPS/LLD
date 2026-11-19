package imp.filedirectory.strategy;

import imp.filedirectory.AbstractNode;
import imp.filedirectory.DirectoryNode;
import imp.filedirectory.chainofresponsibility.FileSizeFilter;
import imp.filedirectory.chainofresponsibility.FilenameFilter;
import imp.filedirectory.chainofresponsibility.NodeFilterChain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FilenameAndSizeSearchStrategy implements NodeSearchStrategy {
    private NodeFilterChain filterChain;

    public FilenameAndSizeSearchStrategy() {
        this.filterChain = new NodeFilterChain();
        filterChain.addFilter(new FilenameFilter());
        filterChain.addFilter(new FileSizeFilter());
    }

    @Override
    public List<AbstractNode> search(DirectoryNode directory, Map<String, Object> params) {
        List<AbstractNode> result = new ArrayList<>();
        searchRecursive(directory, params, result);
        return result;
    }

    private void searchRecursive(DirectoryNode dir, Map<String, Object> params, List<AbstractNode> result) {
        for (AbstractNode node : dir.getChildren()) {
            if (filterChain.applyFilters(node, params)) {
                result.add(node);
            }
            if (node instanceof DirectoryNode) {
                searchRecursive((DirectoryNode) node, params, result);
            }
        }
    }
}
