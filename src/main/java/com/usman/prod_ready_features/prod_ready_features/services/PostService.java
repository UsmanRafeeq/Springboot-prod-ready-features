package com.usman.prod_ready_features.prod_ready_features.services;

import com.usman.prod_ready_features.prod_ready_features.dto.PostDTO;
import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO getPostById(Long id);

    PostDTO createNewPost(PostDTO inputPost);

    PostDTO updatePost(PostDTO inputPost, Long id);

    void deletePost(PostDTO inputPost, Long id);

}
