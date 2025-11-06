package dao;

import entity.ShareEntity;

public class ShareDAOImpl extends AbstractDAO<ShareEntity, Long> implements ShareDAO {

    public ShareDAOImpl() {
        super(ShareEntity.class);
    }
}