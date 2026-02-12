package com.usman.prod_ready_features.prod_ready_features.services;

import com.usman.prod_ready_features.prod_ready_features.dto.PostDTO;
import com.usman.prod_ready_features.prod_ready_features.entities.PostEntity;
import com.usman.prod_ready_features.prod_ready_features.entities.User;
import com.usman.prod_ready_features.prod_ready_features.exceptions.ResourceNotFoundException;
import com.usman.prod_ready_features.prod_ready_features.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Slf4j
@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository
                .findAll()
                .stream()
                .map(postEntity -> modelMapper.map(postEntity, PostDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public PostDTO getPostById(Long id) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getCredentials();
        log.info("user {}", user);
        return postRepository.findById(id)
                .map(postEntity -> modelMapper.map(postEntity, PostDTO.class))
                .orElseThrow(()-> new ResourceNotFoundException("Post not found with id: " + id));

    }

    @Override
    public PostDTO createNewPost(PostDTO inputPost) {
        PostEntity postEntity = modelMapper.map(inputPost, PostEntity.class);
             return modelMapper.map(postRepository.save(postEntity), PostDTO.class);
    }

    @Override
    public PostDTO updatePost(PostDTO inputPost, Long id) {
        PostEntity olderPost = postRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Post not found with id: " + id));
        inputPost.setId(id);
        modelMapper.map(inputPost, olderPost);
        return modelMapper.map(postRepository.save(olderPost), PostDTO.class);
    }

    @Override
    public void deletePost(PostDTO inputPost, Long id) {

    }
}
