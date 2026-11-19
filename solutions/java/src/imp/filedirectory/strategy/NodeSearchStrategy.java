package imp.filedirectory.strategy;


import imp.filedirectory.AbstractNode;
import imp.filedirectory.DirectoryNode;

import java.util.List;
import java.util.Map;

public // Search strategy interface
interface NodeSearchStrategy {
    List<AbstractNode> search(DirectoryNode directory, Map<String, Object> params);
}
