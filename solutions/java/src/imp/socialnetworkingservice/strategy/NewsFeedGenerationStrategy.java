package imp.socialnetworkingservice.strategy;

import imp.socialnetworkingservice.model.Post;
import imp.socialnetworkingservice.model.User;

import java.util.List;

public interface NewsFeedGenerationStrategy {
    List<Post> generateFeed(User user);
}
