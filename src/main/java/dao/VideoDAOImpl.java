package dao;

import entity.VideoEntity;

public class VideoDAOImpl extends AbstractDAO<VideoEntity, String> implements VideoDAO {

    public VideoDAOImpl() {
        super(VideoEntity.class);
    }
}