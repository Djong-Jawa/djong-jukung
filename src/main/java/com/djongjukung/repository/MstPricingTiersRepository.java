package com.djongjukung.repository;


import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import com.djongjukung.entity.MstPricingTiersEntity;
import io.quarkus.panache.common.Page;

import java.util.List;

@ApplicationScoped
public class MstPricingTiersRepository implements PanacheRepository<MstPricingTiersEntity> {

    public List<MstPricingTiersEntity> findPaginated(int page, int size) {
        return findAll()
                .page(Page.of(page - 1, size))
                .list();
    }

    public long countAll() {
        return count();
    }
}
