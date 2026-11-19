package imp.socialnetworkingservice.observer;

import imp.socialnetworkingservice.model.Comment;
import imp.socialnetworkingservice.model.Post;
import imp.socialnetworkingservice.model.User;

public interface PostObserver {
    void onPostCreated(Post post);
    void onLike(Post post, User user);
    void onComment(Post post, Comment comment);
}