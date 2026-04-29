package com.djongjukung.service;

import com.djongjukung.dto.PaginationResponse;
import com.djongjukung.entity.MstPricingTiersEntity;
import com.djongjukung.repository.MstPricingTiersRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class MstPricingTiersService {

    @Inject
    MstPricingTiersRepository repository;

    /**
     * Get all MstPricingTiers with pagination.
     *
     * @param page page number (1-based, e.g. page=1 is the first page)
     * @param size number of records per page (max_data_per_page)
     * @return PaginationResponse containing data + pagination meta
     */
    public PaginationResponse<MstPricingTiersEntity> getAll(int page, int size) {
        // Guard: page must be >= 1, size must be >= 1
        if (page < 1) page = 1;
        if (size < 1) size = 10;

        long totalCount = repository.countAll();

        // If no data at all
        if (totalCount == 0) {
            return new PaginationResponse<>(
                    "00", "success", List.of(), false, page, size, 0
            );
        }

        long maxPage = (long) Math.ceil((double) totalCount / size);

        // Guard: if requested page exceeds max, return last page
        if (page > maxPage) page = (int) maxPage;

        List<MstPricingTiersEntity> data = repository.findPaginated(page, size);

        boolean nextPage = page < maxPage;

        return new PaginationResponse<>(
                "00",
                "success",
                data,
                nextPage,
                page,
                size,
                maxPage
        );
    }
}

